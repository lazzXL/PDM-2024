package pt.isel.api

import io.ktor.client.HttpClient

import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.HttpRequestData
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.json
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertNotNull
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.Json
import org.junit.Test
import pt.isel.domain.Permission
import pt.isel.http.ApiAccess
import pt.isel.http.dto.response.*
import java.util.UUID

/*
class ApiAccessTests {
    private val knownUserName = "Marco"
    private val knownUserPassword = "Marco1999"
    private val knownToken = "-XBSYF24wTgh9SFNvfYYr9T9_eis1SKCwN63gDTAA2o="
    private val knownRegisterInvitation = "4ac5afc2-2a9f-48ff-8a44-12174765faaa"
    private val knownChannelId = 102u
    private val knownChannelName = "Canal teste1"
    private val knownChannelInvitation = "33ecdb82-daa2-471a-8e72-3c22aeedcfcf"
    private val knownMessageContent = "Test"
    
    private fun createApiAccess(httpClient: HttpClient) = ApiAccess(httpClient)

    private fun createTestClient(mockEngine: MockEngine) = HttpClient(mockEngine) {
        install(ContentNegotiation) {
            json()
        }
    }

    private fun createMockEngine(response: String, status: HttpStatusCode = HttpStatusCode.OK) = MockEngine { request ->
        respond(
            content = response,
            headers = headersOf("Content-Type" to listOf(ContentType.Application.Json.toString())),
            status = status
        )
    }

    @Test
    fun testLogin() {
        val mockEngine = createMockEngine("""{"token": "$knownToken"}""")
        val testClient = createTestClient(mockEngine)
        val testApiAccess = createApiAccess(testClient)
        

        val token = runBlocking {
            testApiAccess.login(knownUserName, knownUserPassword)
        }
        assertNotNull(token)
        assertEquals(knownToken, token)
    }

    @Test
    fun testFetchMyInfo() {
        val mockEngine = createMockEngine("""{"id": 1, "name": "$knownUserName", "email": "marco@example.com"}""")
        val testClient = createTestClient(mockEngine)
        val testApiAccess = createApiAccess(testClient)
        

        val user = runBlocking {
            testApiAccess.fetchMyInfo(knownToken)
        }
        assertNotNull(user)
        assertEquals(knownUserName, user.name)
    }

    @Test
    fun testRegister() {
        val mockEngine = createMockEngine("""{"id": 1, "name": "$knownUserName", "email": "test2@email.com"}""")
        val testClient = createTestClient(mockEngine)
        val testApiAccess = createApiAccess(testClient)
        

        val user = runBlocking {
            testApiAccess.register(
                invitation = UUID.fromString(knownRegisterInvitation),
                name = "User" + (1000..9999).random(),
                email = "test2@email.com",
                password = knownUserPassword,
            )
        }
        assertNotNull(user)
        assertEquals(knownUserName, user.name)
    }

    @Test
    fun testFetchChannel() {
        val mockEngine = createMockEngine("""{"id": $knownChannelId, "name": "$knownChannelName", "description": "Test", "visibility": "PUBLIC", "adminId": 1}""")
        val testClient = createTestClient(mockEngine)
        val testApiAccess = createApiAccess(testClient)
        

        val channel = runBlocking {
            testApiAccess.fetchChannel(knownChannelId)
        }
        assertNotNull(channel)
        assertEquals(knownChannelName, channel.name)
    }

    @Test
    fun testFetchJoinedChannels() {
        val mockEngine = createMockEngine("""[{"id": $knownChannelId, "name": "$knownChannelName", "description": "Test", "visibility": "PUBLIC", "adminId": 1}]""")
        val testClient = createTestClient(mockEngine)
        val testApiAccess = createApiAccess(testClient)
        

        val channels = runBlocking {
            testApiAccess.fetchJoinedChannels()
        }
        assertNotNull(channels)
        channels.find { it.id == knownChannelId }?.let {
            assertEquals(knownChannelName, it.name)
        }
    }

    @Test
    fun testFetchPublicChannels() {
        val mockEngine = createMockEngine("""[{"id": $knownChannelId, "name": "$knownChannelName", "description": "Test", "visibility": "PUBLIC", "adminId": 1}]""")
        val testClient = createTestClient(mockEngine)
        val testApiAccess = createApiAccess(testClient)
        

        val channels = runBlocking {
            testApiAccess.fetchPublicChannels()
        }
        assertNotNull(channels)
        channels.find { it.id == knownChannelId }?.let {
            assertEquals(knownChannelName, it.name)
        }
    }

    @Test
    fun testFetchMessages() {
        val mockEngine = createMockEngine("""[{"id": 1, "content": "$knownMessageContent", "channelId": $knownChannelId, "authorId": 1, "timestamp": 1633036800}]""")
        val testClient = createTestClient(mockEngine)
        val testApiAccess = createApiAccess(testClient)
        

        val messages = runBlocking {
            testApiAccess.fetchMessages(knownChannelId)
        }
        assertNotNull(messages)
        assertNotNull(messages.find { it.content == knownMessageContent })
    }

    @Test
    fun testFetchParticipants() {
        val mockEngine = createMockEngine("""[{"user": {"id": 1, "name": "$knownUserName", "email": "marco@example.com"}, "joinedAt": 1633036800}]""")
        val testClient = createTestClient(mockEngine)
        val testApiAccess = createApiAccess(testClient)
        

        val participants = runBlocking {
            testApiAccess.fetchParticipants(knownChannelId)
        }
        assertNotNull(participants)
        assertNotNull(participants.find { it.user.name == knownUserName })
    }

    @Test
    fun testCreateChannel() {
        val mockEngine = createMockEngine("""{"id": $knownChannelId, "name": "$knownChannelName", "description": "Test", "visibility": "PUBLIC", "adminId": 1}""")
        val testClient = createTestClient(mockEngine)
        val testApiAccess = createApiAccess(testClient)
        

        val channel = runBlocking {
            testApiAccess.createChannel(
                name = "Channel" + (1000..9999).random(),
                description = "Test",
                isPublic = true,
            )
        }
        assertNotNull(channel)
        assertEquals(knownChannelName, channel.name)
    }

    @Test
    fun testCreateMessage() {
        val mockEngine = createMockEngine("""{"id": 1, "content": "$knownMessageContent", "channelId": $knownChannelId, "authorId": 1, "timestamp": 1633036800}""")
        val testClient = createTestClient(mockEngine)
        val testApiAccess = createApiAccess(testClient)
        

        val message = runBlocking {
            testApiAccess.createMessage(
                content = knownMessageContent,
                channelId = knownChannelId,
            )
        }
        assertNotNull(message)
        assertEquals(knownMessageContent, message.content)
    }

    @Test
    fun testCreateRegisterInvitation() {
        val mockEngine = createMockEngine("""{"id": "4ac5afc2-2a9f-48ff-8a44-12174765faaa", "code": "INVITE123", "createdAt": 1633036800, "expiresAt": 1633123200}""")
        val testClient = createTestClient(mockEngine)
        val testApiAccess = createApiAccess(testClient)
        

        val invitation = runBlocking {
            testApiAccess.createRegisterInvitation()
        }
        assertNotNull(invitation)
    }

    @Test
    fun testCreateChannelInvitation() {
        val mockEngine = createMockEngine("""{"id": "33ecdb82-daa2-471a-8e72-3c22aeedcfcf", "channelId": $knownChannelId, "permission": "READ_ONLY", "createdAt": 1633036800, "expiresAt": 1633123200}""")
        val testClient = createTestClient(mockEngine)
        val testApiAccess = createApiAccess(testClient)
        

        val invitation = runBlocking {
            testApiAccess.createChannelInvitation(
                channelId = knownChannelId,
                permission = Permission.READ_ONLY,
            )
        }
        assertNotNull(invitation)
    }

    @Test
    fun testJoinPublicChannel() {
        val mockEngine = createMockEngine("""{"user": {"id": 1, "name": "$knownUserName", "email": "marco@example.com"}, "joinedAt": 1633036800}""")
        val testClient = createTestClient(mockEngine)
        val testApiAccess = createApiAccess(testClient)
        

        val participant = runBlocking {
            testApiAccess.joinPublicChannel(knownChannelId)
        }
        assertNotNull(participant)
    }

    @Test
    fun testJoinChannelByInvite() {
        val mockEngine = createMockEngine("""{"user": {"id": 1, "name": "$knownUserName", "email": "marco@example.com"}, "joinedAt": 1633036800}""")
        val testClient = createTestClient(mockEngine)
        val testApiAccess = createApiAccess(testClient)

        val participant = runBlocking {
            testApiAccess.joinChannelByInvite(UUID.fromString(knownChannelInvitation))
        }
        assertNotNull(participant)
    }

    @Test
    fun testLeaveChannel() {
        val mockEngine = createMockEngine("", HttpStatusCode.NoContent)
        val testClient = createTestClient(mockEngine)
        val testApiAccess = createApiAccess(testClient)
        

        runBlocking {
            testApiAccess.leaveChannel(knownChannelId + 1u)
        }
        runBlocking {
            val participants = testApiAccess.fetchParticipants(knownChannelId)
            assertEquals(0, participants.size)
        }
    }
}


 */