package com.empyrean.elide

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*

class BookTest {

    @Test
    fun testBookEntity() {
        val book = com.empyrean.elide.model.Book()
        book.title = "Test Book"
        book.author = "Test Author"
        book.isbn = "123-456-789"
        
        assertEquals("Test Book", book.title)
        assertEquals("Test Author", book.author)
        assertEquals("123-456-789", book.isbn)
        assertEquals(0L, book.id)
    }
    
    @Test
    fun testBookEntityWithId() {
        val book = com.empyrean.elide.model.Book()
        book.id = 1L
        book.title = "Another Book"
        book.author = "Another Author"
        
        assertEquals(1L, book.id)
        assertEquals("Another Book", book.title)
    }
}
