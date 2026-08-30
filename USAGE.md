# Usage Guide

## Browsing the Catalog

### Home Page (`/`)

The landing page welcomes you to the Book Catalog and provides a prominent "Browse Books" button. A monospace stats panel shows collection metadata.

### Books List (`/books`)

Displays all 10 seeded books as cards. Each card shows:

- **Title** (linked to the detail page)
- **Author**
- **Publication year** (in a monospace pill)

Click any title to view full details.

### Book Detail (`/books/{id}`)

Shows complete information for a single book:

- Title
- Author
- Publication year
- Full description (2–3 sentence summary)

A "Back to all books" link returns to the list.

### Not Found

Requesting `/books/999` (a non-existent id) returns a 404 page with a link back to the book list.

## Seed Data

The catalog includes 10 books by authors including Ursula K. Le Guin, Kazuo Ishiguro, Toni Morrison, Ted Chiang, Susanna Clarke, Olga Tokarczuk, Richard Powers, and Sayaka Murata.

## Development

```bash
# Compile only
./gradlew compileKotlin

# Run tests
./gradlew test

# Clean and rebuild
./gradlew clean build
```
