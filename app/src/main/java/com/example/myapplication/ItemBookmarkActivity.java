package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.databinding.ActivityItemBookmarkBinding;
import com.example.myapplication.db.BookmarkDatabaseHelper;
import com.example.myapplication.model.Bookmark;

public class ItemBookmarkActivity extends AppCompatActivity {

    private ActivityItemBookmarkBinding binding;
    private BookmarkDatabaseHelper dbHelper;
    private long bookmarkId = -1L;
    private Bookmark bookmark;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityItemBookmarkBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        dbHelper = new BookmarkDatabaseHelper(this);
        if (getIntent() != null && getIntent().hasExtra("BOOKMARK_ID")) {
            bookmarkId = getIntent().getLongExtra("BOOKMARK_ID", -1L);
        }

        loadBookmark();

        binding.btnHome.setOnClickListener(v -> navigateToHome());

        binding.itemBookmark.cardBookmark.setOnClickListener(v -> {
            if (bookmark != null) {
                Toast.makeText(ItemBookmarkActivity.this, "Bookmark selected: " + bookmark.getTitle(), Toast.LENGTH_SHORT).show();
            }
        });

        binding.btnEditBookmark.setOnClickListener(v -> {
            if (bookmarkId != -1L) {
                Intent intent = new Intent(ItemBookmarkActivity.this, BookmarkActivity.class);
                intent.putExtra("BOOKMARK_ID", bookmarkId);
                startActivity(intent);
                finish();
            }
        });

        binding.btnDeleteBookmark.setOnClickListener(v -> {
            if (bookmarkId != -1L) {
                dbHelper.deleteBookmark(bookmarkId);
                Toast.makeText(ItemBookmarkActivity.this, "Bookmark deleted", Toast.LENGTH_SHORT).show();
                navigateToHome();
            }
        });
    }

    private void loadBookmark() {
        if (bookmarkId != -1L) {
            bookmark = dbHelper.getBookmarkById(bookmarkId);
            if (bookmark != null) {
                binding.itemBookmark.textTitle.setText(bookmark.getTitle().isEmpty() ? "TITLE" : bookmark.getTitle());

                StringBuilder infoText = new StringBuilder("INFO: ");
                boolean added = false;
                if (!bookmark.getTimeDate().isEmpty()) {
                    infoText.append("- ").append(bookmark.getTimeDate()).append(" ");
                    added = true;
                }
                if (!bookmark.getLocation().isEmpty()) {
                    infoText.append("- ").append(bookmark.getLocation()).append(" ");
                    added = true;
                }
                if (!bookmark.getType().isEmpty()) {
                    infoText.append("- ").append(bookmark.getType()).append(" (LOGO)");
                    added = true;
                }
                if (!added) {
                    infoText.append("- TIME/DATE - LOCATION - TYPE OF BOOKMARK (LOGO)");
                }

                binding.itemBookmark.textInfo.setText(infoText.toString());
                binding.itemBookmark.textDescription.setText(bookmark.getDescription().isEmpty() ? "DESCRIPTION" : bookmark.getDescription());
            }
        }
    }

    private void navigateToHome() {
        Intent intent = new Intent(this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intent);
        finish();
    }
}