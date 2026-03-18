package com.arturojas32.repaso2.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import kotlin.random.Random


@Composable
fun MyLazyColumn(modifier: Modifier, onItemClick: () -> Unit) {

    val nombres = listOf(
        "Juan",
        "Pedro",
        "Mario"

    )

    Column(modifier = modifier) {
        LazyColumn(modifier = modifier.fillMaxWidth()) {

            items(items = nombres) { position ->

                Text(text = position, modifier = Modifier.clickable { onItemClick() })
                Spacer(modifier = Modifier.height(5.dp))


            }
        }
        LazyRow(modifier = modifier.fillMaxWidth()) {

            items(items = nombres) { position ->

                Text(text = position)
                Spacer(modifier = Modifier.width(5.dp))

            }
        }
    }
}

@Composable
fun MyAdvancedList(modifier: Modifier) {

    var myList by remember {
        mutableStateOf(
            List(40) { "Dia numero $it" }
        )
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        itemsIndexed(items = myList, key = { _, item -> item }) { index, item ->

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = item)
                Spacer(modifier = Modifier.weight(1f))

                Button(onClick = {
                    myList = myList.toMutableList().apply {
                        remove(item)
//                        removeAt(index)
                    }
                }) { Text(text = "Borrar $index") }
            }
            HorizontalDivider(modifier = Modifier.height(8.dp))
        }
    }


}

@Composable
fun ScrollList(modifier: Modifier) {
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()

    val showButton by remember {
        derivedStateOf { listState.firstVisibleItemIndex > 5 }
    }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.BottomEnd) {
        LazyColumn(state = listState) {
            items(
                100,
                itemContent = {
                    Text(
                        text = "Item nro: $it",
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth()
                    )
                },
            )
        }

        if (showButton) {
            FloatingActionButton(
                modifier = Modifier.padding(16.dp),
                onClick = {
                    scope.launch {
//                        listState.animateScrollToItem(0)
                        listState.scrollToItem(0)
                    }
                }
            ) {
                Icon(Icons.Default.Add, contentDescription = "add Button/icon")
            }
        }
    }
}

@Composable
fun MyGridList(modifier: Modifier) {

    val numbers by remember {
        mutableStateOf(
            List(size = 50) {
                Random.nextInt(from = 0, until = 6)
            }
        )
    }
    val scope = rememberCoroutineScope()
    val colors = listOf(
        Color(0xFF7DB7B7),
        Color(0xFF5E9292),
        Color(0xFFE5718E),
        Color(0xFFB54C65),
        Color(0xFF916243),
        Color(0xFF3C7C40),
    )
    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = modifier
            .fillMaxSize()
            ,
        contentPadding = PaddingValues(8.dp)
    ) {

        items(numbers) { randomNumberItem ->
            Box(modifier = Modifier.background(color = colors[randomNumberItem]), contentAlignment = Alignment.Center) {
                Text(
                    text = randomNumberItem.toString(),
                    color = Color.White,
                    modifier = Modifier.size(30.dp)
                )
            }

        }
    }


}