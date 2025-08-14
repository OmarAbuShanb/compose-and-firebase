package com.example.composeandfirebase

import com.example.composeandfirebase.data.Course
import com.google.firebase.firestore.DocumentReference
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.QuerySnapshot

fun getDocumentsFromFirestore(
    collectionPath: String,
    onSuccess: (QuerySnapshot) -> Unit,
    onFailure: (Exception) -> Unit,
) {
    val db = FirebaseFirestore.getInstance()

    db
        .collection(collectionPath)
        .get()
        .addOnSuccessListener { onSuccess(it) }
        .addOnFailureListener { onFailure(it) }
}

fun addDocumentToFirebase(
    collectionPath: String,
    courses: Course,
    onSuccess: (DocumentReference) -> Unit,
    onFailure: (Exception) -> Unit,
) {
    val db = FirebaseFirestore.getInstance()

    db
        .collection(collectionPath)
        .add(courses)
        .addOnSuccessListener { onSuccess(it) }
        .addOnFailureListener { onFailure(it) }
}

fun updateDocumentToFirestore(
    collectionPath: String,
    course: Course,
    onSuccess: () -> Unit,
    onFailure: (Exception) -> Unit,
) {
    val db = FirebaseFirestore.getInstance()

    db
        .collection(collectionPath)
        .document(course.courseID.toString())
        .set(course)
        .addOnSuccessListener { onSuccess() }
        .addOnFailureListener { onFailure(it) }
}

fun deleteDataFromFirebase(
    courseID: String?,
    collectionPath: String,
    onSuccess: () -> Unit,
    onFailure: (Exception) -> Unit,
) {
    val db = FirebaseFirestore.getInstance();

    db
        .collection(collectionPath)
        .document(courseID.toString())
        .delete()
        .addOnSuccessListener { onSuccess() }
        .addOnFailureListener { onFailure(it) }
}
