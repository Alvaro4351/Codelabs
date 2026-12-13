# Codelabs PAMN

Ejercicios de los codelabs oficiales de Android de la asignatura **Programación de Aplicaciones Móviles Nativas** (ULPGC), escritos en **Kotlin** con **Jetpack Compose**.

Todos los codelabs están en **un único proyecto de Android Studio**. Al abrir la app se ve un menú principal, y cada tarjeta lleva a uno de los ejercicios.

## Estructura

```
app/src/main/java/com/example/codelabs/
├── MainActivity.kt   # Menú principal y navegación entre codelabs
├── Birthday.kt       # Crea tu primera app + elementos de texto
├── Basics.kt         # Aspectos básicos de Jetpack Compose
└── Unscramble.kt     # ViewModel y estado (arquitectura de apps)
```

## Codelabs realizados

### 0. Comienza a usar Android
Lectura de la introducción a Android Studio: la estructura de un proyecto (módulo `app`, `src/main`, `res`, `AndroidManifest.xml`), el sistema de compilación Gradle y el emulador.

### 1. Crea tu primera app / Elementos de texto (`Birthday.kt`)
Una tarjeta de felicitación de cumpleaños.
- Las **funciones composables** (`@Composable`) describen la UI de forma declarativa, sin XML.
- `Column` coloca elementos en vertical, y `Alignment` y `Arrangement` los colocan dentro de ella.
- Los **`Modifier`** controlan padding, tamaño y alineación, y se encadenan.
- `@Preview` muestra el diseño en Android Studio sin ejecutar la app en el emulador.

### 2. Aspectos básicos de Jetpack Compose (`Basics.kt`)
Una pantalla de bienvenida y una lista de 1000 tarjetas que se expanden con animación.
- **Estado**: `mutableStateOf` hace que Compose **recomponga** la UI cuando cambia un valor.
- La diferencia entre `remember` y `rememberSaveable`: el segundo conserva el estado aunque se gire la pantalla.
- **State hoisting**: el estado "se eleva" al composable padre y los hijos reciben valores y callbacks, por ejemplo `onContinueClicked`. Así los composables son reutilizables y fáciles de probar.
- `LazyColumn` solo compone los elementos visibles, como un `RecyclerView` pero con mucho menos código.
- Las animaciones salen con una sola línea: `animateContentSize()` anima la tarjeta cuando se expande.
- Los estilos de texto se toman de `MaterialTheme` (Material 3).

### 3. ViewModel y estado – Modern Android App Architecture (`Unscramble.kt`)
El juego *Unscramble*: adivinar una palabra con las letras desordenadas, en 10 rondas con puntuación.
- **Separación de responsabilidades**: `GameViewModel` tiene la lógica y `UnscrambleScreen` solo dibuja.
- El **`ViewModel` sobrevive a los cambios de configuración**: al girar el móvil no se pierde la partida.
- El estado de la UI es una `data class` inmutable (`GameUiState`) expuesta como `StateFlow`. La pantalla lo recoge con `collectAsState()`.
- Una **backing property** (`_uiState` privado y `uiState` público de solo lectura) hace que solo el ViewModel pueda modificar el estado.
- **Flujo unidireccional de datos (UDF)**: el estado baja del ViewModel a la UI y los eventos (escribir, comprobar, saltar) suben de la UI al ViewModel.

## Cómo ejecutarlo
1. Clonar el repositorio y abrirlo en Android Studio.
2. Esperar a que Gradle sincronice.
3. Ejecutar en un emulador o dispositivo con Android 7.0 (API 24) o superior.

