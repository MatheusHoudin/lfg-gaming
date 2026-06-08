package com.houdin.genres.ui.page

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.unit.dp

import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.houdin.common.components.FullScreenLoader
import com.houdin.common.state.UiState
import com.houdin.domain.model.Genre
import com.houdin.genres.ui.components.GenreCard
import com.houdin.genres.viewmodel.GenresViewModel

@Composable
fun GenresPage() {
    val viewModel: GenresViewModel = viewModel<GenresViewModel>()
    val state by viewModel.genres.collectAsStateWithLifecycle()

    when (val currentState = state) {
        is UiState.Loading -> {
            FullScreenLoader()
        }
        is UiState.Success -> {
            Content(currentState.data)
        }
        is UiState.Error -> {
            println("Error")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun Content(genres: List<Genre>) {
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()

    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            MediumTopAppBar(
                title = {
                    PageTitle()
                },
                modifier = Modifier,
                expandedHeight = 70.dp,
                collapsedHeight = 40.dp,
                scrollBehavior = scrollBehavior,
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White,
                    scrolledContainerColor = Color.Blue,
                )
            )
        }
    ) { padding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxWidth().padding(start = 15.dp, end = 15.dp).padding(padding),
            horizontalArrangement = Arrangement.Center,
            verticalArrangement = Arrangement.Center
        ) {
            items(count = genres.size, key = { genres[it].id }) { index ->
                Column() {
                    Spacer(Modifier.height(10.dp))
                    GenreCard(genres[index])
                }
            }
        }
    }

}

@Composable
private fun PageTitle() {
    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            "All Genres",
            color = Color.Black,
        )
    }
}
