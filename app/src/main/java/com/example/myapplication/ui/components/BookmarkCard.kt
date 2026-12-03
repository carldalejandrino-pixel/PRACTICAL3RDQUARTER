package com.example.myapplication.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.model.Bookmark

@Composable
fun BookmarkCard(
    bookmark: Bookmark,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    val shape = RoundedCornerShape(16.dp)
    val cardBgColor = Color(0xFF2B5987)
    val titleColor = Color(0xFF77B9A9)
    val purpleBorderColor = Color(0xFF9D27B0)

    val borderModifier = if (bookmark.isHighlighted) {
        Modifier.border(width = 3.dp, color = purpleBorderColor, shape = shape)
    } else {
        Modifier
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .then(borderModifier)
            .clip(shape)
            .background(cardBgColor)
            .clickable { onClick() }
            .padding(14.dp)
    ) {
        // Title
        Text(
            text = bookmark.title.ifEmpty { "TITLE" },
            color = titleColor,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )

        // Info Line
        val infoText = buildString {
            append("INFO: ")
            if (bookmark.timeDate.isNotEmpty()) append("- ${bookmark.timeDate} ")
            if (bookmark.location.isNotEmpty()) append("- ${bookmark.location} ")
            if (bookmark.type.isNotEmpty()) append("- ${bookmark.type} (LOGO)")
            if (bookmark.timeDate.isEmpty() && bookmark.location.isEmpty() && bookmark.type.isEmpty()) {
                append("- TIME/DATE - LOCATION - TYPE OF BOOKMARK (LOGO)")
            }
        }

        Text(
            text = infoText,
            color = Color.White,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 4.dp)
        )

        // Description
        Text(
            text = bookmark.description.ifEmpty { "DESCRIPTION" },
            color = Color.White,
            fontSize = 11.sp,
            modifier = Modifier.padding(top = 6.dp, start = 8.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun BookmarkCardPreview() {
    BookmarkCard(
        bookmark = Bookmark(
            title = "TITLE",
            timeDate = "10:30 AM 10/24",
            location = "Tokyo, Japan",
            type = "TRAVEL",
            description = "DESCRIPTION",
            isHighlighted = true
        )
    )
}