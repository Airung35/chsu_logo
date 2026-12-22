package app.futured.kmptemplate.feature.ui.firstScreen

import app.futured.arkitekt.annotation.GenerateFactory
import app.futured.kmptemplate.feature.ui.base.AppComponentContext
import app.futured.kmptemplate.feature.ui.base.ScreenComponent
import kotlinx.coroutines.flow.StateFlow
import org.koin.core.annotation.Factory
import org.koin.core.annotation.InjectedParam

@Factory
@GenerateFactory
internal class FirstComponent(
    @InjectedParam componentContext: AppComponentContext,
    @InjectedParam override val navigation: FirstScreenNavigation,
) : ScreenComponent<FirstViewState, Nothing, FirstScreenNavigation>(
    componentContext = componentContext,
    defaultState = FirstViewState(),
),
    FirstScreen,
    FirstScreenNavigation by navigation,
    FirstScreen.Actions {

    override val viewState: StateFlow<FirstViewState> = componentState
    override val actions: FirstScreen.Actions = this

    override fun onPickMemo() = navigateToLevels()

    override fun onPickMemoBuilder() = navigateToThird("hello third")
}
