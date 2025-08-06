package ru.itis.kpfu.nodes.di

import dagger.Component
import ru.itis.kpfu.nodes.di.viewmodel.ViewModelModule
import ru.itis.kpfu.nodes.ui.MainActivity
import javax.inject.Singleton

/**
 * Главный компонент для Dagger, предоставляющий зависимости синглтон-уровня по всему приложению.
 */
@Singleton
@Component(modules = [AppModule::class, ViewModelModule::class])
interface AppComponent {

    fun inject(mainActivity: MainActivity)
}
