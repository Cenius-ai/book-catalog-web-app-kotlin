package com.example

import kotlinx.html.*
import kotlinx.html.stream.createHTML

fun htmlPage(block: FlowContent.() -> Unit): String = "<!DOCTYPE html>" + createHTML().html {
    head {
        meta { charset = "utf-8" }
        meta { name = "viewport"; content = "width=device-width, initial-scale=1" }
        title("Book Catalog")
        link {
            rel = "preconnect"
            href = "https://fonts.googleapis.com"
        }
        link {
            rel = "preconnect"
            href = "https://fonts.gstatic.com"
            attributes["crossorigin"] = ""
        }
        link {
            href = "https://fonts.googleapis.com/css2?family=JetBrains+Mono:ital,wght@0,400;0,500;1,400&family=Space+Grotesk:wght@400;500;600;700&display=swap"
            rel = "stylesheet"
        }
        style {
            unsafe {
                raw("""
                :root {
                    --accent: oklch(0.58 0.16 340);
                    --accent-hex: #b54d98;
                    --accent-light: oklch(0.78 0.10 340);
                    --bg: #faf9fa;
                    --surface: #ffffff;
                    --surface-alt: #f3f1f3;
                    --text: #1a1a1c;
                    --text-muted: #5c5a5e;
                    --border: #d4d2d5;
                    --border-strong: #1a1a1c;
                    --mono-bg: #1a1a1c;
                    --mono-fg: #e8e6e8;
                    --mono-accent: oklch(0.68 0.14 340);
                    --radius: 6px;
                    --shadow-offset: 4px;
                }

                *, *::before, *::after {
                    box-sizing: border-box;
                    margin: 0;
                    padding: 0;
                }

                body {
                    font-family: 'JetBrains Mono', monospace;
                    background: var(--bg);
                    color: var(--text);
                    line-height: 1.6;
                    min-height: 100vh;
                }

                h1, h2, h3, h4 {
                    font-family: 'Space Grotesk', sans-serif;
                    font-weight: 600;
                    letter-spacing: -0.02em;
                }

                .topbar {
                    background: var(--mono-bg);
                    color: var(--mono-fg);
                    border-bottom: 2px solid var(--accent-hex);
                    padding: 12px 0;
                }
                .topbar-inner {
                    max-width: 760px;
                    margin: 0 auto;
                    padding: 0 20px;
                    display: flex;
                    align-items: center;
                    justify-content: space-between;
                    gap: 16px;
                }
                .topbar-brand {
                    font-family: 'Space Grotesk', sans-serif;
                    font-weight: 700;
                    font-size: 1.15rem;
                    color: var(--mono-fg);
                    text-decoration: none;
                    letter-spacing: -0.02em;
                }
                .topbar-brand:hover { color: var(--mono-accent); }
                .topbar-nav {
                    display: flex;
                    gap: 20px;
                    list-style: none;
                }
                .topbar-nav a {
                    font-family: 'JetBrains Mono', monospace;
                    font-size: 0.8rem;
                    color: var(--mono-fg);
                    text-decoration: none;
                    padding: 4px 10px;
                    border: 1px solid transparent;
                    border-radius: var(--radius);
                    transition: border-color 0.15s;
                }
                .topbar-nav a:hover {
                    border-color: var(--mono-accent);
                    color: var(--mono-accent);
                }

                .content {
                    max-width: 760px;
                    margin: 32px auto;
                    padding: 0 20px;
                }

                .card {
                    background: var(--surface);
                    border: 2px solid var(--border-strong);
                    border-radius: var(--radius);
                    padding: 24px;
                    box-shadow: var(--shadow-offset) var(--shadow-offset) 0 0 var(--border-strong);
                }
                .card + .card { margin-top: 20px; }

                .hero {
                    text-align: center;
                    padding: 48px 24px;
                }
                .hero h1 {
                    font-size: 2.2rem;
                    font-weight: 700;
                    margin-bottom: 12px;
                    color: var(--text);
                }
                .hero .accent-dot {
                    color: var(--accent-hex);
                }
                .hero p {
                    font-size: 0.9rem;
                    color: var(--text-muted);
                    max-width: 480px;
                    margin: 0 auto 28px;
                }
                .btn {
                    display: inline-block;
                    font-family: 'Space Grotesk', sans-serif;
                    font-weight: 600;
                    font-size: 0.9rem;
                    padding: 10px 24px;
                    border: 2px solid var(--border-strong);
                    border-radius: var(--radius);
                    background: var(--accent-hex);
                    color: #fff;
                    text-decoration: none;
                    cursor: pointer;
                    box-shadow: var(--shadow-offset) var(--shadow-offset) 0 0 var(--border-strong);
                    transition: transform 0.1s, box-shadow 0.1s;
                }
                .btn:hover {
                    transform: translate(1px, 1px);
                    box-shadow: 2px 2px 0 0 var(--border-strong);
                }
                .btn-outline {
                    background: var(--surface);
                    color: var(--text);
                }

                .book-list-header {
                    margin-bottom: 24px;
                }
                .book-list-header h1 {
                    font-size: 1.6rem;
                }
                .book-list-header p {
                    font-size: 0.8rem;
                    color: var(--text-muted);
                    margin-top: 4px;
                }
                .book-item {
                    display: flex;
                    align-items: baseline;
                    justify-content: space-between;
                    flex-wrap: wrap;
                    gap: 8px;
                }
                .book-item-title {
                    font-family: 'Space Grotesk', sans-serif;
                    font-weight: 600;
                    font-size: 1.05rem;
                }
                .book-item-title a {
                    color: var(--text);
                    text-decoration: none;
                    border-bottom: 2px solid transparent;
                    transition: border-color 0.15s;
                }
                .book-item-title a:hover {
                    border-bottom-color: var(--accent-hex);
                }
                .book-item-author {
                    font-size: 0.8rem;
                    color: var(--text-muted);
                }
                .book-item-year {
                    font-family: 'JetBrains Mono', monospace;
                    font-size: 0.75rem;
                    color: var(--text-muted);
                    background: var(--surface-alt);
                    padding: 2px 8px;
                    border: 1px solid var(--border);
                    border-radius: 4px;
                }

                .detail-header {
                    margin-bottom: 24px;
                }
                .detail-header h1 {
                    font-size: 1.8rem;
                    line-height: 1.2;
                    margin-bottom: 8px;
                }
                .detail-meta {
                    display: flex;
                    flex-wrap: wrap;
                    gap: 12px;
                    align-items: center;
                    margin-bottom: 20px;
                }
                .detail-meta span {
                    font-size: 0.8rem;
                    color: var(--text-muted);
                }
                .detail-meta .pill {
                    font-family: 'JetBrains Mono', monospace;
                    font-size: 0.75rem;
                    background: var(--surface-alt);
                    border: 1px solid var(--border);
                    border-radius: 4px;
                    padding: 3px 10px;
                }
                .detail-desc {
                    font-size: 0.9rem;
                    line-height: 1.7;
                    color: var(--text);
                }
                .back-link {
                    display: inline-flex;
                    align-items: center;
                    gap: 6px;
                    font-family: 'JetBrains Mono', monospace;
                    font-size: 0.8rem;
                    color: var(--text-muted);
                    text-decoration: none;
                    margin-top: 20px;
                    padding: 6px 0;
                    border-bottom: 2px solid transparent;
                    transition: border-color 0.15s, color 0.15s;
                }
                .back-link:hover {
                    border-bottom-color: var(--accent-hex);
                    color: var(--text);
                }

                .mono-panel {
                    background: var(--mono-bg);
                    color: var(--mono-fg);
                    border: 2px solid var(--border-strong);
                    border-radius: var(--radius);
                    padding: 16px 20px;
                    font-family: 'JetBrains Mono', monospace;
                    font-size: 0.75rem;
                    margin-top: 24px;
                }
                .mono-panel .label {
                    color: var(--mono-accent);
                    margin-bottom: 6px;
                    font-weight: 500;
                }

                .footer {
                    text-align: center;
                    padding: 32px 20px;
                    font-size: 0.7rem;
                    color: var(--text-muted);
                    border-top: 1px solid var(--border);
                    margin-top: 48px;
                }
                """)
            }
        }
    }
    body {
        header {
            classes = setOf("topbar")
            div("topbar-inner") {
                a(href = "/") {
                    classes = setOf("topbar-brand")
                    +"Book Catalog"
                }
                nav {
                    ul("topbar-nav") {
                        li { a(href = "/") { +"Home" } }
                        li { a(href = "/books") { +"Books" } }
                    }
                }
            }
        }

        div("content") {
            block()
        }

        footer("footer") {
            +"Book Catalog · Built with Kotlin & Ktor · "
            +"${seedBooks().size} books in the collection"
        }
    }
}

fun homeTemplate(): String = htmlPage {
    div("card hero") {
        p("welcome-tag") { +"Welcome to the" }
        h1 {
            +"Discover your next "
            span("accent-dot") { +"read" }
        }
        p {
            +"A curated collection of contemporary and classic fiction. "
            +"Browse the catalog and find your next favorite book."
        }
        a(href = "/books") {
            classes = setOf("btn")
            +"Browse Books →"
        }
    }
    div("mono-panel") {
        div("label") { +"> collection stats" }
        +"Books in catalog: ${seedBooks().size}"
        br()
        +"Genres: literary fiction, science fiction, speculative fiction"
        br()
        +"Authors: Le Guin, Ishiguro, Morrison, Chiang, and more"
    }
}

fun bookListTemplate(books: List<Book>): String = htmlPage {
    div("book-list-header") {
        h1 { +"All Books" }
        p { +"${books.size} titles in the collection" }
    }
    books.forEach { book ->
        div("card") {
            div("book-item") {
                div {
                    div("book-item-title") {
                        a(href = "/books/${book.id}") { +book.title }
                    }
                    div("book-item-author") { +"by ${book.author}" }
                }
                span("book-item-year") { +"${book.year}" }
            }
        }
    }
}

fun bookDetailTemplate(book: Book): String = htmlPage {
    div("card") {
        div("detail-header") {
            h1 { +book.title }
            div("detail-meta") {
                span { +"by ${book.author}" }
                span("pill") { +"${book.year}" }
            }
        }
        div("detail-desc") {
            +book.description
        }
    }
    a(href = "/books") {
        classes = setOf("back-link")
        +"← Back to all books"
    }
}

fun notFoundTemplate(id: Int?): String = htmlPage {
    div("card hero") {
        p("welcome-tag") { +"Welcome to the" }
        h1 { +"Book Not Found" }
        p {
            +"No book with id ${id ?: "unknown"} exists in the catalog."
        }
        a(href = "/books") {
            classes = setOf("btn btn-outline")
            +"View All Books"
        }
    }
}
