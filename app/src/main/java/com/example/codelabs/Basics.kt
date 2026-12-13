package com.example.codelabs

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun BasicsScreen() {
    var showOnboarding by rememberSaveable { mutableStateOf(true) }

    if (showOnboarding) {
        Onboarding(onContinue = { showOnboarding = false })
    } else {
        Greetings()
    }
}

@Composable
fun Onboarding(onContinue: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("¡Bienvenido a Basics Codelab!")
        Button(onClick = onContinue, modifier = Modifier.padding(24.dp)) {
            Text("Continuar")
        }
    }
}

@Composable
fun Greetings(names: List<String> = List(1000) { "$it" }) {
    LazyColumn {
        items(names) { name ->
            Greeting(name)
        }
    }
}

@Composable
fun Greeting(name: String) {
    var expanded by rememberSaveable { mutableStateOf(false) }

    Card(modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)) {
        Row(modifier = Modifier.padding(16.dp).animateContentSize()) {
            Column(modifier = Modifier.weight(1f)) {
                Text("Hola,")
                Text(name, style = MaterialTheme.typography.headlineMedium)
                if (expanded) {
                    Text("Composem ipsum color sit lazy, padding theme elit, sed do bouncy.")
                }
            }
            TextButton(onClick = { expanded = !expanded }) {
                Text(if (expanded) "Ver menos" else "Ver más")
            }
        }
    }
}
