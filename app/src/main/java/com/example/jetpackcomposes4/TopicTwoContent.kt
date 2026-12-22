package com.example.jetpackcomposes4

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

class BackgroundViewModel: ViewModel(){

    var changeColor by mutableStateOf(Color.Blue)
        private set

    fun changeBackgroundColor(){
        changeColor = Color.Cyan
    }
}

@Composable
fun ChangeBackgroundColor(
   viewModel: BackgroundViewModel = viewModel()
 ) {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight(0.29f)
            .padding(10.dp)
            .background(viewModel.changeColor)
            .border(1.dp, Color.Black),

        contentAlignment = Alignment.Center) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("ViewModel And Configuration Changes")
            Spacer(modifier = Modifier.padding(10.dp))
            Button(
                onClick = {
                    viewModel.changeBackgroundColor()
                }
            ) {
                Text("Change Color")
            }
        }

    }
}