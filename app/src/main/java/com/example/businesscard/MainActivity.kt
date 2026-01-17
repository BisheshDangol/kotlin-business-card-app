package com.example.businesscard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.businesscard.ui.theme.BusinessCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BusinessCardTheme {
                Scaffold(modifier = Modifier.fillMaxSize(), containerColor = Color(0XFFCCE7C9)) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)

                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Column(modifier = Modifier
        .padding(vertical = 16.dp)
        .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        val image = painterResource(R.drawable.android_logo)

        Column (
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .background(Color(0xFF043927)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = image,
                    contentDescription = null
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                stringResource(R.string.card_owner),
                fontSize = 50.sp,
            )
            Text(
                stringResource(R.string.card_title),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0XFF0B8826)
            )
        }

        Column(modifier = Modifier.padding(bottom = 16.dp)) {
            Row {
                Icon(
                    imageVector = Icons.Default.Phone,
                    contentDescription = stringResource(R.string.mail),
                    tint = Color(0XFF0B8826)
                    )
                Spacer(
                    Modifier.width(16.dp)
                )
                Text("+977 9818800535")
            }
            Spacer(
                Modifier.height(10.dp)
            )
            Row {
                Icon(
                    imageVector = Icons.Default.Share,
                    contentDescription = stringResource(R.string.mail),
                    tint = Color(0XFF0B8826)
                )
                Spacer(
                    Modifier.width(16.dp)
                )
                Text(stringResource(R.string.emailAddress))
            }
            Spacer(
                Modifier.height(10.dp)
            )
            Row {
                Icon(
                    imageVector = Icons.Default.Email,
                    contentDescription = stringResource(R.string.mail),
                    tint = Color(0XFF0B8826)
                )
                Spacer(
                    Modifier.width(16.dp)
                )
                Text(stringResource(R.string.email))
            }
        }

    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BusinessCardTheme {
        Greeting("Android")
    }
}