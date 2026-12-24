package org.example.project.navigation

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import androidx.savedstate.serialization.SavedStateConfiguration
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic
import org.example.project.dependencies.AuthViewModel
import org.example.project.screens.authentication.SignInScreen
import org.example.project.screens.authentication.SignUpScreen
import org.example.project.screens.authentication.StartAuthScreen
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun AuthNav(
    onAuthenticated: () -> Unit
) {
    val authBackStack = rememberNavBackStack(
        configuration = SavedStateConfiguration{
            serializersModule = SerializersModule {
                polymorphic(NavKey::class) {
                    subclass(Routes.Auth.StartAuth::class, Routes.Auth.StartAuth.serializer())
                    subclass(Routes.Auth.SignIn::class, Routes.Auth.SignIn.serializer())
                    subclass(Routes.Auth.SignUp::class, Routes.Auth.SignUp.serializer())
                }
            }
        },
        Routes.Auth.StartAuth
    )
    val authViewModel = koinViewModel<AuthViewModel>()
    NavDisplay(
        backStack = authBackStack,
        entryDecorators = listOf(
            rememberViewModelStoreNavEntryDecorator(),
            rememberSaveableStateHolderNavEntryDecorator(),
        ),
        transitionSpec = {
            slideInHorizontally { it } + fadeIn() togetherWith
                    slideOutHorizontally { -it } + fadeOut()
        },
        popTransitionSpec = {
            slideInHorizontally { -it } + fadeIn() togetherWith
                    slideOutHorizontally { it } + fadeOut()
        },
        entryProvider = entryProvider {
            entry<Routes.Auth.StartAuth> {
                StartAuthScreen(
                    onSignIn = {authBackStack.add(Routes.Auth.SignIn)},
                    onSignUp = {authBackStack.add(Routes.Auth.SignUp)}
                )
            }
            entry<Routes.Auth.SignIn> {
                SignInScreen(
                    onAuthenticated = {onAuthenticated()},
                    onSignUp = {authBackStack.add(Routes.Auth.SignUp)}
                )
            }
            entry<Routes.Auth.SignUp> {
                SignUpScreen(
                    onAuthenticated = {onAuthenticated()},
                    onSignIn = {authBackStack.add(Routes.Auth.SignIn)},
                )
            }
        }
    )
}