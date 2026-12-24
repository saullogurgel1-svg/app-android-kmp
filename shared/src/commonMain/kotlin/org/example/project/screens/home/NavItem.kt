package org.example.project.screens.home

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.VapeFree
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import io.ktor.util.debug.useContextElementInDebugMode
import mmn.shared.generated.resources.Res
import mmn.shared.generated.resources.icon_gem
import mmn.shared.generated.resources.icon_house
import mmn.shared.generated.resources.icon_martini
import mmn.shared.generated.resources.icon_percent
import mmn.shared.generated.resources.uicon_gem
import mmn.shared.generated.resources.uicon_house
import mmn.shared.generated.resources.uicon_martini
import mmn.shared.generated.resources.uicon_percent
import org.example.project.navigation.Routes
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

data class NavItem(
    val icon: DrawableResource,
    val uicon: DrawableResource,
    val title: String
)

val Home_Top_Level_Destinations = mapOf(
    Routes.Home.Main to NavItem(
        icon = Res.drawable.icon_house,
        uicon = Res.drawable.uicon_house,
        title = "Home"
    ),
    Routes.Home.Experiences to NavItem(
        icon = Res.drawable.icon_martini,
        uicon = Res.drawable.uicon_martini,
        title = "Experiences"
    ),
    Routes.Home.Offers to NavItem(
        icon = Res.drawable.icon_percent,
        uicon = Res.drawable.uicon_percent,
        title = "Offers"
    ),
    Routes.Home.Vips to NavItem(
        icon = Res.drawable.icon_gem,
        uicon = Res.drawable.uicon_gem,
        title = "Vip"
    )
)
