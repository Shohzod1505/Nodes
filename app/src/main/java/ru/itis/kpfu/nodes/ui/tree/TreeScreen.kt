package ru.itis.kpfu.nodes.ui.tree

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.itis.kpfu.nodes.data.model.Node

/**
 * Compose экран, отображающий текущее состояние дерева и реагирующий на события UI.
 *
 * @param viewModel ViewModel, предоставляющий state и принимающий события.
 */
@Composable
fun TreeScreen(viewModel: TreeViewModel) {

    val state by viewModel.state.collectAsState()

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        when (val s = state) {
            is TreeViewState.Loading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            is TreeViewState.Error -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Ошибка: ${s.message}",
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }

            is TreeViewState.NodeScreen -> {
                NodeView(
                    node = s.node,
                    onAddChild = { viewModel.dispatch(TreeViewIntent.AddChild(s.node.id)) },
                    onDeleteNode = { viewModel.dispatch(TreeViewIntent.DeleteNode(s.node.id)) },
                    onChildClick = { childId -> viewModel.dispatch(TreeViewIntent.OpenNode(childId)) },
                    onParentClick = {
                        s.node.parentId?.let { parentId ->
                            viewModel.dispatch(TreeViewIntent.OpenNode(parentId))
                        }
                    }
                )
            }
        }
    }
}

/**
 * Отображение одного узла с его дочерними элементами и доступными действиями.
 *
 * @param node узел для отображения
 * @param onAddChild обработчик добавления дочернего узла
 * @param onDeleteNode обработчик удаления текущего узла
 * @param onChildClick обработчик клика по дочернему узлу для навигации
 * @param onParentClick обработчик клика по родительскому узлу для навигации
 */
@Composable
fun NodeView(
    node: Node,
    onAddChild: () -> Unit,
    onDeleteNode: () -> Unit,
    onChildClick: (String) -> Unit,
    onParentClick: (() -> Unit)? = null
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        if (node.parentId != null && onParentClick != null) {
            Text(
                text = "← К родителю",
                modifier = Modifier
                    .clickable { onParentClick() }
                    .padding(vertical = 8.dp)
                    .fillMaxWidth(),
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.SemiBold
            )
            Divider(color = MaterialTheme.colorScheme.outline)
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Текущий узел",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 4.dp)
        )
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = node.name,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "Детей: ${node.children.size}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.outline,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = onAddChild,
                modifier = Modifier.weight(1f)
            ) {
                Text("Добавить потомка")
            }
            if (node.parentId != null) {
                OutlinedButton(
                    onClick = onDeleteNode,
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Text("Удалить")
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Дочерние узлы",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        if (node.children.isEmpty()) {
            Text(
                text = "Нет потомков",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.outline
            )
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(node.children) { child ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onChildClick(child.id) },
                        shape = RoundedCornerShape(6.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Row(
                            modifier = Modifier
                                .padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = child.name,
                                fontSize = 14.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }
    }
}
