package pt.isel.http

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.coroutines.flow.Flow
import pt.isel.domain.ChIMPServices
import pt.isel.domain.Author
import pt.isel.domain.Channel
import pt.isel.domain.ChannelInvitation
import pt.isel.domain.Message
import pt.isel.domain.Participant
import pt.isel.domain.Permission
import pt.isel.domain.RegisterInvitation
import pt.isel.domain.User
import pt.isel.domain.UserInfoRepository
import pt.isel.http.dto.request.ChannelInvitationDto
import pt.isel.http.dto.request.CreateChannelDto
import pt.isel.http.dto.request.CreateMessageDto
import pt.isel.http.dto.request.JoinChannelByInviteDto
import pt.isel.http.dto.request.JoinPublicChannelDto
import pt.isel.http.dto.request.LoginDto
import pt.isel.http.dto.request.RegisterDto
import pt.isel.http.dto.response.ChannelInvitationResponseDto
import pt.isel.http.dto.response.ChannelResponseDto
import pt.isel.http.dto.response.MessageResponseDto
import pt.isel.http.dto.response.ParticipantResponseDto
import pt.isel.http.dto.response.RegisterInvitationResponseDto
import pt.isel.http.dto.response.TokenDto
import pt.isel.http.dto.response.UserInfoDto
import java.util.UUID


class ApiAccess(private val client: HttpClient, private val userRepo: UserInfoRepository) : ChIMPServices {
    private val url = "https://a317-188-81-146-114.ngrok-free.app"

    private suspend fun getToken(): String {
        val userInfo = userRepo.getUserInfo()
        return userInfo?.token ?: throw IllegalStateException("Token not found")
    }

    override suspend fun register(
        invitation: UUID,
        name: String,
        email: String,
        password: String
    ): User =
        client
            .post("$url/user/register") {
                contentType(ContentType.Application.Json)
                setBody(RegisterDto(invitation.toString(), name, email, password))
            }
            .body<UserInfoDto>()
            .toUser()


    override suspend fun login(name: String, password: String): String =
        client
            .post("$url/user/login") {
                contentType(ContentType.Application.Json)
                setBody(LoginDto(name, password))
            }
            .body<TokenDto>()
            .token


    override suspend fun fetchMyInfo(token: String): User =
        client
            .get("$url/user/findByToken")
            { header("Authorization", "Bearer $token") }
            .body<UserInfoDto>()
            .toUser()


    override suspend fun fetchChannel(channelId: UInt): Channel =
        client
            .get("$url/channel/$channelId") {
                header("Authorization", "Bearer ${getToken()}")
            }
            .body<ChannelResponseDto>()
            .toChannel()

    override suspend fun fetchJoinedChannels(
        name: String?,
        limit: Int?,
        skip: Int?
    ): List<Channel> =
        client
            .get("$url/channel/joined${buildQuery(name,limit,skip)}")
            { header("Authorization", "Bearer ${getToken()}") }
            .body<List<ChannelResponseDto>>()
            .map { it.toChannel() }

    override suspend fun fetchPublicChannels(
        name: String?,
        limit: Int?,
        skip: Int?
    ): List<Channel> {
        val query = buildQuery(name, limit, skip)
        return client
            .get("$url/channel/public$query") {
                header("Authorization", "Bearer ${getToken()}")
            }.body<List<ChannelResponseDto>>()
            .map { it.toChannel() }

    }
    override suspend fun fetchMessages(channelId: UInt, limit: Int?, skip: Int?): List<Message> =
        client
            .get("$url/message/$channelId/${buildQuery(null,limit,skip)}") {
                header("Authorization", "Bearer ${getToken()}")
            }
            .body<List<MessageResponseDto>>()
            .map { it.toMessage() }

    override suspend fun fetchParticipants(channelId: UInt): List<Participant> =
        client
            .get("$url/participant/channel/$channelId") {
                header("Authorization", "Bearer ${getToken()}")
            }
            .body<List<ParticipantResponseDto>>()
            .map { it.toParticipant() }

    override suspend fun fetchAuthors():List<Author>{
        return listOf(
            Author("Tiago Adriano",20,"adriano9358"),
            Author("Tomás Silva", 20,"tomas-ns"),
            Author("Gabriel Demos",20,"lazzXl")
        )
    }

    override suspend fun createChannel(name: String, description: String, isPublic: Boolean): Channel =
        client
            .post("$url/channel/create") {
                header("Authorization", "Bearer ${getToken()}")
                contentType(ContentType.Application.Json)
                setBody(CreateChannelDto(name, description, isPublic))
            }
            .body<ChannelResponseDto>()
            .toChannel()

    override suspend fun createMessage(content: String, channelId: UInt): Message =
        client
            .post("$url/message/send") {
                header("Authorization", "Bearer ${getToken()}")
                contentType(ContentType.Application.Json)
                setBody(CreateMessageDto(content, channelId))
            }
            .body<MessageResponseDto>()
            .toMessage()

    override suspend fun createRegisterInvitation(): RegisterInvitation =
        client
            .post("$url/registerInvitation/create") {
                header("Authorization", "Bearer ${getToken()}")
            }
            .body<RegisterInvitationResponseDto>()
            .toRegisterInvitation()

    override suspend fun createChannelInvitation(channelId: UInt, permission: Permission): ChannelInvitation =
        client
            .post("$url/invitation/create") {
                header("Authorization", "Bearer ${getToken()}")
                contentType(ContentType.Application.Json)
                setBody(ChannelInvitationDto(channelId, permission.name))
            }
            .body<ChannelInvitationResponseDto>()
            .toChannelInvitation()

    override suspend fun joinPublicChannel(channelId: UInt): Participant =
        client
            .post("$url/participant/join") {
                header("Authorization", "Bearer ${getToken()}")
                contentType(ContentType.Application.Json)
                setBody(JoinPublicChannelDto(channelId))
            }
            .body<ParticipantResponseDto>()
            .toParticipant()

    override suspend fun joinChannelByInvite(code: UUID): Participant =
        client
            .post("$url/participant/join-invite") {
                header("Authorization", "Bearer ${getToken()}")
                contentType(ContentType.Application.Json)
                setBody(JoinChannelByInviteDto(code.toString()))
            }
            .body<ParticipantResponseDto>()
            .toParticipant()

    override suspend fun leaveChannel(channelId: UInt) {
        client
            .delete("$url/participant/leave/$channelId") {
                header("Authorization", "Bearer ${getToken()}")
            }
    }

    private fun buildQuery(name: String?, limit:Int?, skip:Int?): String{
        val queryParams = listOfNotNull(
            name?.let { "name=$it" },
            limit?.let { "limit=$it" },
            skip?.let { "skip=$it" }
        )
        return if (queryParams.isEmpty()) ""
            else queryParams.joinToString("&", prefix = "?")

    }
}