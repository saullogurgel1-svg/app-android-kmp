package org.example.project.navigation

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import org.example.project.screens.home.BottomNavBar
import org.example.project.screens.home.ExperiencesScreen
import org.example.project.screens.home.Home_Top_Level_Destinations
import org.example.project.screens.home.MainHomeScreen
import org.example.project.screens.home.Navigator
import org.example.project.screens.home.OffersScreen
import org.example.project.screens.home.VipListsScreen
import org.example.project.screens.home.rememberNavigationState
import org.example.project.screens.home.toEntries
import org.example.project.screens.subhome.JoinList
import org.example.project.screens.subhome.PlacePage

@Preview
@Composable
fun HomeNav() {
    /**val homeBackStack = rememberNavBackStack(
        configuration = SavedStateConfiguration {
            serializersModule = SerializersModule {
                polymorphic(NavKey::class) {
                    subclass(Routes.Home.Main::class, Routes.Home.Main.serializer())
                    subclass(Routes.Home.Experiences::class, Routes.Home.Experiences.serializer())
                    subclass(Routes.Home.Offers::class, Routes.Home.Offers.serializer())
                    subclass(Routes.Home.Vips::class, Routes.Home.Vips.serializer())
                }
            }
        },
        Routes.Home.Main
    )*/
    val navigationState = rememberNavigationState(
        startRoute = Routes.Home.Main,
        topLevelRoutes = Home_Top_Level_Destinations.keys
    )
    val navigator = remember {
        Navigator(navigationState)
    }
    Box(
        contentAlignment = Alignment.BottomCenter,
        modifier = Modifier.fillMaxSize()
    ) {
        NavDisplay(
            modifier = Modifier
                .fillMaxSize(),
            onBack = navigator::goBack,
            transitionSpec = {
                fadeIn() togetherWith
                        fadeOut()
            },
            popTransitionSpec = {
                fadeIn() togetherWith
                        fadeOut()
            },
            entries = navigationState.toEntries(
                entryProvider {
                    entry<Routes.Home.Main> {
                        MainHomeScreen()
                    }
                    entry<Routes.Home.Experiences> {
                        ExperiencesScreen(
                            onClick = {navigator.navigate(Routes.Home.PlacePage)}
                        )
                    }
                    entry<Routes.Home.PlacePage> {
                        PlacePage(
                            {navigator.goBack()}
                        )
                    }
                    entry<Routes.Home.Offers> {
                        OffersScreen()
                    }
                    entry<Routes.Home.Vips> {
                        VipListsScreen(
                            onClick = {navigator.navigate(Routes.Home.VipList)}
                        )
                    }
                    entry<Routes.Home.VipList> {
                        JoinList(
                            {navigator.goBack()}
                        )
                    }
                }
            )
        )
        BottomNavBar(
            selectedKey = navigationState.topLevelRoute,
            onSelectKey = {navigator.navigate(it)}
        )
    }
}