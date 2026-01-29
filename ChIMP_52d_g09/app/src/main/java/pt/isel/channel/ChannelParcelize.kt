package pt.isel.channel

import android.os.Parcel
import android.os.Parcelable
import pt.isel.domain.Channel
import pt.isel.domain.Visibility

data class ChannelParcelize(
    val id:Int,
    val name: String,
    val description: String,
    val adminId: Int,
    val visibility: Boolean
): Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readInt(),
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.readInt(),
        parcel.readByte() != 0.toByte()
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeInt(id)
        parcel.writeString(name)
        parcel.writeString(description)
        parcel.writeInt(adminId)
        parcel.writeByte(if (visibility) 1 else 0)
    }

    override fun describeContents(): Int {
        return 0
    }

    fun toChannel(): Channel {
        return Channel(id.toUInt(),name,description, adminId.toUInt(), if(visibility)Visibility.PRIVATE else Visibility.PUBLIC)
    }

    companion object CREATOR : Parcelable.Creator<ChannelParcelize> {
        override fun createFromParcel(parcel: Parcel): ChannelParcelize {
            return ChannelParcelize(parcel)
        }

        override fun newArray(size: Int): Array<ChannelParcelize?> {
            return arrayOfNulls(size)
        }

        fun fromChannel(ch: Channel): ChannelParcelize {
            return ChannelParcelize(ch.id.toInt(),ch.name,ch.description,ch.adminId.toInt(),
                ch.visibility == Visibility.PRIVATE
            )
        }
    }
}