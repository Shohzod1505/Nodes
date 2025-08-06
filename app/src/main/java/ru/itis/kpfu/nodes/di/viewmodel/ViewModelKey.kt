package ru.itis.kpfu.nodes.di.viewmodel

import androidx.lifecycle.ViewModel
import dagger.MapKey
import kotlin.reflect.KClass

/**
 * Аннотация для ключа маппинга ViewModel в Dagger мультибиндинге.
 * @property value Класс конкретного наследника ViewModel,
 * который является ключом в карте мультибиндинга.
 */
@MapKey
@Target(AnnotationTarget.FUNCTION)
@Retention(AnnotationRetention.RUNTIME)
annotation class ViewModelKey(val value: KClass<out ViewModel>)
