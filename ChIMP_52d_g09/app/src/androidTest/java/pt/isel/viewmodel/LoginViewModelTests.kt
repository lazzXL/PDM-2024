package pt.isel.viewmodel

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Test
import pt.isel.authentication.LoginScreenState
import pt.isel.authentication.LoginViewModel
import pt.isel.http.FakeApiAccess
import pt.isel.utils.MockUserInfoRepo
import pt.isel.utils.mockUserInfo
import java.util.UUID

@OptIn(ExperimentalCoroutinesApi::class)
class LoginViewModelTests {

    private val testUserInfoRepo = MockUserInfoRepo(mockUserInfo())
    private val testService = FakeApiAccess()

    @Test
    fun initialState_isLogin() {
        val viewModel = LoginViewModel(userRepo = testUserInfoRepo, service = testService)
        val state = viewModel.screenState.value
        assert(state is LoginScreenState.Login) {
            "Expected state to be Login, but was $state"
        }
    }

    @Test
    fun getRegisterState_updatesStateToRegister() {
        val viewModel = LoginViewModel(userRepo = testUserInfoRepo, service = testService)
        viewModel.getRegisterState()
        val state = viewModel.screenState.value
        assert(state is LoginScreenState.Register) {
            "Expected state to be Register, but was $state"
        }
    }


    @Test
    fun resetLoginErrorState_updatesStateToLogin() {
        val viewModel = LoginViewModel(userRepo = testUserInfoRepo, service = testService)
        viewModel.getLogin("testUser", "testPassword")
        viewModel.resetLoginErrorState()
        val state = viewModel.screenState.value
        assert(state is LoginScreenState.Login) {
            "Expected state to be Login, but was $state"
        }
    }




    @Test
    fun resetRegisterErrorState_updatesStateToRegister() {
        val viewModel = LoginViewModel(userRepo = testUserInfoRepo, service = testService)
        viewModel.getRegisterState()
        viewModel.getRegistered(UUID.randomUUID(), "testUser", "testEmail", "testPassword")
        viewModel.resetRegisterErrorState()
        val state = viewModel.screenState.value
        assert(state is LoginScreenState.Register) {
            "Expected state to be Register, but was $state"
        }
    }

    @Test
    fun returnToLoginFromRegister_updatesStateToLogin() {
        val viewModel = LoginViewModel(userRepo = testUserInfoRepo, service = testService)
        viewModel.getRegisterState()
        viewModel.returnToLoginFromRegister()
        val state = viewModel.screenState.value
        assert(state is LoginScreenState.Login) {
            "Expected state to be Login, but was $state"
        }
    }

    @Test
    fun getLogin_updatesStateToLoading() = runTest {
        val viewModel = LoginViewModel(userRepo = testUserInfoRepo, service = testService)
        viewModel.getLogin("testUser", "testPassword")
        val state = viewModel.screenState.value
        assert(state is LoginScreenState.Loading) {
            "Expected state to be Loading, but was $state"
        }
    }
}