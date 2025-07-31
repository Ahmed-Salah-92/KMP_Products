package com.ragdoll.kmp_products

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.plugins.logging.SIMPLE
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.serialization.json.Json
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    MaterialTheme {
        val viewModel = viewModel(
            initializer = {
                ProductsViewModel(
                    api = ProductApi(
                        httpClient = HttpClient(
                            engine = HttpClientEngineFactory().create()
                        ) {
                            install(Logging) {
                                logger = Logger.SIMPLE
                                level = LogLevel.ALL
                            }
                            install(ContentNegotiation) {
                                json(
                                    json = Json { ignoreUnknownKeys = true }
                                )
                            }
                        }
                    )
                )
            }
        )
        val state by viewModel.state.collectAsStateWithLifecycle()

        Scaffold(
            modifier = Modifier.fillMaxSize()
        ) { contentPadding ->
            val lazyListState = rememberLazyListState()

            LaunchedEffect(state.products) {
                snapshotFlow {
                    lazyListState.layoutInfo.visibleItemsInfo.lastOrNull()?.index
                }.distinctUntilChanged()
                    .collect { lastVisibleIndex ->
                        if (lastVisibleIndex == state.products.lastIndex) viewModel.loadNextItems()
                    }
            }

            if (state.products.isEmpty()) {
                LoadingProgressIndicator(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(contentPadding)
                )
            } else
                LazyColumn(
                    state = lazyListState,
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = contentPadding,
                ) {
                    items(state.products) { productItem ->
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                        ) {
                            ProductsListItem(productDto = productItem)
                        }

                    }
                    if (state.isLoadingMore)
                        item {
                            LoadingProgressIndicator(modifier = Modifier.fillMaxWidth())
                        }
                }
        }
    }
}

@Composable
fun ProductsListItem(productDto: ProductDto) {
    TextProductItem(text = productDto.title)
    Spacer(modifier = Modifier.height(8.dp))
    TextProductItem(text = "$ ${productDto.price}")
}

@Composable
fun TextProductItem(text: String) =
    Text(text = text, fontSize = 18.sp, modifier = Modifier.fillMaxWidth().padding(16.dp))

@Composable
fun LoadingProgressIndicator(
    modifier: Modifier,
    contentAlignment: Alignment = Alignment.Center,
    propagateMinConstraints: Boolean = false
) =
    Box(
        modifier = modifier,
        contentAlignment = contentAlignment,
        propagateMinConstraints = propagateMinConstraints
    ) {
        CircularProgressIndicator()
    }