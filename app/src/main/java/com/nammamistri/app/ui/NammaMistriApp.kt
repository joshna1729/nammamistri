package com.nammamistri.app.ui

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.nammamistri.app.R
import com.nammamistri.app.data.AttendanceStatus
import com.nammamistri.app.data.MaterialRateEntity
import com.nammamistri.app.domain.LengthUnit
import android.content.Intent
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private enum class AppTab(val label: String, val icon: @Composable () -> Unit) {
    Sites("ಸೈಟ್", { ResIcon(R.drawable.ic_site) }),
    Calculator("ಲೆಕ್ಕ", { ResIcon(R.drawable.ic_calculate) }),
    Team("ಕಾರ್ಮಿಕ", { ResIcon(R.drawable.ic_team) }),
    Photos("ಫೋಟೋ", { ResIcon(R.drawable.ic_photo) }),
    Rates("ದರ", { ResIcon(R.drawable.ic_rate) }),
    Ai("AI", { ResIcon(R.drawable.ic_ai) })
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NammaMistriApp(viewModel: NammaMistriViewModel) {
    val state by viewModel.uiState.collectAsState()
    var tab by remember { mutableStateOf(AppTab.Sites) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("ನಮ್ಮ ಮಿಸ್ತ್ರಿ", fontWeight = FontWeight.Bold)
                        Text(state.selectedSite?.name ?: "ಸೈಟ್ ಸಿದ್ಧವಾಗುತ್ತಿದೆ", style = MaterialTheme.typography.bodyMedium)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        },
        bottomBar = {
            NavigationBar {
                AppTab.entries.forEach { item ->
                    NavigationBarItem(
                        selected = tab == item,
                        onClick = { tab = item },
                        icon = item.icon,
                        label = { Text(item.label) }
                    )
                }
            }
        }
    ) { padding ->
        when (tab) {
            AppTab.Sites -> SiteScreen(state, viewModel::selectSite, viewModel::createSite, padding)
            AppTab.Calculator -> CalculatorScreen(state, viewModel::calculateWall, padding)
            AppTab.Team -> TeamScreen(state, viewModel::addWorker, viewModel::markAttendance, viewModel::addAdvance, padding)
            AppTab.Photos -> PhotoScreen(state, viewModel::addPhoto, padding)
            AppTab.Rates -> RatesScreen(state, viewModel::updateRate, padding)
            AppTab.Ai -> AiScreen(state, viewModel::askAi, padding)
        }
    }
}

@Composable
private fun SiteScreen(
    state: NammaMistriUiState,
    onSelect: (Long) -> Unit,
    onCreate: (String, String) -> Unit,
    padding: PaddingValues
) {
    var showDialog by remember { mutableStateOf(false) }
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(padding),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            PrimaryAction(
                text = "ಹೊಸ ಸೈಟ್ ಸೇರಿಸಿ",
                icon = { ResIcon(R.drawable.ic_add) },
                onClick = { showDialog = true }
            )
        }
        items(state.sites) { site ->
            ElevatedCard(
                onClick = { onSelect(site.id) },
                shape = RoundedCornerShape(8.dp),
                colors = CardDefaults.elevatedCardColors(
                    containerColor = if (site.id == state.selectedSiteId) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface
                )
            ) {
                Row(
                    Modifier.fillMaxWidth().padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(site.name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text(site.location.ifBlank { "ಸ್ಥಳ ಸೇರಿಸಿಲ್ಲ" })
                    }
                    ResIcon(R.drawable.ic_site, modifier = Modifier.size(32.dp))
                }
            }
        }
    }
    if (showDialog) {
        SiteDialog(onDismiss = { showDialog = false }) { name, location ->
            onCreate(name, location)
            showDialog = false
        }
    }
}

@Composable
private fun CalculatorScreen(
    state: NammaMistriUiState,
    onCalculate: (Double, Double, LengthUnit, Double, Double) -> Unit,
    padding: PaddingValues
) {
    var length by remember { mutableStateOf("10") }
    var height by remember { mutableStateOf("8") }
    var unit by remember { mutableStateOf(LengthUnit.FEET) }
    var thickness by remember { mutableDoubleStateOf(9.0) }
    var wastage by remember { mutableDoubleStateOf(10.0) }

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(padding),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            FormCard {
                Text("ಗೋಡೆ BoM ಕ್ಯಾಲ್ಕುಲೇಟರ್", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    NumberField("ಉದ್ದ", length, { length = it }, Modifier.weight(1f))
                    NumberField("ಎತ್ತರ", height, { height = it }, Modifier.weight(1f))
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(selected = unit == LengthUnit.FEET, onClick = { unit = LengthUnit.FEET }, label = { Text("ಅಡಿ") })
                    FilterChip(selected = unit == LengthUnit.METRE, onClick = { unit = LengthUnit.METRE }, label = { Text("ಮೀಟರ್") })
                }
                Text("ಗೋಡೆ ದಪ್ಪ: ${thickness.format(1)} inch")
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(4.5, 9.0, 13.5).forEach { value ->
                        FilterChip(selected = thickness == value, onClick = { thickness = value }, label = { Text("${value.format(1)}\"") })
                    }
                }
                Text("ವೇಸ್ಟೇಜ್: ${wastage.toInt()}%")
                Slider(value = wastage.toFloat(), onValueChange = { wastage = it.toDouble() }, valueRange = 5f..15f, steps = 9)
                PrimaryAction(
                    text = "ಲೆಕ್ಕ ಹಾಕಿ",
                    icon = { ResIcon(R.drawable.ic_calculate) },
                    onClick = {
                        onCalculate(length.toDoubleOrNull() ?: 0.0, height.toDoubleOrNull() ?: 0.0, unit, thickness, wastage)
                    }
                )
            }
        }
        state.latestResult?.let { result ->
            item {
                ResultCard(
                    title = "ಸಾಮಗ್ರಿ ಫಲಿತಾಂಶ",
                    lines = listOf(
                        "ಇಟ್ಟಿಗೆ: ${result.bricks}",
                        "ಸಿಮೆಂಟ್: ${result.cementBags.format(1)} ಚೀಲ",
                        "ಮರಳು: ${result.sandLoads.format(2)} ಲೋಡ್",
                        "ಅಂದಾಜು ವೆಚ್ಚ: ${rupees(result.estimatedCost)}",
                        result.suggestion
                    )
                )
            }
        }
        items(state.recentBom) { record ->
            ResultCard(
                title = "${record.length.format(1)} ${record.unit} x ${record.height.format(1)} ${record.unit}",
                lines = listOf("ಇಟ್ಟಿಗೆ ${record.bricks}", "ಸಿಮೆಂಟ್ ${record.cementBags.format(1)}", "ವೆಚ್ಚ ${rupees(record.estimatedCost)}")
            )
        }
    }
}

@Composable
private fun TeamScreen(
    state: NammaMistriUiState,
    onAddWorker: (String, Double, String) -> Unit,
    onAttendance: (Long, AttendanceStatus) -> Unit,
    onAdvance: (Long, Double) -> Unit,
    padding: PaddingValues
) {
    var showDialog by remember { mutableStateOf(false) }
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(padding),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            PrimaryAction("ಕಾರ್ಮಿಕ ಸೇರಿಸಿ", { ResIcon(R.drawable.ic_add) }) { showDialog = true }
        }
        items(state.ledgers) { ledger ->
            FormCard {
                Text(ledger.worker.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text("ದಿನ ಕೂಲಿ ${rupees(ledger.worker.dailyWage)} | ಬಂದ ದಿನ ${ledger.presentDays.format(1)}")
                Text("ಗಳಿಕೆ ${rupees(ledger.earned)} | ಅಡ್ವಾನ್ಸ್ ${rupees(ledger.advances)}")
                Text("ಬಾಕಿ ${rupees(ledger.balance)}", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = { onAttendance(ledger.worker.id, AttendanceStatus.PRESENT) }) { Text("ಬಂದ") }
                    OutlinedButton(onClick = { onAttendance(ledger.worker.id, AttendanceStatus.HALF_DAY) }) { Text("ಅರ್ಧ") }
                    OutlinedButton(onClick = { onAttendance(ledger.worker.id, AttendanceStatus.ABSENT) }) { Text("ಇಲ್ಲ") }
                }
                var advance by remember { mutableStateOf("") }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    NumberField("ಅಡ್ವಾನ್ಸ್", advance, { advance = it }, Modifier.weight(1f))
                    Button(onClick = {
                        val amount = advance.toDoubleOrNull() ?: 0.0
                        if (amount > 0) {
                            onAdvance(ledger.worker.id, amount)
                            advance = ""
                        }
                    }) {
                        ResIcon(R.drawable.ic_save)
                    }
                }
            }
        }
    }
    if (showDialog) {
        WorkerDialog(onDismiss = { showDialog = false }) { name, wage, phone ->
            onAddWorker(name, wage, phone)
            showDialog = false
        }
    }
}

@Composable
private fun PhotoScreen(
    state: NammaMistriUiState,
    onAddPhoto: (String, String) -> Unit,
    padding: PaddingValues
) {
    var caption by remember { mutableStateOf("") }
    val context = LocalContext.current
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        uri?.let {
            context.contentResolver.takePersistableUriPermission(it, Intent.FLAG_GRANT_READ_URI_PERMISSION)
            onAddPhoto(it.toString(), caption)
        }
    }
    Column(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(value = caption, onValueChange = { caption = it }, label = { Text("ಕ್ಯಾಪ್ಶನ್") }, modifier = Modifier.weight(1f))
            Button(onClick = { picker.launch(arrayOf("image/*")) }, modifier = Modifier.height(56.dp)) {
                ResIcon(R.drawable.ic_photo)
                Spacer(Modifier.width(6.dp))
                Text("ಫೋಟೋ")
            }
        }
        Spacer(Modifier.height(12.dp))
        LazyVerticalGrid(columns = GridCells.Adaptive(140.dp), verticalArrangement = Arrangement.spacedBy(10.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            items(state.photos) { photo ->
                Card(shape = RoundedCornerShape(8.dp)) {
                    Column {
                        AsyncImage(
                            model = photo.uri,
                            contentDescription = photo.caption,
                            modifier = Modifier.fillMaxWidth().height(130.dp),
                            contentScale = ContentScale.Crop
                        )
                        Text(photo.caption.ifBlank { date(photo.createdAt) }, modifier = Modifier.padding(8.dp), style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}

@Composable
private fun RatesScreen(
    state: NammaMistriUiState,
    onUpdate: (MaterialRateEntity, Double) -> Unit,
    padding: PaddingValues
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(padding),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(state.rates) { rate ->
            var price by remember(rate.id, rate.price) { mutableStateOf(rate.price.toString()) }
            FormCard {
                Text(rate.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(rate.unit)
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    NumberField("ದರ", price, { price = it }, Modifier.weight(1f))
                    Button(onClick = { onUpdate(rate, price.toDoubleOrNull() ?: rate.price) }, modifier = Modifier.height(56.dp)) {
                        ResIcon(R.drawable.ic_save)
                        Spacer(Modifier.width(6.dp))
                        Text("ಉಳಿಸಿ")
                    }
                }
            }
        }
    }
}

@Composable
private fun AiScreen(
    state: NammaMistriUiState,
    onAsk: (String) -> Unit,
    padding: PaddingValues
) {
    var question by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
        LazyColumn(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(state.chat) { message ->
                Card(
                    modifier = Modifier.fillMaxWidth(if (message.fromUser) 0.9f else 1f),
                    colors = CardDefaults.cardColors(
                        containerColor = if (message.fromUser) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant
                    ),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(message.text, modifier = Modifier.padding(12.dp))
                }
            }
            if (state.isAiLoading) item { Text("AI ಉತ್ತರ ತಯಾರಿಸುತ್ತಿದೆ...") }
        }
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
                value = question,
                onValueChange = { question = it },
                label = { Text("ಪ್ರಶ್ನೆ") },
                modifier = Modifier.weight(1f)
            )
            Button(
                onClick = {
                    onAsk(question)
                    question = ""
                },
                modifier = Modifier.height(56.dp)
            ) {
                ResIcon(R.drawable.ic_send)
            }
        }
    }
}

@Composable
private fun SiteDialog(onDismiss: () -> Unit, onSave: (String, String) -> Unit) {
    var name by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("ಹೊಸ ಸೈಟ್") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("ಹೆಸರು") })
                OutlinedTextField(value = location, onValueChange = { location = it }, label = { Text("ಸ್ಥಳ") })
            }
        },
        confirmButton = { TextButton(onClick = { onSave(name, location) }) { Text("ಉಳಿಸಿ") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("ರದ್ದು") } }
    )
}

@Composable
private fun WorkerDialog(onDismiss: () -> Unit, onSave: (String, Double, String) -> Unit) {
    var name by remember { mutableStateOf("") }
    var wage by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("ಕಾರ್ಮಿಕ ವಿವರ") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("ಹೆಸರು") })
                NumberField("ದಿನ ಕೂಲಿ", wage, { wage = it })
                OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("ಫೋನ್") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone))
            }
        },
        confirmButton = { TextButton(onClick = { onSave(name, wage.toDoubleOrNull() ?: 0.0, phone) }) { Text("ಉಳಿಸಿ") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("ರದ್ದು") } }
    )
}

@Composable
private fun FormCard(content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp), content = content)
    }
}

@Composable
private fun ResultCard(title: String, lines: List<String>) {
    FormCard {
        Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        lines.forEach { Text(it, style = MaterialTheme.typography.bodyLarge) }
    }
}

@Composable
private fun PrimaryAction(text: String, icon: @Composable () -> Unit, onClick: () -> Unit) {
    Button(onClick = onClick, modifier = Modifier.fillMaxWidth().height(56.dp)) {
        icon()
        Spacer(Modifier.width(8.dp))
        Text(text, style = MaterialTheme.typography.titleMedium)
    }
}

@Composable
private fun ResIcon(id: Int, modifier: Modifier = Modifier.size(24.dp)) {
    Icon(painter = painterResource(id), contentDescription = null, modifier = modifier)
}

@Composable
private fun NumberField(
    label: String,
    value: String,
    onChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = onChange,
        label = { Text(label) },
        modifier = modifier,
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
    )
}

private fun Double.format(decimals: Int): String = "%.${decimals}f".format(Locale.US, this)

private fun rupees(value: Double): String =
    NumberFormat.getCurrencyInstance(Locale("en", "IN")).format(value)

private fun date(value: Long): String =
    SimpleDateFormat("dd MMM, h:mm a", Locale("kn", "IN")).format(Date(value))
