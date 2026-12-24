package org.example.project.screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import mmn.shared.generated.resources.Montserrat_Bold
import mmn.shared.generated.resources.Montserrat_Light
import mmn.shared.generated.resources.Res
import mmn.shared.generated.resources.austin
import mmn.shared.generated.resources.event_esttaleiro_lagos
import mmn.shared.generated.resources.event_esttaleiro_rev
import mmn.shared.generated.resources.event_vistta
import mmn.shared.generated.resources.event_vistta_rev
import mmn.shared.generated.resources.icon_camera
import mmn.shared.generated.resources.icon_list
import mmn.shared.generated.resources.icon_settings
import mmn.shared.generated.resources.icon_user
import mmn.shared.generated.resources.icon_utensils
import mmn.shared.generated.resources.logo_gp_ast
import org.example.project.screens.authentication.SignUpScreen
import org.example.project.theme.white
import org.example.project.theme.black
import org.jetbrains.compose.resources.Font
import org.jetbrains.compose.resources.painterResource
import kotlin.time.Duration.Companion.milliseconds


@Preview
@Composable
fun MainHomeScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(black)
    ) {
        MainHomeTopBar()
        Spacer(modifier = Modifier.height(10.dp))
        MainHomeOutdoor()
        Spacer(modifier = Modifier.height(25.dp))
        MainHomeButtons(modifier = Modifier.navigationBarsPadding().weight(1f))
    }
}

@Composable
fun MainHomeTopBar() {
    Row(
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .windowInsetsPadding(WindowInsets.statusBars)
            .height(36.dp)
            .padding(horizontal = 7.dp, vertical = 4.dp)
            .fillMaxWidth()
    ) {
        Image(
            painter = painterResource(Res.drawable.icon_user),
            contentDescription = null,
            modifier = Modifier.size(16.dp)
        )
        Text(
            text = "Saullo",
            fontSize = 17.sp,
            color = white,
            fontStyle = FontStyle.Italic,
            fontWeight = FontWeight.Medium
        )
        Spacer(modifier = Modifier.width(4.dp))
        Box(
            modifier = Modifier
                .wrapContentHeight()
                .background(Color.Blue, RoundedCornerShape(5.dp))
                .padding(horizontal = 2.dp)
        ) {
            Text(
                text = "UNIPASS",
                fontSize = 10.sp,
                color = white,
                lineHeight = 10.sp,
                fontStyle = FontStyle.Italic,
                fontWeight = FontWeight.Bold,
            )
        }
        //Spacer(modifier = Modifier.width(190.dp))
        Box(
            modifier =Modifier.weight(1f)
        ) {
            Image(
                painter = painterResource(Res.drawable.logo_gp_ast),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .size(height = 24.dp, width=55.dp)
            )
        }
    }
}

@Composable
fun MainHomeOutdoor() {
    val pagerState = rememberPagerState(initialPage = 0, pageCount = {4})
    LaunchedEffect(pagerState) {
        while(true) {
            delay(4000.milliseconds)
            val nxt = (pagerState.currentPage+1)%4
            pagerState.animateScrollToPage(nxt)
        }
    }
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal=10.dp)
    ) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .align(Alignment.Center)
                .height(180.dp)
                .fillMaxWidth()
                //.size(width=340.dp, height = 180.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(white)
        ) { page->
            if(page==0) {
                Image(
                    painter = painterResource(Res.drawable.event_vistta_rev),
                    contentDescription = null,
                    contentScale = ContentScale.FillBounds,
                    modifier = Modifier.fillMaxSize()
                )
            }
            else if(page==1) {
                Image(
                    painter = painterResource(Res.drawable.event_esttaleiro_rev),
                    contentDescription = null,
                    contentScale = ContentScale.FillBounds,
                    modifier = Modifier.fillMaxSize()
                )
            }
            else if(page==2) {
                Image(
                    painter = painterResource(Res.drawable.event_esttaleiro_lagos),
                    contentDescription = null,
                    contentScale = ContentScale.FillBounds,
                    modifier = Modifier.fillMaxSize()
                )
            }
            else {
                Image(
                    painter = painterResource(Res.drawable.event_vistta),
                    contentDescription = null,
                    contentScale = ContentScale.FillBounds,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
        Row(
            Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .padding(bottom = 8.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            repeat(pagerState.pageCount) { iteration ->
                val color = if (pagerState.currentPage == iteration) white else white.copy(0.5f)
                Box(
                    modifier = Modifier
                        .padding(2.dp)
                        .clip(CircleShape)
                        .background(color)
                        .size(10.dp)
                )
            }
        }
    }
}

@Composable
fun MainHomeButtons(
    modifier: Modifier = Modifier,
) {
    val totalHeight = remember { mutableStateOf(0.dp) }
    val density = LocalDensity.current
    val buttonHeight = totalHeight.value*6
    val spaceBetween = totalHeight.value
    Column(
        modifier = modifier
            .padding(start=10.dp, end=10.dp, bottom = 60.dp)
            .onSizeChanged({
                with(density) {
                    val total = it.height.toDp()
                    totalHeight.value = total/20
                } }
            )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            //RESERVAS
            Button(
                onClick = {},
                shape = RoundedCornerShape(12.dp),
                colors = ButtonColors(
                    containerColor = white.copy(0.2f),
                    contentColor = Color.Transparent,
                    disabledContainerColor = Color.Transparent,
                    disabledContentColor = Color.Transparent
                ),
                modifier = Modifier
                    .height(buttonHeight)
                    .weight(1f)
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.wrapContentSize()
                ) {
                    Image(
                        painter = painterResource(Res.drawable.icon_utensils),
                        contentDescription = null,
                        modifier = Modifier.size(buttonHeight/2)
                    )
                    Text("RESERVAS", color = white,
                        fontFamily = FontFamily(Font(Res.font.Montserrat_Light))
                    )
                }
            }
            Spacer(modifier = Modifier.width(10.dp))
            //LISTAS VIP
            Button(
                onClick = {},
                shape = RoundedCornerShape(12.dp),
                colors = ButtonColors(
                    containerColor = white.copy(0.2f),
                    contentColor = Color.Transparent,
                    disabledContainerColor = Color.Transparent,
                    disabledContentColor = Color.Transparent
                ),
                modifier = Modifier
                    .height(buttonHeight)
                    .weight(1f)
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.wrapContentSize()
                ) {
                    Image(
                        painter = painterResource(Res.drawable.icon_list),
                        contentDescription = null,
                        modifier = Modifier.size(buttonHeight/2)
                    )
                    Text("SUAS LISTAS", color = white,
                        fontFamily = FontFamily(Font(Res.font.Montserrat_Light))
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(spaceBetween))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentSize()
        ) {
            //FOTOS
            Button(
                onClick = {},
                shape = RoundedCornerShape(12.dp),
                colors = ButtonColors(
                    containerColor = white.copy(0.2f),
                    contentColor = Color.Transparent,
                    disabledContainerColor = Color.Transparent,
                    disabledContentColor = Color.Transparent
                ),
                modifier = Modifier
                    .height(buttonHeight)
                    .weight(1f)
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.wrapContentSize()
                ) {
                    Image(
                        painter = painterResource(Res.drawable.icon_camera),
                        contentDescription = null,
                        modifier = Modifier.size(buttonHeight/2)
                    )
                    Text("FOTOS", color = white,
                        fontFamily = FontFamily(Font(Res.font.Montserrat_Light))
                    )
                }
            }
            Spacer(modifier = Modifier.width(10.dp))
            //CONFIGS
            Button(
                onClick = {},
                shape = RoundedCornerShape(12.dp),
                colors = ButtonColors(
                    containerColor = white.copy(0.2f),
                    contentColor = Color.Transparent,
                    disabledContainerColor = Color.Transparent,
                    disabledContentColor = Color.Transparent
                ),
                modifier = Modifier
                    .height(buttonHeight)
                    .weight(1f)
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.wrapContentSize()
                ) {
                    Image(
                        painter = painterResource(Res.drawable.icon_settings),
                        contentDescription = null,
                        modifier = Modifier.size(buttonHeight/2)
                    )
                    Text("CONFIG", color = white,
                        fontFamily = FontFamily(Font(Res.font.Montserrat_Light))
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(spaceBetween))
        Button(
            onClick = {},
            shape = RoundedCornerShape(12.dp),
            colors = ButtonColors(
                containerColor = white.copy(0.2f),
                contentColor = Color.Transparent,
                disabledContainerColor = Color.Transparent,
                disabledContentColor = Color.Transparent
            ),
            modifier = Modifier
                .height(buttonHeight)
                .fillMaxWidth()
        ) {Text("Assinaturas", color = white)}
    }
}