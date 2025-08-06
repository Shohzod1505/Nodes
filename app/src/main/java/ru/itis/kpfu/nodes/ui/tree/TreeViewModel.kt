package ru.itis.kpfu.nodes.ui.tree

import androidx.lifecycle.ViewModel
import ru.itis.kpfu.nodes.data.repository.TreeRepository
import javax.inject.Inject
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

/**
 * ViewModel для управления состоянием дерева узлов.
 * @property repository Репозиторий для операций с деревом.
 */
class TreeViewModel @Inject constructor(
    private val repository: TreeRepository
) : ViewModel() {

    private val _state = MutableStateFlow<TreeViewState>(TreeViewState.Loading)
    val state: StateFlow<TreeViewState> = _state.asStateFlow()

    private val _intent = MutableSharedFlow<TreeViewIntent>()
    private var currentNodeId: String? = null
    private var currentNodeParentId: String? = null

    /**
     * Инициализация ViewModel.
     *
     * Запускает обработку интентов через функцию [handleIntents], а также
     * загружает корневой узел дерева из репозитория и инициирует открытие этого узла.
     *
     * Если корень не найден, устанавливается состояние ошибки.
     */
    init {
        handleIntents()
        viewModelScope.launch {
            val root = repository.getRootNode().first()
            if (root != null) {
                dispatch(TreeViewIntent.OpenNode(root.id))
            } else {
                _state.value = TreeViewState.Error("Не удалось загрузить корневой узел")
            }
        }
    }

    /**
     * Принимает интент от UI и запускает его обработку.
     *
     * Интенты передаются во внутренний поток [MutableSharedFlow] для последующего
     * сбора и обработки в [handleIntents].
     *
     * @param intent Интент, описывающий действие пользователя или событие UI.
     */
    fun dispatch(intent: TreeViewIntent) {
        viewModelScope.launch { _intent.emit(intent) }
    }

    private fun handleIntents() {
        viewModelScope.launch {
            _intent.collect { intent ->
                when (intent) {
                    is TreeViewIntent.OpenNode -> openNode(intent.nodeId)
                    is TreeViewIntent.AddChild -> addChild(intent.parentId)
                    is TreeViewIntent.DeleteNode -> deleteNode(intent.nodeId)
                }
            }
        }
    }

    private suspend fun openNode(nodeId: String) {
        _state.value = TreeViewState.Loading
        val node = repository.getNodeById(nodeId).first()
        if (node != null) {
            currentNodeId = node.id
            currentNodeParentId = node.parentId
            _state.value = TreeViewState.NodeScreen(node)
        } else {
            _state.value = TreeViewState.Error("Узел не найден")
        }
    }

    private suspend fun addChild(parentId: String) {
        try {
            repository.addChildNode(parentId)
            openNode(parentId)
        } catch (e: Exception) {
            _state.value = TreeViewState.Error("Ошибка добавления: ${e.message}")
        }
    }

    private suspend fun deleteNode(nodeId: String) {
        try {
            repository.deleteNode(nodeId)
            val goToNodeId = if (nodeId == currentNodeId) {
                currentNodeParentId ?: run {
                    repository.getRootNode().first().id
                }
            } else {
                currentNodeId ?: repository.getRootNode().first().id
            }
            openNode(goToNodeId)
        } catch (e: Exception) {
            _state.value = TreeViewState.Error("Ошибка удаления: ${e.message}")
        }
    }

}
