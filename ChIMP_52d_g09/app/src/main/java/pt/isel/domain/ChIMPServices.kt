package pt.isel.domain

import java.util.UUID
import kotlinx.coroutines.flow.Flow


interface ChIMPServices {

    suspend fun register(
        invitation: UUID,
        name: String,
        email: String,
        password: String,
    ) : User

    suspend fun login(
        name: String,
        password: String,
    ) : String

    suspend fun fetchMyInfo(token: String): User

    suspend fun fetchChannel(
        channelId: UInt,
    ): Channel

    suspend fun fetchJoinedChannels(
        name: String? = null,
        limit: Int? = null,
        skip: Int? = null,
    ): List<Channel>

    suspend fun fetchPublicChannels(
        name: String? = null,
        limit: Int? = null,
        skip: Int? = null,
    ): List<Channel>

    suspend fun fetchMessages(
        channelId:UInt,
        limit: Int? = null,
        skip: Int? = null,
    ): List<Message>

    suspend fun fetchParticipants(
        channelId: UInt,
    ): List<Participant>

    suspend fun fetchAuthors():List<Author>

    suspend fun createChannel(
        name: String,
        description: String,
        isPublic: Boolean,
    ): Channel

    suspend fun createMessage(
        content: String,
        channelId: UInt,
    ): Message

    suspend fun createRegisterInvitation(): RegisterInvitation

    suspend fun createChannelInvitation(
        channelId: UInt,
        permission: Permission
    ): ChannelInvitation

    suspend fun joinPublicChannel(
        channelId: UInt,
    ): Participant

    suspend fun joinChannelByInvite(
        code: UUID,
    ): Participant

    suspend fun leaveChannel(
        channelId: UInt,
    )
}


