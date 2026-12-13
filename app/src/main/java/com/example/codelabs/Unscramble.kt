package com.example.codelabs

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

val words = listOf(
    "android", "kotlin", "pantalla", "teclado", "boton", "estado", "columna",
    "tarjeta", "imagen", "texto", "lista", "modelo", "datos", "funcion",
    "clase", "objeto", "emulador", "proyecto", "palmera", "canarias"
)

data class GameUiState(
    val word: String = "",
    val scrambled: String = "",
    val guess: String = "",
    val round: Int = 1,
    val score: Int = 0,
    val wrong: Boolean = false,
    val gameOver: Boolean = false
)

class GameViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(newRound(GameUiState()))
    val uiState: StateFlow<GameUiState> = _uiState.asStateFlow()

    fun updateGuess(text: String) {
        _uiState.update { it.copy(guess = text) }
    }

    fun check() {
        val state = _uiState.value
        if (state.guess.trim().equals(state.word, ignoreCase = true)) {
            next(state.score + 20)
        } else {
            _uiState.update { it.copy(wrong = true, guess = "") }
        }
    }

    fun skip() {
        next(_uiState.value.score)
    }

    fun restart() {
        _uiState.value = newRound(GameUiState())
    }

    private fun next(score: Int) {
        val state = _uiState.value
        if (state.round == 10) {
            _uiState.value = state.copy(score = score, gameOver = true)
        } else {
            _uiState.value = newRound(state.copy(score = score, round = state.round + 1))
        }
    }

    private fun newRound(state: GameUiState): GameUiState {
        val word = words.random()
        var scrambled = word.toList().shuffled().joinToString("")
        while (scrambled == word) {
            scrambled = word.toList().shuffled().joinToString("")
        }
        return state.copy(word = word, scrambled = scrambled, guess = "", wrong = false)
    }
}

@Composable
fun UnscrambleScreen(viewModel: GameViewModel = viewModel()) {
    val state by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (state.gameOver) {
            Text("¡Fin del juego!", style = MaterialTheme.typography.headlineMedium)
            Text("Puntuación: ${state.score}")
            Button(onClick = { viewModel.restart() }) {
                Text("Jugar de nuevo")
            }
        } else {
            Text("Ronda ${state.round}/10")
            Text(state.scrambled, style = MaterialTheme.typography.displayMedium)
            OutlinedTextField(
                value = state.guess,
                onValueChange = { viewModel.updateGuess(it) },
                label = { Text(if (state.wrong) "¡Incorrecto!" else "Tu respuesta") },
                isError = state.wrong,
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Button(onClick = { viewModel.check() }, modifier = Modifier.fillMaxWidth()) {
                Text("Comprobar")
            }
            OutlinedButton(onClick = { viewModel.skip() }, modifier = Modifier.fillMaxWidth()) {
                Text("Saltar")
            }
            Text("Puntuación: ${state.score}")
        }
    }
}
