package ru.itis.kpfu.nodes.data.model

import kotlinx.serialization.Serializable
import ru.itis.kpfu.nodes.utils.HashUtils
import java.util.UUID

/**
 * Модель узла дерева с названием, ссылкой на родителя и списком детей.
 *
 * @param id Уникальный идентификатор узла, вычисляемый на основе хэша.
 * @param parentId Идентификатор родительского узла или null для корня.
 * @param children Список дочерних узлов.
 * @param name Название узла, формируемое из последних 20 байт хэша.
 */
@Serializable
data class Node(
    val id: String,
    val parentId: String?,
    val children: List<Node> = emptyList(),
    val name: String
) {
    companion object {
        /**
         * Создает узел с уникальным id и именем на основе переданных данных.
         * Для корня parentId равен null.
         */
        fun createNew(parentId: String?): Node {
            val rawData = generateRandomData()
            val id = HashUtils.keccak256Last20Bytes(rawData)
            val name = id
            return Node(id = id, parentId = parentId, name = name)
        }

        /**
         * Создает корневой узел (без родителя).
         */
        fun createRoot(): Node = createNew(null)

        private fun generateRandomData(): ByteArray {
            val uuid = UUID.randomUUID()
            return uuid.toString().toByteArray()
        }
    }
}
