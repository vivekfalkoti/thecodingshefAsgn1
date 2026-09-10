package com.example.thecodingshefasgn1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HomeScreen()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen() {
//Scafold update
    Scaffold(
        containerColor = Color(0xFF303030), topBar = {
            CenterAlignedTopAppBar(

                navigationIcon = {
                    IconButton(
                        onClick = {}) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },

                title = {
                    Text("Courses")
                }, colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF181818),
                    navigationIconContentColor = Color.White,
                    titleContentColor = Color.White
                )
            )
        }) { innerPadding ->
        LazyColumn(modifier = Modifier.padding(innerPadding)) {
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp)
                        .padding(20.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF494949)
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        //Image
                        Box(
                            modifier = Modifier.size(90.dp), contentAlignment = Alignment.Center
                        ) {
                            Image(
                                painter = painterResource(R.drawable.jetpack_compose_logo),
                                contentDescription = null,
                                modifier = Modifier.size(90.dp),
                                contentScale = ContentScale.Fit
                            )
                        }

                        Spacer(modifier = Modifier.width(20.dp))

                        //Column
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                "Master Jetpack Compose Bootcamp",
                                fontSize = 20.sp,
                                color = Color.White
                            )
                            Text(
                                "Master Android's Modern UI Toolkit in 10 Days. Go from beginner to building real-world apps.",
                                color = Color(0xFF919191)
                            )
                            Text(
                                "10 Days", fontSize = 15.sp, color = Color(0xFFFDCD5D)
                            )
                            Text(
                                "₹ 1499", fontSize = 20.sp, color = Color(0xFFA862F9)
                            )
                        }
                    }
                }
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp)
                        .padding(20.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF494949)
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        //Image
                        Box(
                            modifier = Modifier.size(90.dp), contentAlignment = Alignment.Center
                        ) {
                            Image(
                                painter = painterResource(R.drawable.android_logo_2019),
                                contentDescription = null,
                                modifier = Modifier.size(90.dp),
                                contentScale = ContentScale.Fit
                            )
                        }

                        Spacer(modifier = Modifier.width(20.dp))

                        //Column
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                "Android Dev : Job Ready Bootcamp (2026)",
                                fontSize = 20.sp,
                                color = Color.White
                            )
                            Text(
                                "Master Android development with Kotlin & Jetpack Compose. Learn MVVM, Hilt, Clean Architecture.",
                                color = Color(0xFF919191)
                            )
                            Text(
                                "14 Weeks", fontSize = 15.sp, color = Color(0xFFFDCD5D)
                            )
                            Text(
                                "₹ 9999", fontSize = 20.sp, color = Color(0xFFA862F9)
                            )
                        }
                    }
                }
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp)
                        .padding(20.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF494949)
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        //Image
                        Box(
                            modifier = Modifier.size(90.dp), contentAlignment = Alignment.Center
                        ) {
                            Image(
                                painter = painterResource(R.drawable.kotlin_icon),
                                contentDescription = null,
                                modifier = Modifier.size(65.dp),
                                contentScale = ContentScale.Fit
                            )
                        }

                        Spacer(modifier = Modifier.width(20.dp))

                        //Column
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                "Master KMP & CMP Bootcamp", fontSize = 20.sp, color = Color.White
                            )
                            Text(
                                "You’ll learn how real teams design, share, and scale code across platforms.",
                                color = Color(0xFF919191)
                            )
                            Text(
                                "6Weeks", fontSize = 15.sp, color = Color(0xFFFDCD5D)
                            )
                            Text(
                                "₹ 6499", fontSize = 20.sp, color = Color(0xFFA862F9)
                            )
                        }
                    }
                }
            }
        }
    }
}