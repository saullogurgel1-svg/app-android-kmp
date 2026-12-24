package org.example.project.screens.authentication

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mmn.shared.generated.resources.Montserrat_Bold
import mmn.shared.generated.resources.Montserrat_Light
import mmn.shared.generated.resources.Res
import mmn.shared.generated.resources.back
import mmn.shared.generated.resources.diretoria
import mmn.shared.generated.resources.email_placeholder
import mmn.shared.generated.resources.ou
import mmn.shared.generated.resources.password_placeholder
import mmn.shared.generated.resources.signin
import mmn.shared.generated.resources.signup
import mmn.shared.generated.resources.welcome
import org.example.project.theme.white
import org.example.project.theme.gray
import org.example.project.theme.black
import org.jetbrains.compose.resources.Font
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun SignInScreen(
    onAuthenticated: () -> Unit,
    onSignUp: () -> Unit,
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
                painter = painterResource(Res.drawable.diretoria),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(320.dp)
            )
            Text(
                text = stringResource(Res.string.welcome),
                fontSize = 27.sp,
                fontFamily = FontFamily(Font(Res.font.Montserrat_Light)),
                color = white,
                modifier = Modifier
                    .systemBarsPadding()
                    .navigationBarsPadding()
                    .padding(top=20.dp, start=10.dp)
                    .align(Alignment.TopStart)
            )
            Text(
                text = stringResource(Res.string.back),
                fontSize = 27.sp,
                fontFamily = FontFamily(Font(Res.font.Montserrat_Bold)),
                color = white,
                modifier = Modifier
                    .systemBarsPadding()
                    .navigationBarsPadding()
                    .padding(top=50.dp, start=10.dp)
                    .align(Alignment.TopStart)
            )
        }

        Column(
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding()
                .padding(top = 300.dp)
                .background(
                    black,
                    RoundedCornerShape(topStart = 25.dp, topEnd = 25.dp)
                )
        ) {
            Spacer(modifier = Modifier.height(50.dp))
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
            MakeSignButton(false, {onSignUp()})
        }
    }
}


@OptIn(ExperimentalLayoutApi::class)
@Composable
fun EmailField(
    onFieldChange: (String) -> Unit,
) {
    val emailField = remember { mutableStateOf("") }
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
            value = emailField.value,
            onValueChange = {emailField.value = it
                onFieldChange(it)},
            singleLine = true,
            textStyle = TextStyle(
                fontSize = 15.sp,
                color = white,
            ),
            cursorBrush = SolidColor(gray),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            keyboardActions = KeyboardActions(),
            decorationBox = { innerTextField->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                ) {
                    if(emailField.value.isBlank()) {
                        Text(
                            text = stringResource(Res.string.email_placeholder),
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

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PasswordField(
    onFieldChange: (String) -> Unit,
) {
    val passwordField = remember { mutableStateOf("") }
    val isFocus = remember {mutableStateOf(false)}
    val isVisible = remember{mutableStateOf(false)}
    Column(
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .padding(horizontal = 45.dp)
            .wrapContentSize()
            .fillMaxWidth()
    ) {
        Row(
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = Arrangement.Start,
            modifier = Modifier
                .wrapContentSize()
                .fillMaxWidth()
        ) {
            BasicTextField(
                value = passwordField.value,
                onValueChange = {
                    passwordField.value = it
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
                        if(passwordField.value.isBlank()) {
                            Text(
                                text = stringResource(Res.string.password_placeholder),
                                fontSize = 15.sp,
                                color = gray,
                                modifier = Modifier.align(Alignment.BottomStart)
                            )
                        }
                        innerTextField()
                    }
                },
                visualTransformation = if(isVisible.value) VisualTransformation.None
                else PasswordVisualTransformation(),
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 2.dp)
                    .onFocusChanged(onFocusChanged = { isFocus.value = it.isFocused })
            )
            IconButton(
                onClick = {isVisible.value = !isVisible.value},
                shape = CircleShape,
                modifier = Modifier
                    .wrapContentSize()
                    .size(16.dp)
            ) {
                Icon(
                    imageVector = if(isVisible.value)Icons.Default.Visibility
                    else Icons.Default.VisibilityOff,
                    contentDescription = null,
                    tint = white,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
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
fun MakeSignButton(
    sign_in: Boolean,
    onClick: () -> Unit
) {
    val string = if(sign_in) stringResource(Res.string.signin)
    else stringResource(Res.string.signup)
    Button(
        onClick = {onClick()},
        shape = CircleShape,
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
            text = string,
            fontSize = 20.sp,
            color = black
        )
    }
}

@Composable
fun OrDivider() {
    Row(
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 15.dp)
    ) {
        HorizontalDivider(
            modifier = Modifier.weight(1f),
            thickness = 1.dp,
            color = white
        )
        Text(
            text = stringResource(Res.string.ou),
            fontSize = 12.sp,
            fontWeight = FontWeight.Normal,
            color = white,
            modifier = Modifier
                .padding(horizontal=10.dp)
        )
        HorizontalDivider(
            modifier = Modifier.weight(1f),
            thickness = 1.dp,
            color = white
        )
    }
}