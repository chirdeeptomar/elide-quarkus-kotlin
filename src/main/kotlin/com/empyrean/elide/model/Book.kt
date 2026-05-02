package com.empyrean.elide.model

import com.yahoo.elide.annotation.Include
import jakarta.persistence.*

@Entity
@Table(name = "books")
@Include(rootLevel = true, name = "book")
class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0

    @Column(nullable = false)
    var title: String = ""

    @Column(nullable = false)
    var author: String = ""

    @Column
    var isbn: String? = null
}
