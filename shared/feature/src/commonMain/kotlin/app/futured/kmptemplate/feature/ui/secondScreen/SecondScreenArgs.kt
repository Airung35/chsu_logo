package app.futured.kmptemplate.feature.ui.secondScreen

import kotlinx.serialization.Serializable

@Serializable
data class SecondScreenArgs(
    val difficulty: String,
    // Картинки выбранного уровня. Пустой список = фолбэк на стандартный набор (deep link).
    val images: List<MemoImage> = emptyList(),
)
