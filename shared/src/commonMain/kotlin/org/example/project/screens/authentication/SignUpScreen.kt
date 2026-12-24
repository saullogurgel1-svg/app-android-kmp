package org.example.project.screens.authentication

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mmn.shared.generated.resources.Montserrat_Bold
import mmn.shared.generated.resources.Montserrat_Light
import mmn.shared.generated.resources.Res
import mmn.shared.generated.resources.discover
import mmn.shared.generated.resources.google_logo
import mmn.shared.generated.resources.liv
import mmn.shared.generated.resources.sign_with_google
import mmn.shared.generated.resources.unique_experiences
import mmn.shared.generated.resources.username_placeholder
import org.example.project.theme.white
import org.example.project.theme.cleanWhite
import org.example.project.theme.gray
import org.example.project.theme.black
import org.jetbrains.compose.resources.Font
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun SignUpScreen(
    onAuthenticated: () -> Unit,
    onSignIn: () -> Unit
) {
    val focus = LocalFocusManager.current
    val isLoaded = remember{mutableStateOf(false)}
    val position = animateFloatAsState(
        targetValue = if(isLoaded.value) 0f
        else 400f,
        animationSpec = tween(
            durationMillis = 500,
            easing = FastOutSlowInEasing
        )
    )
    val email = remember {mutableStateOf("")}
    val password = remember {mutableStateOf("")}
    val username = remember { mutableStateOf("") }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(black)
            .clickable(
                onClick = { focus.clearFocus() },
                indication = null,
                interactionSource = null,
                enabled = true,
                onClickLabel = null,
                role = null,
            )
    ) {
        Box(
            modifier = Modifier
                .wrapContentSize()
        ) {
            Image(
                painter = painterResource(Res.drawable.liv),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(320.dp)
            )
            Text(
                text = stringResource(Res.string.discover),
                fontSize = 27.sp,
                fontFamily = FontFamily(Font(Res.font.Montserrat_Light)),
                color = white,
                modifier = Modifier
                    .systemBarsPadding()
                    .padding(top=20.dp, start=10.dp)
                    .align(Alignment.TopStart)
            )
            Text(
                text = stringResource(Res.string.unique_experiences),
                fontSize = 27.sp,
                fontFamily = FontFamily(Font(Res.font.Montserrat_Bold)),
                color = white,
                modifier = Modifier
                    .systemBarsPadding()
                    .padding(top=50.dp, start=10.dp)
                    .align(Alignment.TopStart)
            )
        }

        Column(
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 270.dp)
                .background(
                    black,
                    RoundedCornerShape(topStart = 25.dp, topEnd = 25.dp)
                )
        ) {
            Spacer(modifier = Modifier.height(50.dp))
            UsernameField({username.value=it})
            Spacer(modifier = Modifier.height(25.dp))
            EmailField({email.value=it})
            Spacer(modifier = Modifier.height(25.dp))
            PasswordField({password.value=it})
            Spacer(modifier = Modifier.height(40.dp))
            MakeSignButton(true, {onAuthenticated()})
            Spacer(modifier = Modifier.height(35.dp))
            OrDivider()
            Spacer(modifier = Modifier.height(25.dp))
            MadeGoogleButton()
            Spacer(modifier = Modifier.height(40.dp))
            MakeSignButton(false, {onSignIn()})
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun UsernameField(
    onFieldChange: (String) -> Unit,
) {
    val usernameField = remember { mutableStateOf("") }
    val isFocus = remember {mutableStateOf(false)}
    Column(
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .padding(horizontal = 45.dp)
            .wrapContentSize()
            .fillMaxWidth()
    ) {
        BasicTextField(
            value = usernameField.value,
            onValueChange = {usernameField.value = it
                onFieldChange(it)},
            singleLine = true,
            textStyle = TextStyle(
                fontSize = 15.sp,
                color = white,
            ),
            cursorBrush = SolidColor(gray),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
            keyboardActions = KeyboardActions(),
            decorationBox = { innerTextField->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                ) {
                    if(usernameField.value.isBlank()) {
                        Text(
                            text = stringResource(Res.string.username_placeholder),
                            fontSize = 15.sp,
                            color = gray,
                            modifier = Modifier.align(Alignment.BottomStart)
                        )
                    }
                    innerTextField()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 2.dp)
                .onFocusChanged(onFocusChanged = { isFocus.value = it.isFocused })
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(
                    white,
                    shape = RoundedCornerShape(15.dp)
                )
        )
    }
}
@Composable
fun MadeGoogleButton() {
    Button(
        onClick = {
        },
        colors = ButtonColors(
            containerColor = Color.Transparent,
            contentColor = Color.Transparent,
            disabledContainerColor = Color.Transparent,
            disabledContentColor = Color.Transparent
        ),
        contentPadding = PaddingValues(0.dp),
        shape = CircleShape,
        modifier = Modifier
            .padding(horizontal = 65.dp)
            .fillMaxWidth()
            .clip(CircleShape)
            .background(
                color = cleanWhite
            )
            .height(45.dp)
    ) {
        Image(
            painter = painterResource(Res.drawable.google_logo),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .height(40.dp)
        )
        Text(
            text = stringResource(Res.string.sign_with_google),
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold,
            color = black,
        )
    }
}