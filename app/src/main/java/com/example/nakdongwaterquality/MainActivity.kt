`package com.example.nakdongwaterquality

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                WaterQualityApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WaterQualityApp(viewModel: WaterQualityViewModel = hiltViewModel()) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("\uB099\uB3D9\uAC15 \uC815\uC218\uC7A5 \uC218\uC9C8\uC815\uBCF4") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { innerPadding ->
        when (val state = uiState) {
            WaterQualityUiState.Loading -> LoadingScreen(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            )

            is WaterQualityUiState.Error -> ErrorScreen(
                message = state.message,
                onRetry = viewModel::fetchWaterQuality,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            )

            is WaterQualityUiState.Success -> SuccessScreen(
                items = state.items,
                totalCount = state.totalCount,
                onRefresh = viewModel::fetchWaterQuality,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            )
        }
    }
}

@Composable
fun LoadingScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        CircularProgressIndicator()
        Spacer(modifier = Modifier.height(16.dp))
        Text("\uB370\uC774\uD130\uB97C \uBD88\uB7EC\uC624\uB294 \uC911\uC785\uB2C8\uB2E4.")
    }
}

@Composable
fun ErrorScreen(
    message: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "\uB370\uC774\uD130 \uC870\uD68C \uC2E4\uD328",
            style = MaterialTheme.typography.titleMedium
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onRetry) {
            Text("\uB2E4\uC2DC \uC2DC\uB3C4")
        }
    }
}

@Composable
fun SuccessScreen(
    items: List<JsonObject>,
    totalCount: Int,
    onRefresh: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, top = 16.dp, end = 16.dp, bottom = 8.dp)
        ) {
            Column {
                Text(
                    text = "\uC804\uCCB4 \uB370\uC774\uD130 \uC218: $totalCount",
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "\uD604\uC7AC \uD45C\uC2DC \uB370\uC774\uD130 \uC218: ${items.size}",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            Button(
                onClick = onRefresh,
                modifier = Modifier.padding(start = 12.dp)
            ) {
                Text("\uC0C8\uB85C\uACE0\uCE68")
            }
        }

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(items) { item ->
                WaterQualityCard(item)
            }
        }
    }
}

@Composable
fun WaterQualityCard(item: JsonObject) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = getMainTitle(item),
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(12.dp))
            item.forEach { (key, value) ->
                Text(
                    text = "$key: ${value.asText()}",
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.height(4.dp))
            }
        }
    }
}

fun JsonElement.asText(): String {
    return when (this) {
        is JsonPrimitive -> this.content
        else -> this.toString()
    }
}

fun getMainTitle(item: JsonObject): String {
    val possibleKeys = listOf(
        "\uC815\uC218\uC7A5\uBA85",
        "\uCDE8\uC218\uC7A5\uBA85",
        "\uCE21\uC815\uC18C\uBA85",
        "\uC9C0\uC810\uBA85",
        "\uC2DC\uC124\uBA85",
        "\uAD6C\uBD84"
    )

    for (key in possibleKeys) {
        val value = item[key]?.asText()
        if (!value.isNullOrBlank()) {
            return value
        }
    }

    return "\uC218\uC9C8 \uB370\uC774\uD130"
}
