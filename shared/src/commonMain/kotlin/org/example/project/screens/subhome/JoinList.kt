package org.example.project.screens.subhome

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mmn.shared.generated.resources.Montserrat_Bold
import mmn.shared.generated.resources.Montserrat_Light
import mmn.shared.generated.resources.Res
import mmn.shared.generated.resources.lounge_policy
import mmn.shared.generated.resources.vip_liv
import org.example.project.theme.black
import org.example.project.theme.gray
import org.example.project.theme.white
import org.example.project.theme.yellow
import org.jetbrains.compose.resources.Font
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun JoinList(
    onBack: () -> Unit
) {
    val title = "LIV - PLAY NAS FERIAS"
    val image = painterResource(Res.drawable.vip_liv)
    val dayOfWeek = "QUA"
    val day = "09"
    val month = "DEZ"

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(black)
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
        LazyColumn(
            modifier = Modifier
                .padding(top=290.dp)
                .navigationBarsPadding()
                .fillMaxSize()
                .clip(RoundedCornerShape(topStart = 15.dp, topEnd = 15.dp))
                .background(black)
                .padding(start = 15.dp, end=15.dp, top = 10.dp, bottom = 60.dp)
        ) {
            item {
                Text(
                    text = title,
                    color = white,
                    modifier = Modifier,
                    fontSize = 20.sp,
                    fontFamily = FontFamily(Font(Res.font.Montserrat_Bold))
                )
                Text(
                    text = "•FEMININO - GRÁTIS ATE 00:00 APÓS 20,00 R$",
                    color = white,
                    fontFamily = FontFamily(Font(Res.font.Montserrat_Light)),
                    modifier = Modifier.padding(top = 10.dp)
                )
                Text(
                    text = "•MACULINO - 20,00 R$ ATE 00:00 APÓS 40,00 R$",
                    color = white,
                    fontFamily = FontFamily(Font(Res.font.Montserrat_Light)),
                    modifier = Modifier.padding(top = 10.dp)
                )
                Text(
                    text = "Política de Lounge Benefício exclusivo para clientes UNI PASS:",
                    color = gray,
                    fontFamily = FontFamily(Font(Res.font.Montserrat_Light)),
                    modifier = Modifier.padding(top = 20.dp)
                )
                Text(
                    text = stringResource(Res.string.lounge_policy),
                    color = gray,
                    fontFamily = FontFamily(Font(Res.font.Montserrat_Light)),
                    modifier = Modifier.padding(top = 10.dp),
                    fontSize = 12.sp
                )

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Bottom,
                    modifier = Modifier
                        //.weight(1f)
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(top=120.dp)
                ) {
                    JoinListButton(text = "Entrar na Lista")
                    Spacer(modifier = Modifier.height(10.dp))
                    JoinListButton(true, "Obter Lounge")
                }
            }

        }
    }
}

@Composable
fun JoinListButton(
    lounge: Boolean = false,
    text: String
) {
    val containerColor = if(lounge) black else white
    val textColor = if(lounge) yellow else black
    Button(
        onClick = {},
        shape = CircleShape,
        colors = ButtonColors(
            containerColor = containerColor,
            contentColor = Color.Transparent,
            disabledContainerColor = Color.Transparent,
            disabledContentColor = Color.Transparent
        ),
        border = BorderStroke(
            width = 2.dp,
            color= white
        ),
        modifier = Modifier
            .size(width = 190.dp, height = 45.dp)
    ) {
        Text(
            text = text,
            fontSize = 20.sp,
            color = textColor
        )
    }
}