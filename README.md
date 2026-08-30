# Book Catalog Web App — complete Kotlin/Ktor book software library example app

Need a self-hosted software library? **Book Catalog Web App** is the open-source answer: a Kotlin/Ktor project you can clone, run, and own. A minimal but real Book Catalog web application built in Kotlin with Ktor, serving server-rendered HTML pages using kotlinx.html. Every Book Catalog Web App line of code is here — no stripped demo, no paywalled features. Apache-2.0-licensed; [remix Book Catalog Web App on cenius.ai](https://cenius.ai/marketplace/p/book-catalog-web-app-2?ref=gh&utm_campaign=book-catalog-web-app-kotlin) for a bespoke custom version.


[![License: Apache 2.0](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](LICENSE) ![Stack](https://img.shields.io/badge/Stack-Kotlin%2FKtor-3b82f6) [![Built with cenius.ai](https://img.shields.io/badge/Built%20with-cenius.ai-8b5cf6)](https://cenius.ai)

[![Open in cenius.ai](https://img.shields.io/badge/▶%20Open%20%26%20edit%20in-cenius.ai-8b5cf6?style=for-the-badge)](https://cenius.ai/marketplace/p/book-catalog-web-app-2?ref=gh&utm_campaign=book-catalog-web-app-kotlin)

> **▶ [Open & edit in cenius.ai](https://cenius.ai/marketplace/p/book-catalog-web-app-2?ref=gh&utm_campaign=book-catalog-web-app-kotlin)** — one click to an editable workspace: describe changes in plain English, get an instant preview, one-click deploy and host. Modifications made on the platform come with full rebrand & relicense rights.

_Local clone? See [Quick start](#quick-start) below. cenius.ai is the zero-setup path._

## Demo

![Book Catalog Web App demo — book software library built with Kotlin/Ktor](.github/media/hero.gif)

▶ **[Watch the full demo video](https://cenius.ai/marketplace/p/book-catalog-web-app-2?ref=gh&utm_campaign=book-catalog-web-app-kotlin)** — the complete walkthrough, playing on the project's cenius.ai page · [MP4 file](.github/media/demo.mp4)

## Screenshots

<img src=".github/media/shot-1.png" width="32%" alt="Book Catalog Web App software library screenshot 1"/> <img src=".github/media/shot-2.png" width="32%" alt="Book Catalog Web App software library screenshot 2"/> <img src=".github/media/shot-3.png" width="32%" alt="Book Catalog Web App software library screenshot 3"/>

## Quick start

```bash
./install.sh   # installs dependencies + seeds demo data
```

See [`INSTALL.md`](INSTALL.md) for full setup and usage instructions.

## Usage guide

### Browsing the Catalog

#### Home Page (`/`)

The landing page welcomes you to the Book Catalog and provides a prominent "Browse Books" button. A monospace stats panel shows collection metadata.

#### Books List (`/books`)

Displays all 10 seeded books as cards. Each card shows:

- **Title** (linked to the detail page)
- **Author**
- **Publication year** (in a monospace pill)

Click any title to view full details.

#### Book Detail (`/books/{id}`)

Shows complete information for a single book:

- Title
- Author
- Publication year
- Full description (2–3 sentence summary)

A "Back to all books" link returns to the list.

#### Not Found

Requesting `/books/999` (a non-existent id) returns a 404 page with a link back to the book list.

### Seed Data

The catalog includes 10 books by authors including Ursula K. Le Guin, Kazuo Ishiguro, Toni Morrison, Ted Chiang, Susanna Clarke, Olga Tokarczuk, Richard Powers, and Sayaka Murata.

### Development

```bash
## Compile only
./gradlew compileKotlin

## Run tests
./gradlew test

## Clean and rebuild
./gradlew clean build
```

_Full guide: [`USAGE.md`](USAGE.md)_

## Features

- Home page
- Books List page
- Book Detail page

## Architecture

A self-contained Kotlin/Ktor project (30 files): top-level directories include `gradle/`, `src/`. Dependency management and data seeding are both handled by `./install.sh` — run it once, then start the server. Full setup details: [`INSTALL.md`](INSTALL.md).

## FAQ

### What does it take to self-host Book Catalog Web App?

Everything you need ships in this repo: clone it, run `./install.sh` to install dependencies and seed demo data, then follow [`INSTALL.md`](INSTALL.md) to start it. No external services required.

### Is white-labeling Book Catalog Web App allowed?

Yes. The MIT license lets you remove the original branding and ship under your own name. For a guided approach, [remix it on cenius.ai](https://cenius.ai/marketplace/p/book-catalog-web-app-2?ref=gh&utm_campaign=book-catalog-web-app-kotlin): you get a fresh build with full rebrand and relicense rights.

### Can I use Book Catalog Web App in a commercial project?

Yes. The code is Apache-2.0-licensed — use it, modify it, and ship it commercially. See [LICENSE](LICENSE).

### How is Book Catalog Web App built technically?

The app is built with Kotlin/Ktor. What you see in this repo is the full production source, demo data included. Highlights include book Detail page.

### Can I change Book Catalog Web App without writing code?

[cenius.ai](https://cenius.ai/marketplace/p/book-catalog-web-app-2?ref=gh&utm_campaign=book-catalog-web-app-kotlin) handles the implementation. Tell it what you want in everyday words, pick up the updated build. No coding needed.

## License & rebranding

Released under the [Apache License 2.0](LICENSE) (© 2026 Cenius AI) — free for personal and commercial use. The Cenius name/logo are trademarks (see NOTICE).

**Need a customized version?** [Remix this app on cenius.ai](https://cenius.ai/marketplace/p/book-catalog-web-app-2?ref=gh&utm_campaign=book-catalog-web-app-kotlin) — modifications made on the platform come with **full rebrand & relicense rights** over your derivative.

## Built with cenius.ai

This entire application — code, design, seeded demo data — was generated on **[cenius.ai](https://cenius.ai)** from a plain-English description.

- 🚀 [Build your own app on cenius.ai](https://cenius.ai)
- 🎛️ [Remix Book Catalog Web App on the marketplace](https://cenius.ai/marketplace/p/book-catalog-web-app-2?ref=gh&utm_campaign=book-catalog-web-app-kotlin) — open it in a workspace, prompt for changes, and ship your own version.

More open-source apps: [the Cenius-ai catalog](https://github.com/Cenius-ai) · [showcase index](https://github.com/Cenius-ai/showcase)
