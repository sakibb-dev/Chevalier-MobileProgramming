package com.example.cheva_2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cheva_2.ui.theme.Cheva_2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Cheva_2Theme {
                IdentityPage()
            }
        }
    }
}

@Composable
fun IdentityPage() {
    val uriHandler = LocalUriHandler.current
    Column(
        modifier = Modifier
            .fillMaxSize().background(Color.Black)
            .padding(start = 20.dp, end = 20.dp, top = 48.dp, bottom = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(
                id = R.drawable.foto_profil),
            contentDescription = "Foto Profile",
            contentScale = ContentScale.Crop,
            alignment = Alignment.TopCenter,
            modifier = Modifier
                .size(180.dp)
                .clip(CircleShape)


        )
        Text(
            "Muhammad Tsaqib Hidayat",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        Text(
            "Mobile Programming",
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(24.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(Color(0xFF1C1C1E))
                .padding(16.dp)
        ) {
            Text(
                "NIM",
                fontSize = 13.sp,
                color = Color.Gray)
            Text(
                "607062630018",
                fontSize = 17.sp,
                color = Color.White
            )

            HorizontalDivider(
                modifier = Modifier
                    .padding(vertical = 10.dp),
                color = Color(0xFF38383A)
            )

            Text(
                "Jurusan",
                fontSize = 13.sp,
                color = Color.Gray
            )
            Text(
                "D3 Rekayasa Perangkat Lunak Aplikasi",
                fontSize = 17.sp,
                color = Color.White
            )

            HorizontalDivider(
                modifier = Modifier
                    .padding(vertical = 10.dp),
                color = Color(0xFF38383A)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(Color(0xFF1C1C1E))
                .padding(16.dp)
        ) {
            Text(
                "Bio",
                fontSize = 13.sp,
                color = Color.Gray)
            Text(
                "Mahasiswa RPLA yang lagi belajar Kotlin dan Jetpack Compose.",
                fontSize = 15.sp,
                color = Color.White
            )
        }
        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {uriHandler.openUri("https://youtu.be/dQw4w9WgXcQ?si=G37fc4dIvetPLLvp")},
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5E5CE6))
        ) {
            Icon(Icons.Default.Favorite, contentDescription = null, tint = Color.White)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Click me!", fontSize = 20.sp, color = Color.White)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun IndentityPreview() {
    IdentityPage()
}