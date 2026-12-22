package app.futured.kmptemplate.feature.ui.thirdScreen

import app.futured.arkitekt.annotation.GenerateFactory
import app.futured.kmptemplate.feature.ui.base.AppComponentContext
import app.futured.kmptemplate.feature.ui.base.ScreenComponent
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import org.koin.core.annotation.Factory
import org.koin.core.annotation.InjectedParam

@GenerateFactory
@Factory
internal class ThirdComponent(
    @InjectedParam componentContext: AppComponentContext,
    @InjectedParam override val navigation: ThirdScreenNavigation,
) : ScreenComponent<ThirdViewState, Nothing, ThirdScreenNavigation>(
    componentContext = componentContext,
    defaultState = ThirdViewState(),
),
    ThirdScreen,
    ThirdScreenNavigation by navigation,
    ThirdScreen.Actions {

    override val viewState: StateFlow<ThirdViewState> = componentState

    override val actions: ThirdScreen.Actions = this

    override fun onBack() = pop()

    override fun onLevelNameChange(name: String) {
        componentState.update { it.copy(levelName = name) }
    }

    override fun onImagesCountSelect(count: Int) {
        componentState.update {
            it.copy(imagesCount = count, images = defaultImages(count))
        }
    }

    // TODO: загрузка картинок появится позже
    override fun onUploadImageClick() = Unit

    // TODO: сохранение уровня появится позже
    override fun onSaveClick() = Unit
}
