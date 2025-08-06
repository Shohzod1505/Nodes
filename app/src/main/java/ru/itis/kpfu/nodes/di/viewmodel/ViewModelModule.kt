package ru.itis.kpfu.nodes.di.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap
import dagger.multibindings.ClassKey
import ru.itis.kpfu.nodes.ui.tree.TreeViewModel

/**
 * Модуль Dagger для предоставления ViewModel и фабрики ViewModelProvider.
 */
@Module
abstract class ViewModelModule {

    /**
     * Привязывает фабрику ViewModelFactory, которая создаёт ViewModel по карте провайдеров.
     *
     * @param factory Реализация ViewModelProvider.Factory
     * @return Фабрика ViewModelProvider.Factory для инъекции в UI компоненты
     */
    @Binds
    abstract fun bindViewModelFactory(factory: ViewModelFactory): ViewModelProvider.Factory

    /**
     * Привязывает конкретный ViewModel [TreeViewModel] в карту ViewModel провайдеров Dagger.
     *
     * @param treeViewModel Экземпляр [TreeViewModel]
     * @return Объект [ViewModel] для мультибиндинга в карту поставщиков
     */
    @Binds
    @IntoMap
    @ViewModelKey(TreeViewModel::class)
    abstract fun bindTreeViewModel(treeViewModel: TreeViewModel): ViewModel
}
