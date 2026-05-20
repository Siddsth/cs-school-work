package Src;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class TextbookTest {

    private ByteArrayOutputStream outputStream;

    @Before
    public void setUp() {
        // Clear bookmarks before each test
        Textbook.clearBookmarks();

        // Capture System.out
        outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
    }

    // ============================================================
    // TEST CASE 1: VALID INPUT
    // ============================================================
    @Test
    public void testAddBookmark_ValidBook() {
        // ARRANGE
        Textbook book = new Textbook(
                "Calculus",
                "James Stewart",
                "8th Edition",
                "9781285741550"
        );

        // ACT
        book.addBookmark();

        // ASSERT
        String output = outputStream.toString().trim();

        // 1. Correct success message
        assertEquals("Bookmarked: Calculus", output);

        // 2. Book added to list
        assertEquals(1, Textbook.getBookmarkedBooks().size());

        // 3. Correct object stored
        assertTrue(Textbook.getBookmarkedBooks().contains(book));
    }

    // ============================================================
    // TEST CASE 2: INVALID INPUT
    // ============================================================
    @Test
    public void testAddBookmark_InvalidBook() {
        // ARRANGE (missing required fields → invalid)
        Textbook invalidBook = new Textbook(
                "",                  // invalid title
                "Unknown Author",
                "",                  // invalid edition
                ""                   // invalid ISBN
        );

        // ACT
        invalidBook.addBookmark();

        // ASSERT
        String output = outputStream.toString().trim();

        // 1. Error message shown
        assertTrue(output.contains("Error"));

        // 2. Nothing added to bookmarks
        assertEquals(0, Textbook.getBookmarkedBooks().size());

        // 3. Invalid book NOT stored
        assertFalse(Textbook.getBookmarkedBooks().contains(invalidBook));
    }
}