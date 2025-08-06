package ru.itis.kpfu.nodes.di

import android.content.Context
import dagger.Module
import dagger.Provides
import ru.itis.kpfu.nodes.data.StorageManager
import ru.itis.kpfu.nodes.data.repository.TreeRepository
import ru.itis.kpfu.nodes.data.repository.TreeRepositoryImpl
import javax.inject.Singleton

/**
 * Модуль Dagger, предоставляющий реализации репозиториев и менеджеров.
 */
@Module
class AppModule(private val context: Context) {

    /**
     * Предоставляет синглтон-реализацию TreeRepository.
     */
    @Singleton
    @Provides
    fun provideTreeRepository(storageManager: StorageManager): TreeRepository {
        return TreeRepositoryImpl(storageManager)
    }

    /**
     * Предоставляет синглтон-реализацию StorageManager.
     */
    @Singleton
    @Provides
    fun provideStorageManager(): StorageManager {
        return StorageManager(context)
    }

}
