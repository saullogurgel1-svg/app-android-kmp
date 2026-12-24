package org.example.project.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable

@Serializable
sealed interface Routes: NavKey {

    @Serializable
    data object Intro: Routes, NavKey {
        @Serializable
        data object Explain: Routes, NavKey
        @Serializable
        data object TellHistory: Routes, NavKey
    }
    @Serializable
    data object Auth: Routes, NavKey {
        @Serializable
        data object StartAuth: Routes, NavKey
        @Serializable
        data object SignIn: Routes, NavKey
        @Serializable
        data object SignUp: Routes, NavKey
    }

    @Serializable
    data object Home: Routes, NavKey {
        @Serializable
        data object Main: Routes, NavKey
        @Serializable
        data object Experiences: Routes, NavKey

        @Serializable
        data object PlacePage: Routes, NavKey


        @Serializable
        data object Offers: Routes, NavKey


        @Serializable
        data object Vips: Routes, NavKey
        @Serializable
        data object VipList: Routes, NavKey
    }
}