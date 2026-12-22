package app.futured.kmptemplate.feature.ui.levelsScreen

import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

data class LevelsViewState(
    val levels: ImmutableList<MemoLevel> = persistentListOf(),
)
