package com.example.composeandfirebase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.tooling.preview.Preview
import com.example.composeandfirebase.navigation.Nav
import com.example.composeandfirebase.ui.theme.Black
import com.example.composeandfirebase.ui.theme.ComposeAndFirebaseTheme
import com.google.accompanist.systemuicontroller.rememberSystemUiController

class MainActivity : ComponentActivity() {


    companion object{
        val omar = 5
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ComposeAndFirebaseTheme {
                val systemUiController = rememberSystemUiController()
                DisposableEffect(systemUiController, true) {
                    systemUiController.setSystemBarsColor(
                        color = Black,
                        darkIcons = false
                    ) {
                        Black
                    }
                    onDispose {}
                }

//                GoogleSignInScreen()
//                FacebookSignInScreen(onAuthComplete = {}, onAuthError = {})
//                AddFireStoreDataScreen()
                Nav()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    ComposeAndFirebaseTheme {
//        GoogleSignInScreen()
    }
}