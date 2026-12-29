package com.kotlinfoundation.koko.wear

import android.app.Application
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.Chip
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.material.Scaffold
import androidx.wear.compose.material.Text
import androidx.wear.compose.material.TimeText
import com.kotlinfoundation.koko.root.AppInitializer
import org.koin.android.ext.koin.androidContext

class WearApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        AppInitializer.initialize {
            androidContext(this@WearApplication)
        }
    }
}

class WearMainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WearApp()
        }
    }
}

@Composable
fun WearApp() {
    MaterialTheme {
        var tapCount by remember { mutableIntStateOf(0) }
        Scaffold(
            timeText = { TimeText() },
        ) {
            Column(
                modifier =
                Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = "Koko Wear",
                    style = MaterialTheme.typography.title3,
                    textAlign = TextAlign.Center,
                )
                Chip(
                    modifier =
                    Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp),
                    onClick = { tapCount++ },
                    label = {
                        Text(
                            text = if (tapCount == 0) "Tap to test" else "Tapped $tapCount",
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth(),
                        )
                    },
                )
            }
        }
    }
}

@Preview(device = "id:wearos_small_round", showSystemUi = true)
@Composable
fun WearAppPreview() {
    WearApp()
}
