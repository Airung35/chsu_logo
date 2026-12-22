package app.futured.kmptemplate.feature.ui.secondScreen

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Картинка для игры Мемори: либо цвет-заглушка, либо файл изображения.
 *
 * [FileImage] — имя файла в `androidApp/src/main/res/drawable/` без расширения,
 * например `memo_zh_1` для файла `memo_zh_1.png`.
 */
@Serializable
sealed interface MemoImage {

    @Serializable
    @SerialName("color")
    data class ColorImage(val color: Long) : MemoImage

    @Serializable
    @SerialName("file")
    data class FileImage(val resourceName: String) : MemoImage
}
