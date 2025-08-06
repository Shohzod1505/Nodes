package ru.itis.kpfu.nodes.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import ru.itis.kpfu.nodes.data.model.Node
import ru.itis.kpfu.nodes.data.StorageManager

/**
 * Конкретная реализация TreeRepository.
 * Управляет состоянием дерева в памяти и сохраняет/загружает состояние через StorageManager.
 *
 * @property storageManager помощник для сохранения и загрузки данных.
 */
class TreeRepositoryImpl(
    private val storageManager: StorageManager
) : TreeRepository {

    private val mutex = Mutex()
    private val rootStateFlow = MutableStateFlow<Node>(storageManager.loadRootNode() ?: Node.Companion.createRoot())

    override fun getRootNode(): Flow<Node> = rootStateFlow.asStateFlow()

    override fun getNodeById(nodeId: String): Flow<Node?> {
        return rootStateFlow.map { root ->
            findNodeById(root, nodeId)
        }
    }

    override suspend fun addChildNode(parentId: String) {
        mutex.withLock {
            val updatedRoot = addChildRecursively(rootStateFlow.value, parentId)
            rootStateFlow.value = updatedRoot
            saveTreeState()
        }
    }

    override suspend fun deleteNode(nodeId: String) {
        mutex.withLock {
            val updatedRoot = deleteNodeRecursively(rootStateFlow.value, nodeId)
            rootStateFlow.value = updatedRoot
            saveTreeState()
        }
    }

    override suspend fun saveTreeState() {
        storageManager.saveRootNode(rootStateFlow.value)
    }


    /**
     * Рекурсивный поиск узла по ID в дереве.
     */
    private fun findNodeById(root: Node, nodeId: String): Node? {
        if (root.id == nodeId) return root
        for (child in root.children) {
            val found = findNodeById(child, nodeId)
            if (found != null) return found
        }
        return null
    }

    /**
     * Рекурсивное добавление дочернего узла к родителю.
     * Возвращает новый экземпляр дерева с добавленным узлом.
     */
    private fun addChildRecursively(currentNode: Node, parentId: String): Node {
        if (currentNode.id == parentId) {
            val newChild = Node.Companion.createNew(parentId)
            return currentNode.copy(children = currentNode.children + newChild)
        }
        val updatedChildren = currentNode.children.map {
            addChildRecursively(it, parentId)
        }
        return currentNode.copy(children = updatedChildren)
    }

    /**
     * Рекурсивное удаление узла из дерева.
     * Возвращает новое дерево без удаленного узла.
     */
    private fun deleteNodeRecursively(currentNode: Node, nodeIdToDelete: String): Node {
        val filteredChildren = currentNode.children.filter { it.id != nodeIdToDelete }
            .map {
                deleteNodeRecursively(it, nodeIdToDelete)
            }
        return currentNode.copy(children = filteredChildren)
    }
}
