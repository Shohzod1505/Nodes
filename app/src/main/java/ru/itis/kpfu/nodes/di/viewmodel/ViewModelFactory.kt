package ru.itis.kpfu.nodes.di.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import javax.inject.Inject
import javax.inject.Provider
import javax.inject.Singleton

/**
 * Фабрика ViewModel для создания экземпляров через Dagger.
 * Поддерживает мультикай для разных ViewModel.
 */
@Singleton
class ViewModelFactory @Inject constructor(
    private val creators: Map<Class<out ViewModel>, @JvmSuppressWildcards Provider<ViewModel>>
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        var creator = creators[modelClass]
        if (creator == null) {
            creator = creators.entries.firstOrNull { modelClass.isAssignableFrom(it.key) }?.value
        }
        if (creator == null) {
            throw IllegalArgumentException("Unknown model class $modelClass")
        }
        @Suppress("UNCHECKED_CAST")
        return creator.get() as T
    }
}

