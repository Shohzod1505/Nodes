package ru.itis.kpfu.nodes.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import ru.itis.kpfu.nodes.NodesApp
import ru.itis.kpfu.nodes.ui.theme.NodesTheme
import ru.itis.kpfu.nodes.ui.tree.TreeScreen
import ru.itis.kpfu.nodes.ui.tree.TreeViewModel
import javax.inject.Inject

class MainActivity : ComponentActivity() {

    @Inject
    lateinit var viewModelFactory: ViewModelProvider.Factory
    private lateinit var viewModel: TreeViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        (application as NodesApp).appComponent.inject(this)
        super.onCreate(savedInstanceState)
        viewModel = ViewModelProvider(this, viewModelFactory)[TreeViewModel::class.java]

        setContent {
            NodesTheme {
                TreeScreen(viewModel)
            }
        }
    }
}
