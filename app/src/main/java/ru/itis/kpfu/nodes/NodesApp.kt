package ru.itis.kpfu.nodes

import android.app.Application
import ru.itis.kpfu.nodes.di.AppComponent
import ru.itis.kpfu.nodes.di.AppModule
import ru.itis.kpfu.nodes.di.DaggerAppComponent

/**
 * Класс приложения, инициализирующий корневой компонент Dagger.
 */
class NodesApp : Application() {

    lateinit var appComponent: AppComponent
        private set

    override fun onCreate() {
        super.onCreate()
        appComponent = DaggerAppComponent.builder()
            .appModule(AppModule(this))
            .build()
    }

}
