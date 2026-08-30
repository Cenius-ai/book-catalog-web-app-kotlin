package com.example

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class BooksTest {

    @Test
    fun `seed data returns exactly 10 books`() {
        val books = seedBooks()
        assertEquals(10, books.size, "should seed exactly 10 books")
    }

    @Test
    fun `each book has all required fields populated`() {
        for (book in seedBooks()) {
            assertTrue(book.id > 0, "book id should be positive: ${book.id}")
            assertTrue(book.title.isNotBlank(), "book title should not be blank")
            assertTrue(book.author.isNotBlank(), "book author should not be blank")
            assertTrue(book.year > 0, "book year should be positive: ${book.year}")
            assertTrue(book.description.isNotBlank(), "book description should not be blank")
        }
    }

    @Test
    fun `book ids are unique`() {
        val books = seedBooks()
        val ids = books.map { it.id }
        assertEquals(ids.distinct().size, ids.size, "all book ids should be unique")
    }

    @Test
    fun `home template contains welcome message`() {
        val html = homeTemplate()
        assertTrue(html.contains("Welcome"), "home page should contain 'Welcome' message")
        assertTrue(html.contains("Book Catalog"), "home page should contain 'Book Catalog'")
    }

    @Test
    fun `home template is valid HTML with doctype`() {
        val html = homeTemplate()
        assertTrue(html.startsWith("<!DOCTYPE html>") || html.contains("<!DOCTYPE html>"),
            "should contain doctype declaration")
    }

    @Test
    fun `book list template contains all books`() {
        val books = seedBooks()
        val html = bookListTemplate(books)
        for (book in books) {
            assertTrue(html.contains(book.title), "book list should contain '${book.title}'")
        }
    }

    @Test
    fun `book detail template shows full book info`() {
        val book = seedBooks().first()
        val html = bookDetailTemplate(book)
        assertTrue(html.contains(book.title), "detail should contain title")
        assertTrue(html.contains(book.author), "detail should contain author")
        assertTrue(html.contains(book.year.toString()), "detail should contain year")
        assertTrue(html.contains(book.description), "detail should contain description")
    }

    @Test
    fun `book detail template links back to book list`() {
        val book = seedBooks().first()
        val html = bookDetailTemplate(book)
        assertTrue(html.contains("/books"), "detail should link back to book list")
    }

    @Test
    fun `not found template shows error for unknown book`() {
        val html = notFoundTemplate(999)
        assertTrue(html.contains("Book Not Found"), "should show not found message")
        assertTrue(html.contains("View All Books"), "should have link to books list")
    }
}
