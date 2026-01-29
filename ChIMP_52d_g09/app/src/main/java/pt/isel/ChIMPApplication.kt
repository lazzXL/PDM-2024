package pt.isel

import android.app.Application
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import pt.isel.datastore.UserInfoPreferencesRepository
import pt.isel.domain.ChIMPServices
import pt.isel.domain.UserInfoRepository
import pt.isel.http.FakeApiAccess
import pt.isel.http.ApiAccess

interface DependenciesContainer {
    val preferencesDataStore: DataStore<Preferences>
    val userInfoRepository: UserInfoRepository
    val chimpService: ChIMPServices
}

class ChIMPApplication : Application(), DependenciesContainer {

    private val client by lazy {
        HttpClient(OkHttp) {
            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                    prettyPrint = true
                    isLenient = true
                })
            }
        }
    }

    override val chimpService: ChIMPServices by lazy {
        ApiAccess(client = client, userInfoRepository)
        //FakeApiAccess()
    }

    override val preferencesDataStore: DataStore<Preferences> by preferencesDataStore(name = "preferences")

    override val userInfoRepository: UserInfoRepository by lazy {
        UserInfoPreferencesRepository(preferencesDataStore)
    }
}