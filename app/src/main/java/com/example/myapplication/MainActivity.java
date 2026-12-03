package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.databinding.ActivityHomescreenBinding;
import com.example.myapplication.db.BookmarkDatabaseHelper;
import com.example.myapplication.model.Bookmark;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ActivityHomescreenBinding binding;
    private BookmarkDatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityHomescreenBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        dbHelper = new BookmarkDatabaseHelper(this);
        dbHelper.seedInitialDataIfEmpty();

        binding.btnCreate.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, BookmarkActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadBookmarks();
    }

    private void loadBookmarks() {
        binding.bookmarksContainer.removeAllViews();

        List<Bookmark> bookmarks = dbHelper.getAllBookmarks();
        LayoutInflater inflater = LayoutInflater.from(this);

        for (int i = 0; i < bookmarks.size(); i++) {
            final Bookmark bookmark = bookmarks.get(i);
            View itemView = inflater.inflate(R.layout.item_bookmark, binding.bookmarksContainer, false);

            TextView textTitle = itemView.findViewById(R.id.textTitle);
            TextView textInfo = itemView.findViewById(R.id.textInfo);
            TextView textDescription = itemView.findViewById(R.id.textDescription);
            LinearLayout cardBookmark = itemView.findViewById(R.id.cardBookmark);

            textTitle.setText(bookmark.getTitle().isEmpty() ? "TITLE" : bookmark.getTitle());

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

            textInfo.setText(infoText.toString());
            textDescription.setText(bookmark.getDescription().isEmpty() ? "DESCRIPTION" : bookmark.getDescription());

            LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) cardBookmark.getLayoutParams();
            if (i % 2 == 1) {
                params.setMarginStart(dpToPx(48));
                params.setMarginEnd(dpToPx(16));
            } else {
                params.setMarginStart(dpToPx(24));
                params.setMarginEnd(dpToPx(24));
            }

            if (bookmark.isHighlighted() || i == 0) {
                cardBookmark.setBackgroundResource(R.drawable.bg_card_selected);
            } else {
                cardBookmark.setBackgroundResource(R.drawable.bg_card);
            }
            cardBookmark.setLayoutParams(params);

            cardBookmark.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, BookmarkActivity.class);
                intent.putExtra("BOOKMARK_ID", bookmark.getId());
                startActivity(intent);
            });

            binding.bookmarksContainer.addView(itemView);
        }
    }

    private int dpToPx(int dp) {
        return (int) (dp * getResources().getDisplayMetrics().density);
    }
}