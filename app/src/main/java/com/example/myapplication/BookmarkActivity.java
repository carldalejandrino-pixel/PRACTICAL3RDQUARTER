package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.databinding.ActivityBookmarkBinding;
import com.example.myapplication.db.BookmarkDatabaseHelper;
import com.example.myapplication.model.Bookmark;

public class BookmarkActivity extends AppCompatActivity {

    private ActivityBookmarkBinding binding;
    private BookmarkDatabaseHelper dbHelper;
    private long bookmarkId = -1L;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityBookmarkBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        dbHelper = new BookmarkDatabaseHelper(this);

        if (getIntent() != null && getIntent().hasExtra("BOOKMARK_ID")) {
            bookmarkId = getIntent().getLongExtra("BOOKMARK_ID", -1L);
        }

        if (bookmarkId != -1L) {
            Bookmark bookmark = dbHelper.getBookmarkById(bookmarkId);
            if (bookmark != null) {
                binding.editTitle.setText(bookmark.getTitle());
                binding.editLocation.setText(bookmark.getLocation());
                binding.editTimeDate.setText(bookmark.getTimeDate());
                binding.editType.setText(bookmark.getType());
                binding.editDescription.setText(bookmark.getDescription());
            }
        }

        setupTextWatchers();
        updatePreview();

        binding.btnSaveBookmark.setOnClickListener(v -> saveBookmark());
    }

    private void setupTextWatchers() {
        TextWatcher watcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                updatePreview();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        };

        binding.editTitle.addTextChangedListener(watcher);
        binding.editLocation.addTextChangedListener(watcher);
        binding.editTimeDate.addTextChangedListener(watcher);
        binding.editType.addTextChangedListener(watcher);
        binding.editDescription.addTextChangedListener(watcher);
    }

    private void updatePreview() {
        String title = binding.editTitle.getText().toString().trim();
        String location = binding.editLocation.getText().toString().trim();
        String timeDate = binding.editTimeDate.getText().toString().trim();
        String type = binding.editType.getText().toString().trim();
        String description = binding.editDescription.getText().toString().trim();

        binding.previewTitle.setText(title.isEmpty() ? "TITLE" : title);

        StringBuilder infoStr = new StringBuilder("INFO: ");
        boolean added = false;
        if (!timeDate.isEmpty()) {
            infoStr.append("- ").append(timeDate).append(" ");
            added = true;
        }
        if (!location.isEmpty()) {
            infoStr.append("- ").append(location).append(" ");
            added = true;
        }
        if (!type.isEmpty()) {
            infoStr.append("- ").append(type).append(" (LOGO)");
            added = true;
        }
        if (!added) {
            infoStr.append("- TIME/DATE - LOCATION - TYPE OF BOOKMARK (LOGO)");
        }
        binding.previewInfo.setText(infoStr.toString());

        binding.previewDescription.setText(description.isEmpty() ? "DESCRIPTION" : description);
    }

    private void saveBookmark() {
        String title = binding.editTitle.getText().toString().trim();
        String location = binding.editLocation.getText().toString().trim();
        String timeDate = binding.editTimeDate.getText().toString().trim();
        String type = binding.editType.getText().toString().trim();
        String description = binding.editDescription.getText().toString().trim();

        if (title.isEmpty()) {
            Toast.makeText(this, "Please enter a title", Toast.LENGTH_SHORT).show();
            return;
        }

        Bookmark bookmark = new Bookmark(
                bookmarkId != -1L ? bookmarkId : 0L,
                title,
                timeDate,
                location,
                type,
                description,
                true
        );

        long savedId;
        if (bookmarkId != -1L) {
            dbHelper.updateBookmark(bookmark);
            savedId = bookmarkId;
        } else {
            savedId = dbHelper.insertBookmark(bookmark);
        }

        Toast.makeText(this, "Bookmark Saved!", Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(this, ItemBookmarkActivity.class);
        intent.putExtra("BOOKMARK_ID", savedId);
        startActivity(intent);
        finish();
    }
}