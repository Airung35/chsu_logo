package app.futured.kmptemplate.feature.ui.levelsScreen

import app.futured.arkitekt.annotation.GenerateFactory
import app.futured.arkitekt.decompose.navigation.resultFlow
import app.futured.kmptemplate.feature.navigation.result.NavigationResultKeys
import app.futured.kmptemplate.feature.ui.base.AppComponentContext
import app.futured.kmptemplate.feature.ui.base.ScreenComponent
import app.futured.kmptemplate.feature.ui.picker.PickerArgs
import app.futured.kmptemplate.feature.ui.picker.PickerType
import com.arkivanov.essenty.lifecycle.doOnCreate
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import org.koin.core.annotation.Factory
import org.koin.core.annotation.InjectedParam

@GenerateFactory
@Factory
internal class LevelsComponent(
    @InjectedParam componentContext: AppComponentContext,
    @InjectedParam override val navigation: LevelsScreenNavigation,
) : ScreenComponent<LevelsViewState, Nothing, LevelsScreenNavigation>(
    componentContext = componentContext,
    defaultState = LevelsViewState(),
),
    LevelsScreen,
    LevelsScreenNavigation by navigation,
    LevelsScreen.Actions {

    override val viewState: StateFlow<LevelsViewState> = componentState
    override val actions: LevelsScreen.Actions = this
    private val pickerResults = resultFlow(NavigationResultKeys.Picker)

    // Уровень, для которого сейчас открыт выбор сложности
    private var pendingLevel: MemoLevel? = null

    init {
        lifecycle.doOnCreate {
            loadLevels()
            collectPickerResults()
        }
    }

    override fun onBack() = pop()

    override fun onLevelClick(levelId: Int) {
        pendingLevel = componentState.value.levels.firstOrNull { it.id == levelId }
        openPicker(PickerType.Difficulty, PickerArgs(NavigationResultKeys.Picker))
    }

    private fun loadLevels() {
        componentState.update { it.copy(levels = memoLevels.toImmutableList()) }
    }

    private fun collectPickerResults() {
        pickerResults
            .onEach { selection ->
                pendingLevel?.let { level -> navigateToSecond(level.images, selection) }
            }
            .launchIn(lifecycleScope)
    }
}
