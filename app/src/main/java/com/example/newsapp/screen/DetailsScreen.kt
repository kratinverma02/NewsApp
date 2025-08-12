package com.example.newsapp.screen

import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import coil3.compose.SubcomposeAsyncImage
import com.example.newsapp.network.Source
import java.nio.file.WatchEvent

@Composable
fun DetailsScreen(
    title: String,
    desc: String,
    content: String,
    imageUrl: String,
    url: String,
    author: String
) {
    val verticalScrollState = rememberScrollState()

    Column(modifier = Modifier.fillMaxSize().background(color = Color.LightGray).verticalScroll(
        state = verticalScrollState,enabled = true
    )) {
        Text(text = title, fontWeight = FontWeight.Bold, fontSize = 30.sp, lineHeight = 35.sp,
            modifier = Modifier.padding(start = 10.dp,end=10.dp, top = 40.dp))

        Spacer(modifier = Modifier.height(10.dp))

        SubcomposeAsyncImage(
            model = imageUrl,
            loading = { CircularProgressIndicator() },
            error = {Text(text = "error")},
            contentDescription = null,
            modifier = Modifier.fillMaxWidth()
        )
        Text(text = "Author-> $author", fontSize = 15.sp, fontFamily = FontFamily.SansSerif,
            fontStyle = FontStyle.Italic,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(10.dp))

        Text(text = "Description :-$desc", fontSize = 20.sp, fontFamily = FontFamily.SansSerif,
            fontStyle = FontStyle.Italic,
            modifier = Modifier.padding(10.dp))

        Text(text = "Content :- $content", fontSize = 20.sp, fontFamily = FontFamily.SansSerif,
            fontStyle = FontStyle.Italic,
            modifier = Modifier.padding(10.dp))

        val context= LocalContext.current

        Spacer(modifier = Modifier.height(8.dp))

        ElevatedButton(onClick = {
            val urlIntent= Intent(Intent.ACTION_VIEW).apply { data= url.toUri() }
            context.startActivity(urlIntent)
        }, modifier = Modifier.align(Alignment.CenterHorizontally)) {
            Text(text = "Read More")
        }
    }
}