package pt.isel.domain

import kotlinx.coroutines.flow.Flow

interface UserInfoRepository {
    val userInfo: Flow<UserInfo?>
    suspend fun getUserInfo(): UserInfo?
    suspend fun updateUserInfo(userInfo: UserInfo)
    suspend fun clearUserInfo()
}