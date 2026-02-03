# ADR-0005: Caffeine Cache for Database Queries

## Context

With the query modules performing read operations on the database for items and sellers, repeated requests for the same 
could cause data load on application instance. Since item details and seller information don't change frequently, caching
these responses would significantly reduce database round trips and improve response times.

## Decision

I decided to implement Caffeine as the in-memory cache provider for Spring Cache abstraction. Caffeine uses a Window 
TinyLFU eviction algorithm that considers both frequency and recency of access, which is more sophisticated than 
traditional LRU or LFU approaches.
Didn't go for centralized cache because I was running out of time for this assessment and didn't want to debug possible 
errors with container compose setup.