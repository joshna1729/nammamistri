package com.nammamistri.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.nammamistri.app.ui.NammaMistriApp
import com.nammamistri.app.ui.NammaMistriViewModel
import com.nammamistri.app.ui.theme.NammaMistriTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val viewModel: NammaMistriViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NammaMistriTheme {
                NammaMistriApp(viewModel)
            }
        }
    }
}
