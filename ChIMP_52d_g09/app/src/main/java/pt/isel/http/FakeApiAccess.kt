package pt.isel.http

import kotlinx.coroutines.delay
import pt.isel.domain.Author
import pt.isel.domain.ChIMPServices
import pt.isel.domain.Channel
import pt.isel.domain.ChannelInvitation
import pt.isel.domain.Email
import pt.isel.domain.Message
import pt.isel.domain.Participant
import pt.isel.domain.Permission
import pt.isel.domain.RegisterInvitation
import pt.isel.domain.User
import pt.isel.domain.Visibility
import java.time.LocalDateTime
import java.util.UUID


class FakeApiAccess : ChIMPServices {

    private val channel =
        Channel(
            1u,
            "Channel 1",
            "Description of channel 1",
            1u,
            Visibility.PRIVATE
        )


    private val participants = MutableList(5){ it: Int ->
        Participant(
            it.toUInt(),
            User(it.toUInt(),"User $it", Email("user${it}@email.com")),
            channel,
            Permission.READ_WRITE
        )
    }

    private val messages = MutableList(40){ it: Int ->
        Message(
            it.toUInt(),
            "Message $it",
            LocalDateTime.now(),
            participants.map { it.id }.random(),
        )
    }


    override suspend fun register(invitation: UUID, name: String, email: String, password: String) : User {
        TODO("Not yet implemented")
    }

    override suspend fun login(name: String, password: String): String {
        TODO("Not yet implemented")
    }

    override suspend fun fetchMyInfo(token: String): User {
        delay(50000)
        return User(1u, "Name", Email("email@email.com"))
    }

    override suspend fun fetchChannel(channelId: UInt): Channel = channel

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
        return messages.drop(skip ?: 0).take(limit ?: 20)
    }

    override suspend fun fetchParticipants(channelId: UInt): List<Participant> {
        return participants
    }


    override suspend fun fetchAuthors():List<Author>{
        return listOf(
            Author("Tiago Adriano",20,"adriano9358"),
            Author("Tomás Silva", 20,"tomas-ns"),
            Author("Gabriel Demos",20,"lazzXl")
        )
    }

    override suspend fun createChannel(
        name: String,
        description: String,
        isPublic: Boolean
    ): Channel {
        val visibility = if (isPublic) Visibility.PUBLIC else Visibility.PRIVATE
        return Channel(1u, name, description, 1u, visibility)
    }

    override suspend fun createMessage(content: String, channelId: UInt): Message {
        val message = Message(messages.last().id + 1u, content, LocalDateTime.now(),1u)
        messages.add(message)
        return message
    }

    override suspend fun createRegisterInvitation(): RegisterInvitation {
        delay(3000)
        throw IllegalArgumentException()
        //return RegisterInvitation(1u, UUID.randomUUID())
    }

    override suspend fun createChannelInvitation(
        channelId: UInt,
        permission: Permission
    ): ChannelInvitation {
        return ChannelInvitation(
            1u,
            UUID.randomUUID(),
            Channel(1u, "Channel", "Channel description", 1u, Visibility.PRIVATE),
            permission
        )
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