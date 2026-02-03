# ADR-0002: CQRS style modules

## Context

Project goal was to build item details endpoint and add as many non-functional requirements as made sense without
overengineering.

## Decision

Decided to adopt a CQRS style to show understanding about separation of concerns in terms of read and write. Even though
this project doesn't have a command side, I decided to build the query side as I would do if some day I needed to have an API
with separated modules with specific design for each.
