package app.futured.kmptemplate.feature.ui.levelsScreen

import app.futured.arkitekt.decompose.navigation.NavigationActions
import app.futured.kmptemplate.feature.ui.picker.PickerArgs
import app.futured.kmptemplate.feature.ui.picker.PickerType
import app.futured.kmptemplate.feature.ui.secondScreen.MemoImage

internal interface LevelsScreenNavigation : NavigationActions {
    fun LevelsComponent.pop()

    fun LevelsComponent.openPicker(type: PickerType, args: PickerArgs)

    fun LevelsComponent.navigateToSecond(levelImages: List<MemoImage>, difficulty: String)
}
