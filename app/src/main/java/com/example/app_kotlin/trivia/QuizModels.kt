package com.example.app_kotlin.trivia

data class Question(
    val id: Int,
    val title: String,
    val options: List<String>,
    val correctIndex: Int
)

data class QuizUiState(
    val questions: List<Question> = emptyList(),
    val currentIndex: Int = 0,
    val selectedIndex: Int? = null,
    val score: Int = 0,
    val isFinished: Boolean = false,

    // Requisitos segunda parte
    val lives: Int = 3,
    val showFeedback: Boolean = false,
    val isAnswerCorrect: Boolean? = null,
    val feedbackMessage: String? = null
) {
    val currentQuestion: Question?
        get() = questions.getOrNull(currentIndex)

    val isLastQuestion: Boolean
        get() = currentIndex == questions.lastIndex

    val progressPercent: Int
        get() = if (questions.isEmpty()) 0 else ((currentIndex + 1) * 100) / questions.size
}