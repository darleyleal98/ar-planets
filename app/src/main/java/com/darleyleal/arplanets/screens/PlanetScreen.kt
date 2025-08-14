package com.darleyleal.arplanets.screens

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.darleyleal.arplanets.R

@RequiresApi(Build.VERSION_CODES.VANILLA_ICE_CREAM)
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PlanetScreen(modifier: Modifier = Modifier, onNavigateToARScreen: (String) -> Unit) {
    Column(
        modifier = modifier
            .fillMaxSize()
    ) {
        val listOfPlanets = listOf(
            "Mercury", "Venus", "Earth", "Mars", "Jupiter", "Saturn", "Uranus", "Neptune"
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
        ) {
            Image(
                modifier = Modifier.fillMaxSize(),
                painter = painterResource(R.drawable.realidade_virtual),
                contentDescription = null,
                contentScale = ContentScale.FillBounds
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = 22.dp),
                verticalArrangement = Arrangement.Bottom
            ) {
                Text(
                    modifier = Modifier
                        .padding(start = 16.dp, top = 22.dp, bottom = 22.dp)
                        .fillMaxWidth(),
                    text = "SOLAR SYSTEM PLANETS",
                    fontSize = 42.sp, textAlign = TextAlign.Center,
                    fontWeight = FontWeight(700)
                )
                FlowRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(state = rememberScrollState()),
                    verticalArrangement = Arrangement.Center,
                    horizontalArrangement = Arrangement.Center
                ) {
                    listOfPlanets.forEach { planet ->
                        Box(
                            contentAlignment = Alignment.BottomEnd,
                        ) {
                            PlanetItem(planet = planet) {
                               onNavigateToARScreen(planet)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PlanetItem(planet: String, onClick: () -> Unit) {
    Button(
        modifier = Modifier
            .padding(start = 8.dp, bottom = 8.dp)
            .size(width = 122.dp, height = 52.dp),
        onClick = {
            onClick()
        }
    ) {
        Text(text = planet, fontSize = 24.sp, textAlign = TextAlign.Center)
    }
}