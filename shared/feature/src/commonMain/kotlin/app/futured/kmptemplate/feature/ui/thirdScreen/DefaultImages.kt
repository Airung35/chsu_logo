package app.futured.kmptemplate.feature.ui.thirdScreen

import app.futured.kmptemplate.feature.ui.secondScreen.MemoImage
import app.futured.kmptemplate.feature.ui.secondScreen.memoryColors
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList

// TODO: заменить цвета-заглушки на реальные картинки уровня
internal fun defaultImages(count: Int): ImmutableList<MemoImage> =
    memoryColors.take(count).map { MemoImage.ColorImage(it) }.toImmutableList()
