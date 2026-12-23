# Java-Day-95-Concurrent-Web-Crawler
# Java Day 95 – Concurrent Web Crawler Simulator

## Description
A Java-based educational web crawler simulator that explores a website graph using multiple worker threads.

## Features
- Starts crawling from a seed URL.
- Discovers links between websites.
- Uses multiple worker threads.
- Prevents duplicate URL processing.
- Uses a queue to manage pending websites.
- Displays all visited websites.

## Technologies
- Java
- ExecutorService
- Callable
- Future
- Queue
- LinkedHashSet

## Compile
```bash
javac Main.java
```

## Run
```bash
java Main
```

## Learning Outcomes
Practiced concurrent execution, task scheduling, queues, collections, and graph traversal.

## Note
The project uses a predefined website graph to simulate crawling. It does not make real HTTP requests.
