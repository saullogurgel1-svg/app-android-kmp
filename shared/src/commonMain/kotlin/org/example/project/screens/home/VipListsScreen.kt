package org.example.project.screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mmn.shared.generated.resources.Res
import mmn.shared.generated.resources.start_background
import mmn.shared.generated.resources.vip_liv
import org.example.project.theme.white
import org.example.project.theme.black
import org.jetbrains.compose.resources.painterResource


@Composable
fun VipListsScreen(
    onClick: () -> Unit
) {
    //TEST
    val testList = List(12) {
        1
    }
    //END
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .background(black)
            .clip(RoundedCornerShape(12.dp))
    ) {
        MainHomeTopBar()
        Spacer(modifier = Modifier.height(10.dp))
        PageTitle("LISTAS VIP")
        Spacer(modifier = Modifier.height(10.dp))
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .navigationBarsPadding()
                .padding(bottom=60.dp)
        ) {
            items(testList.size) {
                EventItemCard(
                    painterResource(Res.drawable.vip_liv),
                    "QUA",
                    "09",
                    "DEZ",
                    "LIV - PLAY NAS FERIAS",
                    {onClick()}
                )
                Spacer(modifier = Modifier.height(15.dp))
            }
        }
    }
}

@Composable
fun EventItemCard(
    image: Painter,
    dayOfWeek: String,
    day: String,
    month: String,
    title: String,
    onClick: () -> Unit = {}
) {
    Box(
        modifier = Modifier
            .size(width=340.dp, height = 200.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(white.copy(0.4f))
            .clickable(
                onClick = { onClick() },
                indication = ripple(),
                interactionSource = null,
                enabled = true,
                onClickLabel = null,
                role = null
            )
    ) {
        Image(
            painter = image,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .clip(RoundedCornerShape(topStart=12.dp))
                .size(260.dp, 160.dp)
                .align(Alignment.TopStart)
        )
        Box(
            modifier = Modifier
                .padding(start=260.dp)
                .size(80.dp, 160.dp)
                .clip(RoundedCornerShape(topEnd=12.dp))
                .border(1.dp, white, RoundedCornerShape(topEnd = 12.dp))
                .background(black)
        ) {
            Text(
                text = dayOfWeek,
                fontSize = 17.sp,
                fontWeight = FontWeight.Medium,
                color = white,
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top=5.dp)
            )
            Text(
                text = day,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = white,
                modifier = Modifier
                    .align(Alignment.Center)
            )
            Text(
                text = month,
                fontSize = 17.sp,
                fontWeight = FontWeight.Medium,
                color = white,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom=5.dp)
            )
        }

        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .size(340.dp, 40.dp)
                .clip(RoundedCornerShape(bottomEnd=12.dp, bottomStart = 12.dp))
                .border(1.dp, white, RoundedCornerShape(bottomEnd=12.dp, bottomStart = 12.dp))
                .background(black)
        ) {
            Text(
                text = title,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = white,
                modifier = Modifier
                    .align(Alignment.Center)
            )
        }
    }
}
