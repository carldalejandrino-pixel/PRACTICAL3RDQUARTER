package com.example.myapplication.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.model.Bookmark
import com.example.myapplication.ui.components.BookmarkCard

@Composable
fun BookmarkHomeScreen(
    modifier: Modifier = Modifier
) {
    // Initial sample bookmarks matching the template design
    var bookmarks by remember {
        mutableStateOf(
            listOf(
                Bookmark(
                    id = "1",
                    title = "TITLE",
                    timeDate = "TIME/DATE",
                    location = "LOCATION",
                    type = "TYPE OF BOOKMARK",
                    description = "DESCRIPTION",
                    isHighlighted = true
                ),
                Bookmark(
                    id = "2",
                    title = "TITLE",
                    timeDate = "TIME/DATE",
                    location = "LOCATION",
                    type = "TYPE OF BOOKMARK",
                    description = "DESCRIPTION"
                ),
                Bookmark(
                    id = "3",
                    title = "TITLE",
                    timeDate = "TIME/DATE",
                    location = "LOCATION",
                    type = "TYPE OF BOOKMARK",
                    description = "DESCRIPTION"
                ),
                Bookmark(
                    id = "4",
                    title = "TITLE",
                    timeDate = "TIME/DATE",
                    location = "LOCATION",
                    type = "TYPE OF BOOKMARK",
                    description = "DESCRIPTION"
                )
            )
        )
    }

    var showCreateDialog by remember { mutableStateOf(false) }
    var selectedBookmarkId by remember { mutableStateOf("1") }

    // Dialog state
    var inputTitle by remember { mutableStateOf("") }
    var inputTimeDate by remember { mutableStateOf("") }
    var inputLocation by remember { mutableStateOf("") }
    var inputType by remember { mutableStateOf("") }
    var inputDescription by remember { mutableStateOf("") }

    // Screen background gradient
    val backgroundBrush = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF116D8A),
            Color(0xFF1494A6),
            Color(0xFFF4CF2B)
        )
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(brush = backgroundBrush)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Header Bar
            HeaderBar(
                onCreateClick = { showCreateDialog = true }
            )

            // Bookmarks List
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                itemsIndexed(bookmarks) { index, bookmark ->
                    // Alternate indentation matching the reference layout
                    val startPadding = if (index % 2 == 1) 24.dp else 0.dp
                    val endPadding = if (index % 2 == 1) 0.dp else 0.dp

                    BookmarkCard(
                        bookmark = bookmark.copy(isHighlighted = bookmark.id == selectedBookmarkId),
                        modifier = Modifier.padding(start = startPadding, end = endPadding),
                        onClick = {
                            selectedBookmarkId = bookmark.id
                        }
                    )
                }
            }
        }

        // Create Bookmark Dialog
        if (showCreateDialog) {
            AlertDialog(
                onDismissRequest = { showCreateDialog = false },
                containerColor = Color(0xFF163961),
                title = {
                    Text(
                        text = "CREATE BOOKMARK",
                        color = Color(0xFF77B9A9),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                text = {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = inputTitle,
                            onValueChange = { inputTitle = it },
                            label = { Text("Title", color = Color.White) },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color(0xFF77B9A9),
                                unfocusedBorderColor = Color(0xFF396DA8),
                                focusedTextColor = Color.White,
                                unfocusedTextColor = Color.White
                            ),
                            modifier = Modifier.fillMaxWidth()
                        )

                        OutlinedTextField(
                            value = inputLocation,
                            onValueChange = { inputLocation = it },
                            label = { Text("Location", color = Color.White) },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color(0xFF77B9A9),
                                unfocusedBorderColor = Color(0xFF396DA8),
                                focusedTextColor = Color.White,
                                unfocusedTextColor = Color.White
                            ),
                            modifier = Modifier.fillMaxWidth()
                        )

                        OutlinedTextField(
                            value = inputTimeDate,
                            onValueChange = { inputTimeDate = it },
                            label = { Text("Time / Date", color = Color.White) },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color(0xFF77B9A9),
                                unfocusedBorderColor = Color(0xFF396DA8),
                                focusedTextColor = Color.White,
                                unfocusedTextColor = Color.White
                            ),
                            modifier = Modifier.fillMaxWidth()
                        )

                        OutlinedTextField(
                            value = inputType,
                            onValueChange = { inputType = it },
                            label = { Text("Type / Category", color = Color.White) },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color(0xFF77B9A9),
                                unfocusedBorderColor = Color(0xFF396DA8),
                                focusedTextColor = Color.White,
                                unfocusedTextColor = Color.White
                            ),
                            modifier = Modifier.fillMaxWidth()
                        )

                        OutlinedTextField(
                            value = inputDescription,
                            onValueChange = { inputDescription = it },
                            label = { Text("Description", color = Color.White) },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color(0xFF77B9A9),
                                unfocusedBorderColor = Color(0xFF396DA8),
                                focusedTextColor = Color.White,
                                unfocusedTextColor = Color.White
                            ),
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                },
                confirmButton = {
                    Button(
                        onClick = {
                            if (inputTitle.isNotBlank()) {
                                val newBookmark = Bookmark(
                                    title = inputTitle,
                                    timeDate = inputTimeDate,
                                    location = inputLocation,
                                    type = inputType,
                                    description = inputDescription,
                                    isHighlighted = true
                                )
                                bookmarks = listOf(newBookmark) + bookmarks
                                selectedBookmarkId = newBookmark.id
                                // Reset fields
                                inputTitle = ""
                                inputTimeDate = ""
                                inputLocation = ""
                                inputType = ""
                                inputDescription = ""
                                showCreateDialog = false
                            }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF4F85C7)
                        )
                    ) {
                        Text("SAVE", color = Color(0xFFF4E64A), fontWeight = FontWeight.Bold)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showCreateDialog = false }) {
                        Text("CANCEL", color = Color.White)
                    }
                }
            )
        }
    }
}

@Composable
private fun HeaderBar(
    onCreateClick: () -> Unit
) {
    val headerBrush = Brush.verticalGradient(
        colors = listOf(Color(0xFF1C4573), Color(0xFF163961))
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(73.dp)
            .clip(RoundedCornerShape(bottomStart = 12.dp, bottomEnd = 12.dp))
            .background(brush = headerBrush)
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "🌍",
            fontSize = 32.sp
        )

        Spacer(modifier = Modifier.width(8.dp))

        Text(
            text = "PinBook!",
            color = Color(0xFFF7E94A),
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.weight(1f)
        )

        Box(
            modifier = Modifier
                .width(100.dp)
                .height(40.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color(0xFF4F85C7), Color(0xFF396DA8))
                    )
                )
                .clickable { onCreateClick() },
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "CREATE",
                color = Color(0xFFF4E64A),
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BookmarkHomeScreenPreview() {
    BookmarkHomeScreen()
}