package com.example.codelabs

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Text
import com.example.codelabs.ui.theme.CodelabsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CodelabsTheme {
                Surface(Modifier.fillMaxSize().safeDrawingPadding()) {
                    App()
                }
            }
        }
    }
}

@Composable
fun App() {
    var screen by rememberSaveable { mutableIntStateOf(0) }

    BackHandler(enabled = screen != 0) { screen = 0 }

    when (screen) {
        1 -> BirthdayScreen()
        2 -> BasicsScreen()
        3 -> UnscrambleScreen()
        else -> Menu(onSelect = { screen = it })
    }
}

@Composable
fun Menu(onSelect: (Int) -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
    ) {
        Button(onClick = { onSelect(1) }, modifier = Modifier.fillMaxWidth()) {
            Text("Tu primera app")
        }
        Button(onClick = { onSelect(2) }, modifier = Modifier.fillMaxWidth()) {
            Text("Aspectos básicos de Compose")
        }
        Button(onClick = { onSelect(3) }, modifier = Modifier.fillMaxWidth()) {
            Text("ViewModel y estado")
        }
    }
}
