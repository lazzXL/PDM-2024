package pt.isel.utils

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import pt.isel.domain.UserInfo
import pt.isel.domain.UserInfoRepository

fun mockUserInfo() : Flow<UserInfo?> = flow{}

private val workingToken = "o_5yzKHqrPK8hdXKLJT7LVSXEtLQzifP1VyaXGATtho="

class MockUserInfoRepo(override val userInfo: Flow<UserInfo?>) : UserInfoRepository {
    override suspend fun getUserInfo(): UserInfo? {
        return UserInfo(1u, "test", "")
    }

    override suspend fun updateUserInfo(userInfo: UserInfo) {
        TODO("Not yet implemented")
    }

    override suspend fun clearUserInfo() {
        TODO("Not yet implemented")
    }
}