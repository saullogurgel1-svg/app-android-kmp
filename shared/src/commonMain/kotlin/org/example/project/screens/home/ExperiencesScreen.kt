package org.example.project.screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mmn.shared.generated.resources.Montserrat_Bold
import mmn.shared.generated.resources.Montserrat_Light
import mmn.shared.generated.resources.Res
import mmn.shared.generated.resources.logo_austin_pub
import mmn.shared.generated.resources.logo_diretoria
import mmn.shared.generated.resources.logo_esttaleiro
import mmn.shared.generated.resources.logo_liv
import mmn.shared.generated.resources.logo_vistta
import mmn.shared.generated.resources.start_background
import org.example.project.theme.white
import org.example.project.theme.black
import org.example.project.theme.gray
import org.jetbrains.compose.resources.Font
import org.jetbrains.compose.resources.painterResource

@Composable
fun ExperiencesScreen(
    onClick: () -> Unit
) {
    val density = LocalDensity.current
    val usualHeight = remember { mutableStateOf(0.dp) }
    Column(
        horizontalAlignment = Alignment.Start,
        modifier = Modifier
            .fillMaxSize()
            .background(black)
            .clip(RoundedCornerShape(12.dp))
    ) {
        MainHomeTopBar()
        Spacer(modifier = Modifier.height(10.dp))
        PageTitle("TENHA EXPERIENCIAS INESQUECIVEIS")
        Spacer(modifier = Modifier.height(10.dp))
        HorizontalDivider(
            thickness = 1.dp,
            color = gray,
            modifier = Modifier.padding(horizontal=15.dp)
        )
        Spacer(modifier = Modifier.height(25.dp))
        Column(
            horizontalAlignment = Alignment.Start,
            modifier = Modifier
                .weight(1f)
                .navigationBarsPadding()
                .padding(bottom=50.dp)
                .onSizeChanged({
                    with(density) {
                        usualHeight.value = it.height.toDp()
                    }
                })
        ) {
            ExperienceCard(
                painterResource(Res.drawable.logo_vistta),
                "Vistta Rooftop",
                "Gastronomia contemporânea • Música ao vivo • Skyline",
                usualHeight.value/5
            )
            ExperienceCard(
                painterResource(Res.drawable.logo_esttaleiro),
                "Esttaleiro",
                "A vista mais bonita de Fortaleza de frente para o mar!",
                usualHeight.value/5,
                {onClick()}
            )
            ExperienceCard(
                painterResource(Res.drawable.logo_diretoria),
                "Diretoria",
                "O pagode mais charmoso da cidade!",
                usualHeight.value/5
            )
            ExperienceCard(
                painterResource(Res.drawable.logo_liv),
                "Liv",
                "Livre e intensamente viva.",
                usualHeight.value/5
            )
            ExperienceCard(
                painterResource(Res.drawable.logo_austin_pub),
                "Austin Pub",
                "Austin Bar + Austin Pub\uD83E\uDD20\uD83E\uDEF6",
                usualHeight.value/5
            )
        }
    }
}

@Composable
fun ExperienceCard(
    image: Painter,
    title: String,
    description: String,
    usualHeight: Dp = 0.dp,
    onClick: () -> Unit = {}
) {
    val cardHeight = (usualHeight/10)*9
    val spaceBetween = usualHeight/10
    Box(
        modifier = Modifier
            .padding(start=10.dp)
            .size(width=300.dp, height = cardHeight)
            .clip(RoundedCornerShape(12.dp))
            .background(white.copy(0.2f))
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
                .fillMaxHeight()
                .width(100.dp)
                .align(Alignment.CenterStart)
        )
        Text(
            text = title,
            fontSize = 20.sp,
            fontFamily = FontFamily(Font(Res.font.Montserrat_Bold)),
            color = white,
            modifier = Modifier
                .padding(start=100.dp, top=15.dp)
                .align(Alignment.TopCenter)
        )
        Text(
            text = description,
            fontSize = 12.sp,
            fontFamily = FontFamily(Font(Res.font.Montserrat_Light)),
            color = white,
            lineHeight = 12.sp,
            modifier = Modifier
                .padding(start=120.dp, top=45.dp)
                .align(Alignment.TopCenter)
        )
    }
    Spacer(modifier = Modifier.height(spaceBetween))
}