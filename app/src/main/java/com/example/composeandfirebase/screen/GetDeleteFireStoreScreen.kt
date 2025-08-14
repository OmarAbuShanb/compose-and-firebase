package com.example.composeandfirebase.screen

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.composeandfirebase.composable.LoadingDialog
import com.example.composeandfirebase.data.Course
import com.example.composeandfirebase.deleteDataFromFirebase
import com.example.composeandfirebase.getDocumentsFromFirestore
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun GetDeleteFireStoreScreen(navController: NavHostController) {
    val context = LocalContext.current
    val courseList = remember { mutableStateListOf<Course?>() }
    val isLoading = remember { mutableStateOf(true) }

    var showLoadingDialog by remember { mutableStateOf(false) }

    val animationDurationMillis = 400L

    val animateTrigger = remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()

    val dismissFun: () -> Job = {
        coroutineScope.launch {
            animateTrigger.value = false
            delay(animationDurationMillis - 200)
            showLoadingDialog = false
        }
    }

    val getDocumentsFun = {
        getDocumentsFromFirestore(
            "Courses",
            onSuccess = {
                isLoading.value = false

                if (!it.isEmpty) {
                    val list = it.documents
                    val courses = ArrayList<Course?>()

                    for (document in list) {
                        val course = document.toObject(Course::class.java)
                        course?.courseID = document.id
                        courses.add(course)
                    }

                    courseList.clear()
                    courseList.addAll(courses)
                } else {
                    Toast.makeText(
                        context,
                        "No data found in Database",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            },
            onFailure = {
                isLoading.value = false
                Toast.makeText(context, it.message, Toast.LENGTH_SHORT).show()
            }
        )
    }

    LaunchedEffect(key1 = Unit) {
        getDocumentsFun()
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                modifier = Modifier.clip(CircleShape),
                containerColor = Color.Black,
                contentColor = Color.White,
                onClick = {
                    navController.navigate("AddEditFireStoreScreen")
                }
            ) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = null,
                )
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .background(Color.White),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (isLoading.value)
                CircularProgressIndicator(
                    modifier = Modifier.size(44.dp),
                    color = Color.White,
                    strokeWidth = 3.dp,
                    trackColor = Color.Black,
                    strokeCap = StrokeCap.Round
                )
            else LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {
                items(courseList) { item ->
                    Card(
                        modifier = Modifier
                            .padding(horizontal = 10.dp, vertical = 6.dp)
                            .clickable {
                                navController.navigate(
                                    "AddEditFireStoreScreen?" +
                                            "id=${item?.courseID}" +
                                            "&name=${item?.courseName}" +
                                            "&number=${item?.courseDuration}" +
                                            "&address=${item?.courseDescription}",
                                )
                            },
                        elevation = CardDefaults.cardElevation(6.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .padding(8.dp)
                                .fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column {
                                Spacer(modifier = Modifier.width(5.dp))
                                item?.courseName?.let {
                                    Text(
                                        text = it,
                                        modifier = Modifier.padding(4.dp),
                                        color = Color.Red,
                                        textAlign = TextAlign.Center,
                                        style = TextStyle(
                                            fontSize = 20.sp, fontWeight = FontWeight.Bold
                                        )
                                    )
                                }
                                Spacer(modifier = Modifier.height(5.dp))
                                item?.courseDuration?.let {
                                    Text(
                                        text = it,
                                        modifier = Modifier.padding(4.dp),
                                        color = Color.Black,
                                        textAlign = TextAlign.Center,
                                        style = TextStyle(
                                            fontSize = 15.sp
                                        )
                                    )
                                }
                                Spacer(modifier = Modifier.width(5.dp))
                                item?.courseDescription?.let {
                                    Text(
                                        text = it,
                                        modifier = Modifier.padding(4.dp),
                                        color = Color.Black,
                                        textAlign = TextAlign.Center,
                                        style = TextStyle(fontSize = 15.sp)
                                    )
                                }
                            }
                            IconButton(
                                onClick = {
                                    showLoadingDialog = true

                                    deleteDataFromFirebase(
                                        item?.courseID,
                                        "Courses",
                                        onSuccess = {
                                            Toast.makeText(
                                                context,
                                                "تم الحذف بنجاح",
                                                Toast.LENGTH_SHORT
                                            ).show()

                                            dismissFun()

                                            courseList.remove(item)
                                        }
                                    ) {
                                        Toast.makeText(
                                            context,
                                            it.message,
                                            Toast.LENGTH_SHORT
                                        ).show()

                                        dismissFun()
                                    }
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Delete,
                                    contentDescription = null,
                                    tint = Color.Red,
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (showLoadingDialog) {
        LoadingDialog(
            animateTrigger,
            animationDurationMillis,
        ) {
            dismissFun()
        }
    }
}
