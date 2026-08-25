package com.ostomy.inventory

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import com.ostomy.inventory.ui.theme.OstomyInventoryTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            OstomyInventoryTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    Scaffold(
        topBar = {
            SmallTopAppBar(title = { androidx.compose.material3.Text("造口袋库存") })
        }
    ) { padding ->
        androidx.compose.material3.Surface(modifier = androidx.compose.ui.Modifier.padding(padding)) {
            androidx.compose.material3.Text("库存列表（占位，正在开发中…）", modifier = androidx.compose.ui.Modifier.padding(16.dp))
        }
    }
}
