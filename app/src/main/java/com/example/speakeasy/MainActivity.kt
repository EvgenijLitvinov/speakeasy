package com.example.speakeasy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.speakeasy.ui.theme.SpeakEasyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SpeakEasyTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        BottomNavigationBar()
                    }
                ) { innerPadding ->

                }
            }
        }
    }

    @Composable
    fun BottomNavigationBar() {
        NavigationBar(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
        ) {
            NavigationBarItem(
                icon = {
                    Icon(
                        ImageVector.vectorResource(id = R.drawable.ic_chat),
                        contentDescription ="Chat"
                    )
                },
                selected = false,
                onClick = {

                }
            )
            NavigationBarItem(
                icon = {
                    Icon(
                        ImageVector.vectorResource(id = R.drawable.ic_camera),
                        contentDescription ="Camera"
                    )
                },
                selected = false,
                onClick = {

                }
            )
            NavigationBarItem(
                icon = {
                    Icon(
                        ImageVector.vectorResource(id = R.drawable.ic_translate),
                        contentDescription ="Translate"
                    )
                },
                selected = false,
                onClick = {

                }
            )
            NavigationBarItem(
                icon = {
                    Icon(
                        ImageVector.vectorResource(id = R.drawable.ic_history),
                        contentDescription ="History"
                    )
                },
                selected = false,
                onClick = {

                }
            )
            NavigationBarItem(
                icon = {
                    Icon(
                        ImageVector.vectorResource(id = R.drawable.ic_fav),
                        contentDescription ="Favorite"
                    )
                },
                selected = false,
                onClick = {

                }
            )
        }
    }
}