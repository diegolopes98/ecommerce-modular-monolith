# ADR-0003: Minimal Hexagonal Structure

## Context

Needed to show understanding of project structure design as well as avoiding unnecessary abstractions.

## Decision

The domain in this application exists only to be exposed in some API (http, cli, mcp, etc). So I decided to have a simple
hexagonal style structure so I can export interfaces of the ports existing in the domain as well as the aggregates it holds
without having to build too many abstractions just for the sake of following a more strict design like clean architecture.

For this to work I'm assuming the command side has proper architectural patterns that validate and persist the data on the
write replica of the database.
