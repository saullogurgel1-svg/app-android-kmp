package org.example.project.screens.authentication

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import mmn.shared.generated.resources.Montserrat_Bold
import mmn.shared.generated.resources.Montserrat_Light
import mmn.shared.generated.resources.Res
import mmn.shared.generated.resources.austin
import mmn.shared.generated.resources.group
import mmn.shared.generated.resources.signin
import mmn.shared.generated.resources.signup
import mmn.shared.generated.resources.start_background
import org.example.project.theme.white
import org.example.project.theme.black
import org.jetbrains.compose.resources.Font
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Preview
@Composable
fun getPrev() {
    StartAuthScreen({}, {})
}
@Composable
fun StartAuthScreen(
    onSignIn: () -> Unit,
    onSignUp: () -> Unit
) {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Image(
            painter = painterResource(Res.drawable.start_background),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Transparent)
                .zIndex(1f)
                .systemBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 7.dp, vertical = 5.dp)
        ) {
            Text(
                text = stringResource(Res.string.group),
                fontSize = 30.sp,
                fontFamily = FontFamily(Font(Res.font.Montserrat_Light)),
                color = white,
                modifier = Modifier.padding(top=20.dp)
            )
            Text(
                text = stringResource(Res.string.austin),
                fontSize = 30.sp,
                fontFamily = FontFamily(Font(Res.font.Montserrat_Bold)),
                color = white,
            )
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Bottom,
                modifier = Modifier
                    .weight(1f)
                    .padding(bottom = 10.dp)
            ) {
                Button(
                    onClick = {onSignIn()},
                    shape = RoundedCornerShape(30.dp),
                    colors = ButtonColors(
                        containerColor = white.copy(0.2f),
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
                        text = stringResource(Res.string.signin),
                        fontSize = 20.sp,
                        color = white,
                    )
                }

                Spacer(modifier = Modifier.height(15.dp))

                Button(
                    onClick = {onSignUp()},
                    shape = RoundedCornerShape(30.dp),
                    colors = ButtonColors(
                        containerColor = white,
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
                        text = stringResource(Res.string.signup),
                        fontSize = 20.sp,
                        color = black
                    )
                }
            }
        }
    }
}