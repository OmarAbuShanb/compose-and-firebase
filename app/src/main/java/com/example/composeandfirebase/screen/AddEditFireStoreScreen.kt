package com.example.composeandfirebase.screen

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.composeandfirebase.addDocumentToFirebase
import com.example.composeandfirebase.composable.LoadingDialog
import com.example.composeandfirebase.composable.MyButton
import com.example.composeandfirebase.composable.MyOutlinedTextField
import com.example.composeandfirebase.data.Course
import com.example.composeandfirebase.updateDocumentToFirestore
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun AddEditFireStoreScreen(
    navController: NavHostController,
    id: String = "",
    name: String = "",
    number: String = "",
    address: String = "",
) {
    var showLoadingDialog by remember { mutableStateOf(false) }

    val animationDurationMillis = 400L

    val animateTrigger = remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()

    val context = LocalContext.current

    val dismissLoadingDialog: () -> Job = {
        coroutineScope.launch {
            animateTrigger.value = false
            delay(animationDurationMillis - 200)
            showLoadingDialog = false
        }
    }

    val nameState = remember { mutableStateOf(name) }
    val numberState = remember { mutableStateOf(number) }
    val addressState = remember { mutableStateOf(address) }

    Column(
        Modifier
            .background(Color.White)
            .padding(start = 16.dp, end = 16.dp, bottom = 16.dp)
    ) {
        Spacer(modifier = Modifier.weight(1f))
        MyOutlinedTextField(
            label = "Name",
            textState = nameState,
        )
        MyOutlinedTextField(
            label = "Number",
            modifier = Modifier.padding(top = 5.dp),
            keyboardType = KeyboardType.Number,
            textState = numberState,
        )
        MyOutlinedTextField(
            label = "Address",
            modifier = Modifier.padding(top = 5.dp),
            imeAction = ImeAction.Done,
            textState = addressState,
        )
        Spacer(modifier = Modifier.weight(8f))
        MyButton(
            buText = if (id.isEmpty()) "Save" else "Edit"
        ) {
            showLoadingDialog = true
            if (id.isEmpty()) {
                addDocumentToFirebase(
                    "Courses",
                    Course(
                        courseName = nameState.value,
                        courseDuration = numberState.value,
                        courseDescription = addressState.value,
                    ),
                    onFailure = {
                        dismissLoadingDialog()
                        Toast.makeText(context, it.message, Toast.LENGTH_SHORT).show()
                    },
                    onSuccess = {
                        dismissLoadingDialog()
                        Toast.makeText(context, it.path, Toast.LENGTH_SHORT).show()
                    }
                )
            } else {
                updateDocumentToFirestore(
                    "Courses",
                    Course(
                        id,
                        courseName = nameState.value,
                        courseDuration = numberState.value,
                        courseDescription = addressState.value,
                    ),
                    onFailure = {
                        dismissLoadingDialog()
                        Toast.makeText(context, it.message, Toast.LENGTH_SHORT).show()
                    },
                    onSuccess = {
                        dismissLoadingDialog()
                        Toast.makeText(context, "تم التعديل بنجاح", Toast.LENGTH_SHORT).show()
                        navController.popBackStack()
                    }
                )
            }
        }
    }

    if (showLoadingDialog) {
        LoadingDialog(
            animateTrigger,
            animationDurationMillis,
        ) {
            dismissLoadingDialog()
        }
    }
}


