package com.nammamistri.app.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nammamistri.app.ai.GeminiClient
import com.nammamistri.app.data.AdvanceEntity
import com.nammamistri.app.data.AttendanceEntity
import com.nammamistri.app.data.AttendanceStatus
import com.nammamistri.app.data.BomRecordEntity
import com.nammamistri.app.data.MaterialRateEntity
import com.nammamistri.app.data.NammaMistriRepository
import com.nammamistri.app.data.SiteEntity
import com.nammamistri.app.data.SitePhotoEntity
import com.nammamistri.app.data.WorkerEntity
import com.nammamistri.app.domain.BomCalculator
import com.nammamistri.app.domain.BomResult
import com.nammamistri.app.domain.LengthUnit
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class WorkerLedger(
    val worker: WorkerEntity,
    val presentDays: Double,
    val earned: Double,
    val advances: Double,
    val balance: Double,
)

data class ChatMessage(val fromUser: Boolean, val text: String)

data class NammaMistriUiState(
    val sites: List<SiteEntity> = emptyList(),
    val selectedSiteId: Long = 0,
    val rates: List<MaterialRateEntity> = emptyList(),
    val workers: List<WorkerEntity> = emptyList(),
    val attendance: List<AttendanceEntity> = emptyList(),
    val advances: List<AdvanceEntity> = emptyList(),
    val photos: List<SitePhotoEntity> = emptyList(),
    val recentBom: List<BomRecordEntity> = emptyList(),
    val latestResult: BomResult? = null,
    val chat: List<ChatMessage> = listOf(ChatMessage(fromUser = false, text = "ನಮಸ್ಕಾರ. ನಿರ್ಮಾಣದ ಪ್ರಶ್ನೆ ಕೇಳಿ.")),
    val isAiLoading: Boolean = false
) {
    val selectedSite: SiteEntity? = sites.firstOrNull { it.id == selectedSiteId }

    val ledgers: List<WorkerLedger> = workers.map { worker ->
        val days = attendance.asSequence().filter { it.workerId == worker.id }.sumOf { it.status.multiplier }
        val advanceTotal = advances.asSequence().filter { it.workerId == worker.id }.sumOf { it.amount }
        val earned = days * worker.dailyWage
        WorkerLedger(worker, days, earned, advanceTotal, earned - advanceTotal)
    }
}

@HiltViewModel
class NammaMistriViewModel @Inject constructor(
    private val repository: NammaMistriRepository,
    private val geminiClient: GeminiClient
) : ViewModel() {
    private val _uiState = MutableStateFlow(NammaMistriUiState())
    val uiState: StateFlow<NammaMistriUiState> = _uiState.asStateFlow()

    private var siteJob: Job? = null

    init {
        viewModelScope.launch {
            repository.ensureDefaults()
            repository.activeSites.collect { sites ->
                if (sites.isEmpty()) {
                    repository.createSite("ಮೊದಲ ಸೈಟ್", "ಗ್ರಾಮ")
                    return@collect
                }
                val selected = _uiState.value.selectedSiteId.takeIf { id -> sites.any { it.id == id } }
                    ?: sites.first().id
                _uiState.value = _uiState.value.copy(sites = sites, selectedSiteId = selected)
                observeSelectedSite(selected)
            }
        }
        viewModelScope.launch {
            repository.rates.collect { rates ->
                _uiState.value = _uiState.value.copy(rates = rates)
            }
        }
    }

    fun selectSite(siteId: Long) {
        _uiState.value = _uiState.value.copy(selectedSiteId = siteId)
        observeSelectedSite(siteId)
    }

    fun createSite(name: String, location: String) = viewModelScope.launch {
        repository.createSite(name, location)
    }

    fun calculateWall(length: Double, height: Double, unit: LengthUnit, thickness: Double, wastage: Double) {
        val siteId = _uiState.value.selectedSiteId
        if (siteId == 0L) return
        viewModelScope.launch {
            val result = BomCalculator.wall(length, height, unit, thickness, wastage, _uiState.value.rates)
            repository.saveBom(siteId, result)
            _uiState.value = _uiState.value.copy(latestResult = result)
        }
    }

    fun addWorker(name: String, wage: Double, phone: String) = viewModelScope.launch {
        val siteId = _uiState.value.selectedSiteId
        if (siteId != 0L) repository.addWorker(siteId, name, wage, phone)
    }

    fun markAttendance(workerId: Long, status: AttendanceStatus) = viewModelScope.launch {
        val siteId = _uiState.value.selectedSiteId
        if (siteId != 0L) repository.markAttendance(siteId, workerId, status)
    }

    fun addAdvance(workerId: Long, amount: Double) = viewModelScope.launch {
        val siteId = _uiState.value.selectedSiteId
        if (siteId != 0L) repository.addAdvance(siteId, workerId, amount)
    }

    fun addPhoto(uri: String, caption: String) = viewModelScope.launch {
        val siteId = _uiState.value.selectedSiteId
        if (siteId != 0L) repository.addPhoto(siteId, uri, caption)
    }

    fun updateRate(rate: MaterialRateEntity, price: Double) = viewModelScope.launch {
        repository.updateRate(rate.copy(price = price))
    }

    fun askAi(question: String) = viewModelScope.launch {
        if (question.isBlank()) return@launch
        _uiState.value = _uiState.value.copy(
            chat = _uiState.value.chat + ChatMessage(true, question),
            isAiLoading = true
        )
        val answer = runCatching { geminiClient.askKannadaConstructionQuestion(question) }
            .getOrElse { "ನೆಟ್ವರ್ಕ್ ಅಥವಾ API ಸಮಸ್ಯೆ ಇದೆ. ನಂತರ ಮತ್ತೆ ಪ್ರಯತ್ನಿಸಿ." }
        _uiState.value = _uiState.value.copy(
            chat = _uiState.value.chat + ChatMessage(false, answer),
            isAiLoading = false
        )
    }

    private fun observeSelectedSite(siteId: Long) {
        siteJob?.cancel()
        siteJob = viewModelScope.launch {
            launch { repository.workers(siteId).collect { _uiState.value = _uiState.value.copy(workers = it) } }
            launch { repository.attendance(siteId).collect { _uiState.value = _uiState.value.copy(attendance = it) } }
            launch { repository.advances(siteId).collect { _uiState.value = _uiState.value.copy(advances = it) } }
            launch { repository.photos(siteId).collect { _uiState.value = _uiState.value.copy(photos = it) } }
            launch { repository.recentBom(siteId).collect { _uiState.value = _uiState.value.copy(recentBom = it) } }
        }
    }
}
