package org.example.project.screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mmn.shared.generated.resources.Montserrat_Bold
import mmn.shared.generated.resources.Montserrat_Light
import mmn.shared.generated.resources.Res
import mmn.shared.generated.resources.offer_steak
import mmn.shared.generated.resources.start_background
import org.example.project.theme.white
import org.example.project.theme.gray
import org.example.project.theme.black
import org.jetbrains.compose.resources.Font
import org.jetbrains.compose.resources.painterResource
import kotlin.math.round

@Preview
@Composable
fun OffersScreen() {
    //TEST
    val OFFERS_EXAMPLE = List(12) {
        OfferData(
            painterResource(Res.drawable.offer_steak),
            "STEAK COM KIMCHEE FRIED RICE",
            "Baby Beef grelhado (200gr), servido com arroz de kimchee, bacon e legumes na panelinha de ferro (pegado e crocante), mayo da casa e cebolinhas tostadas",
            98.41,
            20
        )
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
        PageTitle("OFERTAS")
        Spacer(modifier = Modifier.height(15.dp))
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .navigationBarsPadding()
                .padding(bottom=60.dp)
        ) {
            items(OFFERS_EXAMPLE.size) {
                MenuItemCard(
                    painterResource(Res.drawable.offer_steak),
                    "STEAK COM KIMCHEE FRIED RICE",
                    "Baby Beef grelhado (200gr), servido com arroz de kimchee, bacon e legumes na panelinha de ferro (pegado e crocante), mayo da casa e cebolinhas tostadas",
                    98.41,
                    20
                )
            }
        }
    }
}

@Composable
fun PageTitle (
    title: String
) {
    Text(
        text = title,
        fontSize = 20.sp,
        fontFamily = FontFamily(Font(Res.font.Montserrat_Bold)),
        color = white,
        modifier = Modifier
            .fillMaxWidth()
            .padding(start=7.dp)
    )
}

@Composable
fun MenuItemCard(
    image: Painter,
    title: String,
    description: String,
    value: Double,
    discount: Int = 0
) {
    val newValue = round((value*(100-discount))/100)
    Box(
        modifier = Modifier
            .size(width=330.dp, height = 150.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(white.copy(0.2f))
    ) {
        Image(
            painter = image,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end=15.dp)
                .size(width=120.dp, height = 120.dp)
                .clip(RoundedCornerShape(15.dp))
        )
        Text(
            text = title,
            fontSize = 15.sp,
            color = white,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier
                .padding(end=160.dp, top=15.dp, start=7.dp)
                .align(Alignment.TopStart)
        )
        Text(
            text = description,
            fontSize = 12.sp,
            color = gray,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier
                .padding(end=140.dp, top=60.dp, start=7.dp)
                .align(Alignment.TopStart)
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .padding(end=135.dp, top=110.dp, start=7.dp)
                .align(Alignment.TopStart)
                .wrapContentSize()
        ) {
            Text(
                text = "R$ 78,72",
                fontSize = 15.sp,
                color = white,
                lineHeight = 15.sp,
                modifier = Modifier
            )
            Spacer(modifier = Modifier.width(5.dp))
            if(discount>0) {
                Text(
                    text = "R$ $value",
                    fontSize = 12.sp,
                    fontFamily = FontFamily(Font(Res.font.Montserrat_Light)),
                    color = gray,
                    lineHeight = 12.sp,
                    modifier = Modifier,
                    textDecoration = TextDecoration.LineThrough
                )
                Spacer(modifier = Modifier.width(5.dp))
                Box(
                    modifier = Modifier
                        .wrapContentSize()
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color.Green.copy(0.7f))
                        .padding(horizontal=5.dp, vertical = 1.dp)
                ) {
                    Text(
                        text = "-${discount}%",
                        fontSize = 10.sp,
                        color = white,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier,
                        lineHeight = 10.sp
                    )
                }
            }
        }
    }
    Spacer(modifier=Modifier.height(15.dp))
}