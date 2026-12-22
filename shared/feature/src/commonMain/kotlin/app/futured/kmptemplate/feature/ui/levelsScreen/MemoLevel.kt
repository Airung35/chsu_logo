package app.futured.kmptemplate.feature.ui.levelsScreen

import app.futured.kmptemplate.feature.ui.secondScreen.MemoImage
import app.futured.kmptemplate.feature.ui.secondScreen.memoryColors
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList

/**
 * Уровень Мемори.
 *
 * @param id уникальный идентификатор уровня
 * @param name название уровня
 * @param images картинки для игры: цвета-заглушки или реальные файлы
 * (см. [MemoImage]).
 */
data class MemoLevel(
    val id: Int,
    val name: String,
    val images: ImmutableList<MemoImage>,
)

/**
 * Уровни по умолчанию. Сколько уровней в этом списке — столько и отобразится на экране.
 */
val memoLevels: List<MemoLevel> = listOf(
    "Свой уровень 1",
    "Проблемный звук Р",
    "Проблемный звук Л",
    "Проблемный звук Ш",
    "Проблемный звук С",
    "Проблемный звук З",
    "Проблемный звук Ж",
).mapIndexed { index, name ->
    MemoLevel(
        id = index + 1,
        name = name,
        images = if (name == ZH_LEVEL_NAME) zhLevelImages() else placeholderImages(),
    )
}

private const val ZH_LEVEL_NAME = "Проблемный звук Ж"
private const val PLACEHOLDER_IMAGES_COUNT = 15
private const val ZH_IMAGES_COUNT = 15

// Уровень со звуком Ж использует реальные картинки:
// файлы androidApp/src/main/res/drawable/memo_zh_1.png ... memo_zh_15.png
private fun zhLevelImages(): ImmutableList<MemoImage> =
    (1..ZH_IMAGES_COUNT).map { MemoImage.FileImage(resourceName = "memo_zh_$it") }.toImmutableList()

// Остальные уровни пока на цветах-заглушках
private fun placeholderImages(): ImmutableList<MemoImage> =
    memoryColors.shuffled()
        .take(PLACEHOLDER_IMAGES_COUNT)
        .map { MemoImage.ColorImage(it) }
        .toImmutableList()
