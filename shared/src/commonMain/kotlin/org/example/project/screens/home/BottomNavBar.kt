package org.example.project.screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemColors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavKey
import org.example.project.theme.white
import org.example.project.theme.gray
import org.example.project.theme.black
import org.jetbrains.compose.resources.painterResource

@Composable
fun BottomNavBar(
    selectedKey: NavKey,
    onSelectKey: (NavKey) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal=15.dp)
            .navigationBarsPadding()
            .height(50.dp)
            .clip(CircleShape)
            .background(black)
            .border(1.dp, gray, CircleShape)
    ) {
        Home_Top_Level_Destinations.forEach { (destiny, data)->
            val selected = selectedKey == destiny
            val icon = painterResource(data.icon)
            val uicon = painterResource(data.uicon)
            NavigationBarItem(
                selected = selected,
                onClick = {onSelectKey(destiny)},
                icon = {
                    Image(
                        painter = if(selected)icon
                        else uicon,
                        contentDescription = null,
                    )
                },
                colors = NavigationBarItemColors(
                    selectedIconColor = white,
                    selectedTextColor = white,
                    selectedIndicatorColor = white.copy(0.4f),
                    unselectedIconColor = gray,
                    unselectedTextColor = gray,
                    disabledIconColor = black,
                    disabledTextColor = black
                )
            )
        }
    }
}