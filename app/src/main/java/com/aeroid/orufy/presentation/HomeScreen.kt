package com.aeroid.orufy.presentation

import android.util.Patterns
import android.widget.Toast
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.aeroid.orufy.R
import com.aeroid.orufy.navigation.Routes
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavHostController, appViewModel: AppViewModel) {


    var inputUrl by remember { mutableStateOf("")}
    val context = LocalContext.current // Get context for showing Toasts

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "WebToNative",
                        fontWeight = FontWeight.Bold,
                        color = Color.White)
                        },
                actions = {
                    IconButton(
                        onClick = { navController.navigate(Routes.HistoryScreen) },
                        modifier = Modifier
                            .padding(end = 10.dp)
                            .size(32.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.List,
                            contentDescription = "History",
                            modifier = Modifier.fillMaxSize(),
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(Color(91, 191, 241, 255))
            )
        }
    ) { padding->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(vertical = 25.dp, horizontal = 16.dp)
        ) {

            //HorizontalPager for image sliding
            ImageCarousel()

            Spacer(modifier = Modifier.height(20.dp))

            //TextField for url
            Box(
                modifier = Modifier
                    .padding(horizontal = 15.dp)
                    .background(
                        color = Color(21, 21, 21, 64),
                        shape = RoundedCornerShape(80.dp)
                    )
                    .padding(8.dp),
                contentAlignment = Alignment.Center
            ) {

                BasicTextField(
                    value = inputUrl,
                    onValueChange = {
                        inputUrl = it
                    },
                    textStyle = TextStyle(
                        textAlign = TextAlign.Center,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 18.sp,
                        color = Color.DarkGray
                    ),
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    decorationBox = { innerTextField ->
                        if (inputUrl.isEmpty()) {
                            Text(
                                text = "Enter URL",
                                modifier = Modifier.fillMaxWidth(),
                                style = TextStyle(
                                    color = Color.Gray, // Hint color
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    textAlign = TextAlign.Center
                                )
                            )
                        }
                        innerTextField()
                    }
                )
            }

            Spacer(Modifier.height(8.dp))

            //Open button
            Box(
                modifier = Modifier
                    .padding(horizontal = 80.dp, vertical = 20.dp)
                    .background(
                        color = Color(91, 191, 241, 255),
                        shape = RoundedCornerShape(30.dp)
                    )
                    .padding(12.dp)
                    .clickable {
                        val trimmedUrl = inputUrl.trim() // Trim leading/trailing spaces
                        when {
                            // Empty Input check
                            trimmedUrl.isEmpty() -> {
                                Toast
                                    .makeText(context, "URL cannot be empty.", Toast.LENGTH_SHORT)
                                    .show()
                            }
                            // Invalid URL Format check
                            !Patterns.WEB_URL.matcher(trimmedUrl).matches() -> {
                                Toast
                                    .makeText(context, "Please enter a valid URL.", Toast.LENGTH_SHORT)
                                    .show()
                            }
                            // Validation passed
                            else -> {
                                // Automatically prepend https:// if missing
                                val finalUrl = if (trimmedUrl.startsWith("http://") || trimmedUrl.startsWith("https://")) {
                                    trimmedUrl
                                } else {
                                    "https://$trimmedUrl"
                                }
                                navController.navigate(Routes.WebviewScreen(finalUrl))
                                appViewModel.saveUrl(url = finalUrl)
                            }
                        }
                    },
                contentAlignment = Alignment.Center
            ){
                Text(
                    text = "Open",
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    color = Color.White,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}



@Composable
fun ImageCarousel() {

    val pagerState = rememberPagerState(
        pageCount = { 3 }
    )

    val images = listOf(
        R.drawable.img_1,
        R.drawable.img_3,
        R.drawable.img_2
    )


    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        HorizontalPager(
            state = pagerState,
            contentPadding = PaddingValues(end = 40.dp),
            pageSpacing = 12.dp,
            modifier = Modifier.fillMaxWidth(),

        ) { page ->
            Image(
                painter = painterResource(images[page]),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(16.dp)),
                contentScale = ContentScale.Crop
            )
        }

        Row {
            repeat(3) { index ->
                Box(
                    modifier = Modifier
                        .padding(4.dp)
                        .size(8.dp)
                        .background(
                            if (pagerState.currentPage == index) Color.Black else Color.Gray,
                            CircleShape
                        )
                )
            }
        }
    }
}


