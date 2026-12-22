package app.futured.kmptemplate.feature.ui.thirdScreen

import app.futured.kmptemplate.feature.ui.secondScreen.MemoImage
import kotlinx.collections.immutable.ImmutableList

data class ThirdViewState(
    val levelName: String = "",
    val imagesCount: Int = DEFAULT_IMAGES_COUNT,
    // Пока заглушки-цвета, позже заменить на реальные изображения
    val images: ImmutableList<MemoImage> = defaultImages(DEFAULT_IMAGES_COUNT),
) {
    companion object {
        const val DEFAULT_IMAGES_COUNT = 5
        val IMAGES_COUNT_VARIANTS: List<Int> = listOf(5, 10, 15)
    }
}
