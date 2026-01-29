package pt.isel.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import pt.isel.domain.UserInfo
import pt.isel.domain.UserInfoRepository

private val ID_KEY = stringPreferencesKey("id")
private val NAME_KEY = stringPreferencesKey("name")
private val TOKEN_KEY = stringPreferencesKey("token")

class UserInfoPreferencesRepository(private val store: DataStore<Preferences>) : UserInfoRepository {

    override val userInfo: Flow<UserInfo?> =
        store.data.map { preferences ->
            val id = preferences[ID_KEY]?.toUIntOrNull()
            val name = preferences[NAME_KEY]
            val token = preferences[TOKEN_KEY]
            if (id == null && name == null && token == null) null
            else UserInfo(id, name, token)
        }

    override suspend fun getUserInfo(): UserInfo? =
        userInfo.firstOrNull()

    override suspend fun updateUserInfo(userInfo: UserInfo) {
        store.edit { preferences ->
            preferences[ID_KEY] = userInfo.id?.toString() ?: ""
            preferences[NAME_KEY] = userInfo.name ?: ""
            preferences[TOKEN_KEY] = userInfo.token ?: ""
        }
    }

    override suspend fun clearUserInfo() {
        store.edit { it.clear() }
    }

}