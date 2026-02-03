# ADR-0004: Dropping In-Memory Database In Favor of PostgreSQL

## Context

The idea was to keep data layer simple and self-container but I was having trouble designing dynamically data in columns
using H2. Also having experience with PostgreSQL.

## Decision

I decided to go for PostgreSQL and provide a compose file to build it on dev because I wanted to have dynamic attributes 
to variations and designing it without JSON would be too time consuming.

Also I've tried to use H2 in dev and PostgreSQL in prod but ran into problems with integration tests while doing it. 
