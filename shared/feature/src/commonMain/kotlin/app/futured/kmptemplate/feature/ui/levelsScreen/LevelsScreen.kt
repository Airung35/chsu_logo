package app.futured.kmptemplate.feature.ui.levelsScreen

import kotlinx.coroutines.flow.StateFlow

interface LevelsScreen {

    val viewState: StateFlow<LevelsViewState>
    val actions: Actions

    interface Actions {
        fun onBack()
        fun onLevelClick(levelId: Int)
    }
}
