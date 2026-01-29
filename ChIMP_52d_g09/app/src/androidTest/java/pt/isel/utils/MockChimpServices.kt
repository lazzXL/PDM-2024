package pt.isel.utils

import pt.isel.domain.Author
import pt.isel.domain.ChIMPServices
import pt.isel.domain.Channel
import pt.isel.domain.ChannelInvitation
import pt.isel.domain.Message
import pt.isel.domain.Participant
import pt.isel.domain.Permission
import pt.isel.domain.RegisterInvitation
import pt.isel.domain.User
import java.util.UUID

class MockChimpServices : ChIMPServices {

    override suspend fun register(
        invitation: UUID,
        name: String,
        email: String,
        password: String
    ): User {
        TODO("Not yet implemented")
    }

    override suspend fun login(name: String, password: String): String {
        TODO("Not yet implemented")
    }

    override suspend fun fetchMyInfo(token: String): User {
        TODO("Not yet implemented")
    }

    override suspend fun fetchChannel(channelId: UInt): Channel {
        TODO("Not yet implemented")
    }

    override suspend fun fetchJoinedChannels(
        name: String?,
        limit: Int?,
        skip: Int?
    ): List<Channel> {
        TODO("Not yet implemented")
    }

    override suspend fun fetchPublicChannels(
        name: String?,
        limit: Int?,
        skip: Int?
    ): List<Channel> {
        TODO("Not yet implemented")
    }

    override suspend fun fetchMessages(channelId: UInt, limit: Int?, skip: Int?): List<Message> {
        TODO("Not yet implemented")
    }

    override suspend fun fetchParticipants(channelId: UInt): List<Participant> {
        TODO("Not yet implemented")
    }

    override suspend fun fetchAuthors(): List<Author> {
        TODO("Not yet implemented")
    }

    override suspend fun createChannel(
        name: String,
        description: String,
        isPublic: Boolean
    ): Channel {
        TODO("Not yet implemented")
    }

    override suspend fun createMessage(content: String, channelId: UInt): Message {
        TODO("Not yet implemented")
    }

    override suspend fun createRegisterInvitation(): RegisterInvitation {
        TODO("Not yet implemented")
    }

    override suspend fun createChannelInvitation(
        channelId: UInt,
        permission: Permission
    ): ChannelInvitation {
        TODO("Not yet implemented")
    }

    override suspend fun joinPublicChannel(channelId: UInt): Participant {
        TODO("Not yet implemented")
    }

    override suspend fun joinChannelByInvite(code: UUID): Participant {
        TODO("Not yet implemented")
    }

    override suspend fun leaveChannel(channelId: UInt) {
        TODO("Not yet implemented")
    }
}