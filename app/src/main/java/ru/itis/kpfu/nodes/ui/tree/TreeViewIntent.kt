package ru.itis.kpfu.nodes.ui.tree

/**
 * События от UI, которые описывают пользовательские действия и намерения.
 */
sealed class TreeViewIntent {
    /**
     * Открыть узел дерева по идентификатору.
     * @param nodeId ID узла
     */
    data class OpenNode(val nodeId: String) : TreeViewIntent()

    /**
     * Добавить дочерний узел к указанному родителю.
     * @param parentId ID родителя
     */
    data class AddChild(val parentId: String) : TreeViewIntent()

    /**
     * Удалить узел по идентификатору.
     * @param nodeId ID удаляемого узла
     */
    data class DeleteNode(val nodeId: String) : TreeViewIntent()
}

