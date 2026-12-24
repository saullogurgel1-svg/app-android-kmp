package org.example.project.screens.subhome

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material3.Icon
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import mmn.shared.generated.resources.Res
import mmn.shared.generated.resources.esttaleiro_background
import mmn.shared.generated.resources.event_esttaleiro_lagos
import mmn.shared.generated.resources.event_esttaleiro_rev
import mmn.shared.generated.resources.logo_esttaleiro
import org.example.project.screens.home.EventItemCard
import org.example.project.screens.home.PageTitle
import org.example.project.theme.black
import org.example.project.theme.white
import org.jetbrains.compose.resources.painterResource

@Composable
fun PlacePage(
    onBack: () -> Unit
) {
    val image = painterResource(Res.drawable.logo_esttaleiro)
    val scrollState = rememberScrollState()
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(white)
    ) {
        Image(
            painter = image,
            contentDescription = null,
            contentScale = ContentScale.FillBounds,
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
        )
        Icon(
            imageVector = Icons.Default.ArrowBackIosNew,
            contentDescription = null,
            tint = white,
            modifier = Modifier
                .align(Alignment.TopStart)
                .statusBarsPadding()
                .padding(10.dp)
                .size(26.dp)
                .clickable(
                    onClick = { onBack() },
                    indication = ripple(),
                    interactionSource = null,
                    enabled = true,
                    onClickLabel = null,
                    role = null
                )
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top=290.dp)
                .clip(RoundedCornerShape(topStart = 15.dp, topEnd = 15.dp))
                .background(black)
                .padding(horizontal = 15.dp)
                .scrollable(scrollState, Orientation.Vertical)
        ) {
            LazyColumn(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(bottom=60.dp, top = 20.dp)
            ) {
                item {
                    PageTitle("Eventos Esttaleiro")
                    Spacer(modifier=Modifier.height(20.dp))
                    EventItemCard(
                        painterResource(Res.drawable.esttaleiro_background),
                        "ANY",
                        "-",
                        "DEZ",
                        "Reserve sua mesa"
                    )
                    Spacer(modifier=Modifier.height(15.dp))
                    EventItemCard(
                        painterResource(Res.drawable.event_esttaleiro_lagos),
                        "QUA",
                        "30",
                        "DEZ",
                        "Lagostada do Esttaleiro"
                    )
                    Spacer(modifier=Modifier.height(15.dp))
                    EventItemCard(
                        painterResource(Res.drawable.event_esttaleiro_rev),
                        "QUI",
                        "31",
                        "DEZ",
                        "Revellion Esttaleiro 2027"
                    )
                }
            }
        }
    }
}