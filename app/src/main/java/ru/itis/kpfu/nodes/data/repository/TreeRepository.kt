package ru.itis.kpfu.nodes.data.repository

import kotlinx.coroutines.flow.Flow
import ru.itis.kpfu.nodes.data.model.Node

/**
 * Репозиторий для работы с древовидной структурой узлов.
 * Отвечает за получение, создание, удаление и сохранение узлов.
 */
interface TreeRepository {

    /**
     * Получить текущее состояние корневого узла с его детьми.
     * @return поток данных с текущим корнем и детьми.
     */
    fun getRootNode(): Flow<Node>

    /**
     * Получить узел по идентификатору, включая его дочерние узлы.
     * @param nodeId идентификатор узла
     * @return поток данных с узлом и его детьми
     */
    fun getNodeById(nodeId: String): Flow<Node?>

    /**
     * Добавить новый дочерний узел к родительскому.
     * @param parentId идентификатор родительского узла
     */
    suspend fun addChildNode(parentId: String)

    /**
     * Удалить узел по идентификатору.
     * @param nodeId идентификатор узла для удаления
     */
    suspend fun deleteNode(nodeId: String)

    /**
     * Сохранить текущее состояние дерева.
     */
    suspend fun saveTreeState()

}
