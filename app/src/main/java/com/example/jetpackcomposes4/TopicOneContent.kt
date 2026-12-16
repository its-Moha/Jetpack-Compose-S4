package com.example.jetpackcomposes4

import android.Manifest
import android.annotation.SuppressLint
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresPermission
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority


@SuppressLint("SuspiciousIndentation")
@RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
fun createNotificationChannel(context: Context){

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O){

        val channel = NotificationChannel(
            "myChannel",
            "my_Notification",
            NotificationManager.IMPORTANCE_DEFAULT
        ).apply {
            description = "This is my notification Channel"
        }

        val notificationManager = context.getSystemService(
            Context.NOTIFICATION_SERVICE
        ) as NotificationManager

        notificationManager.createNotificationChannel(channel)
    }




    val intent = Intent(context, MainActivity::class.java).apply {
        flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
    }

    val pendingIntent  = PendingIntent.getActivity(context,0,intent, PendingIntent.FLAG_IMMUTABLE)

    val notification = NotificationCompat.Builder(
            context, "myChannel"
        )

            .setSmallIcon(R.drawable.notification)
            .setContentTitle("Hello")
            .setContentText("This is my Notification")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)
            .build()


        NotificationManagerCompat.from(context)
            .notify(1,notification)
    }

@Composable
fun ShowNotification() {
    val context = LocalContext.current



    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->

        if (isGranted){
            createNotificationChannel(context)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight(0.2f)
            .padding(10.dp)
            .border(1.dp, Color.Black),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Button(
            onClick = @androidx.annotation.RequiresPermission(android.Manifest.permission.POST_NOTIFICATIONS) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    permissionLauncher.launch(
                        Manifest.permission.POST_NOTIFICATIONS
                    )
                } else {
                    if (ActivityCompat.checkSelfPermission(
                            context,
                            Manifest.permission.POST_NOTIFICATIONS
                        ) != PackageManager.PERMISSION_GRANTED
                    ) {
                        // TODO: Consider calling
                        //    ActivityCompat#requestPermissions
                        // here to request the missing permissions, and then overriding
                        //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
                        //                                          int[] grantResults)
                        // to handle the case where the user grants the permission. See the documentation
                        // for ActivityCompat#requestPermissions for more details.

                    }
                    createNotificationChannel(context)
                }
            }
        ) {
            Text("Show Notification")
        }
    }
}





// Android Location


@Composable
fun ShowLocation() {

    val context = LocalContext.current

    val fusedLocation  = remember { LocationServices.getFusedLocationProviderClient(context) }

    var locationText by remember { mutableStateOf("Location Will Appear here... ") }


    @SuppressLint("MissingPermission")
    fun fetchLocation(){

        locationText = "Getting Location"

        fusedLocation.getCurrentLocation(
            Priority.PRIORITY_HIGH_ACCURACY,null
        ).addOnSuccessListener { location ->

           locationText = if (location != null){

               "long: ${location.longitude}\n lat: ${location.latitude}"
           }
            else{
                "Could not get location my be turn on the GPS"
           }
        }.addOnFailureListener {
            locationText = "Error: ${it.message}"
        }

    }



    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) {isGranted ->
        if (isGranted){
            fetchLocation()
        }else{
            locationText = "Location Permission Denied"
        }
    }


    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp)
            .border(1.dp, Color.Black),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

       Button(
           onClick = {
               permissionLauncher.launch(
                   Manifest.permission.ACCESS_FINE_LOCATION
               )
           }
       ){
           Text("Show My Location")
       }

        Spacer(modifier = Modifier.padding(10.dp))

        Text(locationText)
    }

}