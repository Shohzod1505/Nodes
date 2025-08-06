package ru.itis.kpfu.nodes.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import ru.itis.kpfu.nodes.data.model.Node

/**
 * Менеджер хранения состояния дерева узлов с помощью DataStore Preferences.
 *
 * @param context контекст приложения.
 */
class StorageManager(private val context: Context) {

    private val Context.dataStore by preferencesDataStore(name = "tree_prefs")
    private val KEY_TREE = stringPreferencesKey("tree_json")
    private val json = Json { prettyPrint = true; ignoreUnknownKeys = true }

    /**
     * Загружает корневой узел дерева из DataStore.
     * @return загруженный узел или null, если данных нет.
     */
    fun loadRootNode(): Node? = runBlocking {
        val preferences = context.dataStore.data.first()
        preferences[KEY_TREE]?.let {
            try {
                json.decodeFromString<Node>(it)
            } catch (e: Exception) {
                null
            }
        }
    }

    /**
     * Сохраняет корневой узел дерева в DataStore.
     * @param rootNode узел для сохранения.
     */
    fun saveRootNode(rootNode: Node) = runBlocking {
        val data = json.encodeToString(rootNode)
        context.dataStore.edit { prefs ->
            prefs[KEY_TREE] = data
        }
    }

}
