# Installation Guide

## Prerequisites

- **JDK 21** (Temurin/OpenJDK recommended)
- Internet access for Gradle dependency resolution

## Step-by-step

### 1. Install dependencies and build

```bash
cd book-catalog
./gradlew build
```

This compiles the Kotlin source, runs tests, and assembles the application. The first build downloads Gradle and all dependencies.

### 2. Run the server

```bash
./gradlew run
```

The server binds `0.0.0.0:8080` by default. Set the `PORT` environment variable to change the port:

```bash
PORT=3000 ./gradlew run
```

### 3. Verify

Open a browser or use `curl`:

```bash
curl http://localhost:8080/          # Home page
curl http://localhost:8080/books      # Books list
curl http://localhost:8080/books/1    # Book detail
```

### One-command install

```bash
./install.sh
```

Runs build + starts the server in one step.
