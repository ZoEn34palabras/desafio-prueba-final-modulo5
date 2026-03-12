package com.example.app_kotlin.trivia

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class QuizViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(
        QuizUiState(
            questions = seedQuestions()
        )
    )

    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()

    fun onSelectedOption(index: Int) {
        val current = _uiState.value

        if (current.isFinished) return
        if (current.showFeedback) return

        _uiState.value = current.copy(selectedIndex = index)
    }

    fun onConfirmAnswer() {
        val current = _uiState.value

        if (current.isFinished) return

        // Primer click: revisar respuesta y mostrar feedback
        if (!current.showFeedback) {
            val selected = current.selectedIndex ?: return
            val currentQuestion = current.currentQuestion ?: return

            val isCorrect = selected == currentQuestion.correctIndex
            val newScore = if (isCorrect) current.score + 100 else current.score
            val newLives = if (isCorrect) current.lives else current.lives - 1
            val finishedByLives = newLives <= 0

            _uiState.value = current.copy(
                score = newScore,
                lives = newLives,
                showFeedback = true,
                isAnswerCorrect = isCorrect,
                feedbackMessage = if (isCorrect) "✔ Correcto" else "❌ Incorrecto",
                isFinished = finishedByLives
            )
            return
        }

        // Segundo click: avanzar o terminar
        val nextIndex = current.currentIndex + 1
        val finishedByQuestions = nextIndex >= current.questions.size

        _uiState.value = current.copy(
            currentIndex = nextIndex,
            selectedIndex = null,
            isFinished = finishedByQuestions,
            showFeedback = false,
            isAnswerCorrect = null,
            feedbackMessage = null
        )
    }

    fun restartQuiz() {
        _uiState.value = QuizUiState(
            questions = seedQuestions(),
            feedbackMessage = null
        )
    }

    private fun seedQuestions(): List<Question> {
        return listOf(
            Question(
                id = 1,
                title = "¿Qué palabra clave se usa para declarar una variable inmutable en Kotlin?",
                options = listOf("var", "val", "let", "const"),
                correctIndex = 1
            ),
            Question(
                id = 2,
                title = "En Jetpack Compose, ¿qué anotación marca una función como UI?",
                options = listOf("@UI", "@Widget", "@Composable", "@Compose"),
                correctIndex = 2
            ),
            Question(
                id = 3,
                title = "¿Qué componente se usa para listas eficientes y scrolleables?",
                options = listOf("Column", "RecyclerView", "Stack", "LazyColumn"),
                correctIndex = 3
            ),
            Question(
                id = 4,
                title = "¿Qué objeto contiene los datos para restaurar el estado de una Activity?",
                options = listOf("intentData", "savedInstanceState", "activityState", "bundleConfig"),
                correctIndex = 1
            ),
            Question(
                id = 5,
                title = "¿Qué función se usa normalmente para mostrar contenido Compose en una Activity?",
                options = listOf("setView", "setScreen", "setContent", "showContent"),
                correctIndex = 2
            ),
            Question(
                id = 6,
                title = "¿Cuál de estas opciones permite observar estado en Compose?",
                options = listOf("remember", "collect", "launch", "Bundle"),
                correctIndex = 0
            ),
            Question(
                id = 7,
                title = "¿Qué contenedor se usa para apilar elementos verticalmente en Compose?",
                options = listOf("Row", "Column", "Box", "Stack"),
                correctIndex = 1
            ),
            Question(
                id = 8,
                title = "¿Qué función recuerda un valor entre recomposiciones?",
                options = listOf("remember", "mutableList", "launch", "saveState"),
                correctIndex = 0
            ),
            Question(
                id = 9,
                title = "¿Qué componente permite una barra superior en Material 3?",
                options = listOf("TopAppBar", "HeaderBar", "ActionBar", "TitleBar"),
                correctIndex = 0
            ),
            Question(
                id = 10,
                title = "¿Qué componente de Compose se usa para un botón de selección única?",
                options = listOf("Checkbox", "RadioButton", "Switch", "Slider"),
                correctIndex = 1
            ),
            Question(
                id = 11,
                title = "¿Qué palabra clave define una clase de datos en Kotlin?",
                options = listOf("model", "class", "data", "entity"),
                correctIndex = 2
            ),
            Question(
                id = 12,
                title = "¿Qué función de Kotlin se usa para obtener un elemento por índice seguro?",
                options = listOf("getAt", "find", "getOrNull", "safeGet"),
                correctIndex = 2
            ),
            Question(
                id = 13,
                title = "¿Qué componente se usa para diseño libre superpuesto en Compose?",
                options = listOf("Column", "LazyColumn", "Box", "Row"),
                correctIndex = 2
            ),
            Question(
                id = 14,
                title = "¿Qué objeto administra estado UI en arquitectura MVVM?",
                options = listOf("Repository", "Service", "ViewModel", "Intent"),
                correctIndex = 2
            ),
            Question(
                id = 15,
                title = "¿Qué flujo observable estás usando en este proyecto?",
                options = listOf("LiveData", "StateFlow", "SharedPrefs", "BundleFlow"),
                correctIndex = 1
            )
        )
    }
}