# Codelabs PAMN

Ejercicios de los codelabs de Android hechos en Kotlin con Jetpack Compose, todos en un mismo proyecto. La app abre un menú con un botón para cada ejercicio.

## Archivos

- `MainActivity.kt`: menú principal.
- `Birthday.kt`: codelab "Crea tu primera app".
- `Basics.kt`: codelab "Aspectos básicos de Jetpack Compose".
- `Unscramble.kt`: codelab "ViewModel y estado".

## Lo más interesante

**Tu primera app:** en Compose la interfaz se hace con funciones `@Composable` en vez de XML. Con `Column` y los `Modifier` se colocan los elementos y con `@Preview` se ve el diseño sin abrir el emulador.

**Aspectos básicos de Compose:** cuando cambia un valor guardado con `mutableStateOf`, la pantalla se actualiza sola. `rememberSaveable` mantiene el estado al girar el móvil. `LazyColumn` permite mostrar una lista de 1000 elementos sin problemas de rendimiento.

**ViewModel y estado:** la lógica del juego está en el `ViewModel` y la pantalla solo muestra los datos. Así la partida no se pierde al girar el móvil. El estado se guarda en un `StateFlow` y la pantalla lo lee con `collectAsState()`.

## Cómo ejecutarlo

Abrir el proyecto en Android Studio y ejecutarlo en un emulador con Android 7.0 o superior.
