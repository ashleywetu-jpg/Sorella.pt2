package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.BagEntry
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject

private val Context.sorellaDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "sorella_kenya_prefs"
)

/**
 * Local device persistence mirroring web LocalStorage for Phase 1.0.
 * Persists shopping bag entries, saved wishlist IDs, and newsletter email.
 */
class BagPreferences(private val context: Context) {

    private object Keys {
        val BAG_JSON = stringPreferencesKey("shopping_bag_json")
        val WISHLIST_IDS = stringSetPreferencesKey("wishlist_ids")
        val NEWSLETTER_EMAIL = stringPreferencesKey("newsletter_email")
    }

    val bagEntriesFlow: Flow<List<BagEntry>> = context.sorellaDataStore.data.map { prefs ->
        decodeBag(prefs[Keys.BAG_JSON].orEmpty())
    }

    val wishlistIdsFlow: Flow<Set<String>> = context.sorellaDataStore.data.map { prefs ->
        prefs[Keys.WISHLIST_IDS] ?: emptySet()
    }

    val newsletterEmailFlow: Flow<String> = context.sorellaDataStore.data.map { prefs ->
        prefs[Keys.NEWSLETTER_EMAIL].orEmpty()
    }

    suspend fun saveBag(entries: List<BagEntry>) {
        context.sorellaDataStore.edit { prefs ->
            prefs[Keys.BAG_JSON] = encodeBag(entries)
        }
    }

    suspend fun toggleWishlist(productId: String) {
        context.sorellaDataStore.edit { prefs ->
            val current = prefs[Keys.WISHLIST_IDS]?.toMutableSet() ?: mutableSetOf()
            if (!current.add(productId)) {
                current.remove(productId)
            }
            prefs[Keys.WISHLIST_IDS] = current
        }
    }

    suspend fun saveNewsletterEmail(email: String) {
        context.sorellaDataStore.edit { prefs ->
            prefs[Keys.NEWSLETTER_EMAIL] = email.trim()
        }
    }

    private fun encodeBag(entries: List<BagEntry>): String {
        val array = JSONArray()
        for (entry in entries) {
            val obj = JSONObject()
            obj.put("productId", entry.productId)
            obj.put("size", entry.size)
            obj.put("quantity", entry.quantity)
            array.put(obj)
        }
        return array.toString()
    }

    private fun decodeBag(raw: String): List<BagEntry> {
        if (raw.isBlank()) return emptyList()
        return runCatching {
            val array = JSONArray(raw)
            buildList {
                for (i in 0 until array.length()) {
                    val obj = array.getJSONObject(i)
                    val productId = obj.optString("productId")
                    val size = obj.optString("size")
                    val quantity = obj.optInt("quantity", 0)
                    if (productId.isNotBlank() && size.isNotBlank() && quantity > 0) {
                        add(BagEntry(productId = productId, size = size, quantity = quantity))
                    }
                }
            }
        }.getOrDefault(emptyList())
    }
}
