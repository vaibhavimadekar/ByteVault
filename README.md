# ByteVault

> A Redis-inspired in-memory cache built with **Java 21** and **Spring Boot 3** that demonstrates core caching concepts, data structures, concurrency, and clean backend architecture.

---

## Overview

ByteVault is a backend-only project designed to understand how an in-memory cache like Redis works internally. It focuses on implementing the core concepts of caching rather than replicating every Redis feature.

The project demonstrates:

- Efficient in-memory storage
- O(1) LRU cache eviction
- Time-To-Live (TTL) expiration
- Background cleanup of expired entries
- Thread-safe cache operations
- RESTful API design
- Unit testing with JUnit 5

---

## Features

### In-Memory Key-Value Store

Supports:

- SET
- GET
- DELETE
- EXISTS
- CLEAR
- SIZE

Uses **HashMap** for constant-time lookups.

---

### LRU (Least Recently Used) Eviction

When the cache reaches its configured capacity, the least recently used item is automatically removed.

Data Structures Used:

- HashMap
- Custom Doubly Linked List

Complexity:

| Operation | Complexity |
|-----------|-----------:|
| GET | O(1) |
| SET | O(1) |
| DELETE | O(1) |

---

### TTL (Time-To-Live)

Supports automatic expiration of cache entries.

Example:

```text
SET otp 123456 EX 300
```

Implemented using:

- Expiration timestamps
- Lazy expiration
- Background cleanup using ScheduledExecutorService

---

### Thread Safety

Supports concurrent access from multiple clients using:

- ConcurrentHashMap
- ReentrantReadWriteLock

This prevents race conditions while maintaining good performance.

---

## Tech Stack

- Java 21
- Spring Boot 3
- Maven
- Spring Web
- Lombok
- JUnit 5
- Swagger / OpenAPI

---

# Project Structure

```
src
├── main
│   ├── java
│   │   └── com.bytevault.bytevault
│   │       ├── cache
│   │       ├── config
│   │       ├── controller
│   │       ├── datastructures
│   │       ├── dto
│   │       ├── exception
│   │       ├── model
│   │       ├── scheduler
│   │       └── service
│   └── resources
│       └── application.yml
│
└── test
    └── java
        └── cache
```

---

# Architecture

```
                Client

                   │

                   ▼

          CacheController

                   │

                   ▼

           CacheService

                   │

                   ▼

          LRUCacheEngine

                   │

      ┌────────────┴────────────┐

      ▼                         ▼

ConcurrentHashMap      DoublyLinkedList

      │                         │

      └────────────┬────────────┘

                   ▼

              CacheEntry
```

---

# REST APIs

## Store Value

```
POST /cache
```

Example Request

```json
{
    "key": "name",
    "value": "Vaibhavi",
    "ttlSeconds": 60
}
```

---

## Get Value

```
GET /cache/{key}
```

---

## Delete Value

```
DELETE /cache/{key}
```

---

## Exists

```
GET /cache/exists/{key}
```

---

## Cache Size

```
GET /cache/size
```

---

## Clear Cache

```
DELETE /cache
```

---

# Time Complexity

| Operation | Complexity |
|-----------|-----------:|
| GET | O(1) |
| SET | O(1) |
| DELETE | O(1) |
| EXISTS | O(1) |
| SIZE | O(1) |
| CLEAR | O(n) |
| LRU Eviction | O(1) |
| TTL Cleanup | O(n) |

---

# Data Structures Used

## HashMap

Used for constant-time access to cache entries.

Average Complexity:

- Insert → O(1)
- Search → O(1)
- Delete → O(1)

Worst Case:

- O(n)

---

## Doubly Linked List

Used to maintain the order of recently accessed cache entries.

Supports:

- Move node to front
- Remove last node
- Delete arbitrary node

All operations are O(1).

---

# Thread Safety

The cache supports concurrent access using:

- ConcurrentHashMap
- ReentrantReadWriteLock

The write lock protects modifications to the custom Doubly Linked List while allowing safe cache updates.

---

# Testing

Implemented using **JUnit 5**.

Covered scenarios include:

- Store Value
- Retrieve Value
- Delete Value
- Exists
- Clear Cache
- Cache Size
- LRU Eviction
- Recently Accessed Key Promotion
- TTL Expiration
- Background Cleanup

Total Unit Tests: **10**

---

# Design Decisions

### Why HashMap?

HashMap provides average O(1) lookup, insertion, and deletion, making it ideal for an in-memory cache.

---

### Why HashMap Alone Is Not Enough?

HashMap cannot maintain usage order.

To support efficient LRU eviction, a custom Doubly Linked List is used alongside the HashMap.

---

### Why Doubly Linked List?

It allows:

- Moving a node to the front
- Removing the least recently used node
- Deleting arbitrary nodes

All in O(1).

---

### Why ConcurrentHashMap?

Multiple requests may access the cache simultaneously.

ConcurrentHashMap provides thread-safe access with better scalability than synchronizing the entire map.

---

### Why ReentrantReadWriteLock?

The custom Doubly Linked List is not thread-safe.

A ReadWriteLock ensures safe concurrent modifications while maintaining consistency.

---

### Why Lazy Expiration?

Expired entries are removed only when accessed, reducing unnecessary work.

---

### Why Background Cleanup?

Some expired entries may never be accessed again.

A scheduled cleanup task periodically removes expired entries to prevent memory from being occupied unnecessarily.

---

# How to Run

Clone the repository

```bash
git clone https://github.com/<your-username>/ByteVault.git
```

Navigate to the project

```bash
cd ByteVault
```

Run the application

```bash
mvn spring-boot:run
```

Swagger UI

```
http://localhost:8080/swagger-ui.html
```

---

# Future Improvements

Possible enhancements include:

- Persistent storage
- Distributed caching
- Cache statistics
- LFU eviction policy
- Cache serialization
- Replication
- Metrics dashboard

---

# Learning Outcomes

This project demonstrates practical experience with:

- Spring Boot
- REST APIs
- HashMap
- Doubly Linked List
- LRU Cache Algorithm
- TTL Expiration
- Java Concurrency
- Thread Safety
- Scheduled Tasks
- Unit Testing
- Clean Architecture
- SOLID Principles

---

# Author

**Vaibhavi Madekar**

Backend Developer | Java | Spring Boot | DSA

---
