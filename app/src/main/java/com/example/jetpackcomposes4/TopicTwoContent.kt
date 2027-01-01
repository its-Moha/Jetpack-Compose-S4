package com.example.jetpackcomposes4

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import androidx.activity.ComponentActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage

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

@Composable
fun Intents() {

    val context = LocalContext.current


    Column(
        modifier = Modifier
        .fillMaxWidth()
        .padding(12.dp)
        .background(Color.Gray)
        .border(1.dp, Color.Black),
    ){

        Text(
            "Intents In Android",
            fontSize = 20.sp,
            fontStyle = FontStyle.Normal,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth().padding(5.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Button(onClick = {
                Intent(context, MainActivity::class.java).also {
                    context.startActivity(it)
                }
            }) {
                Text("Explicit Intent")
            }

            Button(onClick = {
//                Intent(
//                    Intent.ACTION_MAIN,
//
//                    //"https://www.youtube.com".toUri()
//                ).also {
//                    it.`package` = "com.google.android.youtube"
//                    try {
//                        context.startActivity(it)
//                    }catch (e: ActivityNotFoundException){
//                        e.printStackTrace()
//                    }
//                }


                val intent = Intent(Intent.ACTION_DIAL)
                //data= sets the phone number.
                // tel:	Tells Android this is a telephone number
                //toUri() = converts the text into a Uri object.
                    intent.data = "tel:0633535138".toUri()
                    context.startActivity(intent)

            }) {
                Text("Implicit Intent")
            }
        }
    }
}


class ImageViewModel : ViewModel(){

    var myUri:Uri? by mutableStateOf(null)
        private set

    fun updateUri(uri: Uri?){
        this.myUri = uri
    }

}

@Composable
fun ImageFromChrome(
    @SuppressLint("ContextCastToActivity")
    myViewModel: ImageViewModel = viewModel(LocalContext.current as ComponentActivity)
) {


    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)
            .background(Color.Gray)
            .border(1.dp, Color.Black),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.padding(10.dp))

        if (myViewModel.myUri != null ) {

            AsyncImage(
                model = myViewModel.myUri,
                contentDescription = null,
                modifier = Modifier
                    .padding(5.dp)
                    .fillMaxWidth()
                    .size(200.dp)
                    .clip(CircleShape)
            )
        }else{
            Text("No Image Sent Yet")

        }
    }


}