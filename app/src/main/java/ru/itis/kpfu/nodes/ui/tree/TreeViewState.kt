package ru.itis.kpfu.nodes.ui.tree

import ru.itis.kpfu.nodes.data.model.Node

/**
 * Состояния экрана дерева для управления UI.
 */
sealed class TreeViewState {
    /**
     * Экран в состоянии загрузки данных.
     */
    object Loading : TreeViewState()

    /**
     * Отображение конкретного узла с его потомками.
     * @param node текущий узел дерева
     */
    data class NodeScreen(val node: Node) : TreeViewState()

    /**
     * Ошибка при работе с деревом.
     * @param message описание ошибки
     */
    data class Error(val message: String) : TreeViewState()
}

