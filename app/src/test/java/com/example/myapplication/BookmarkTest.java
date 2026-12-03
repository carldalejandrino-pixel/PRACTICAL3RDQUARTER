package com.example.myapplication;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import com.example.myapplication.model.Bookmark;

import org.junit.Test;

public class BookmarkTest {

    @Test
    public void testBookmarkDefaultConstructor() {
        Bookmark bookmark = new Bookmark();
        assertEquals(0, bookmark.getId());
        assertEquals("", bookmark.getTitle());
        assertEquals("", bookmark.getTimeDate());
        assertEquals("", bookmark.getLocation());
        assertEquals("", bookmark.getType());
        assertEquals("", bookmark.getDescription());
        assertFalse(bookmark.isHighlighted());
    }

    @Test
    public void testBookmarkParameterizedConstructor() {
        Bookmark bookmark = new Bookmark(1L, "Paris Travel", "10:00 AM", "Paris", "Travel", "Eiffel Tower visit", true);
        assertEquals(1L, bookmark.getId());
        assertEquals("Paris Travel", bookmark.getTitle());
        assertEquals("10:00 AM", bookmark.getTimeDate());
        assertEquals("Paris", bookmark.getLocation());
        assertEquals("Travel", bookmark.getType());
        assertEquals("Eiffel Tower visit", bookmark.getDescription());
        assertTrue(bookmark.isHighlighted());
    }

    @Test
    public void testBookmarkSettersAndGetters() {
        Bookmark bookmark = new Bookmark();
        bookmark.setId(5L);
        bookmark.setTitle("Tech Talk");
        bookmark.setTimeDate("02:00 PM");
        bookmark.setLocation("SF");
        bookmark.setType("Work");
        bookmark.setDescription("Android Dev");
        bookmark.setHighlighted(true);

        assertEquals(5L, bookmark.getId());
        assertEquals("Tech Talk", bookmark.getTitle());
        assertEquals("02:00 PM", bookmark.getTimeDate());
        assertEquals("SF", bookmark.getLocation());
        assertEquals("Work", bookmark.getType());
        assertEquals("Android Dev", bookmark.getDescription());
        assertTrue(bookmark.isHighlighted());
    }
}