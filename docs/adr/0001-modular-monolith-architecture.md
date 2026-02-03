# ADR-0001: Modular Monolith Architecture

## Context

I needed to create domain for items and also every item detail that may make sense to expose to a hypothetical frontend.
When deciding which were the ones that would make more sense to add to the project, I encountered seller details that do
not make too much sense to live inside a catalog module alongside item specific data.

## Decision

In order not to have more than one deployable but also be ready for microservices architecture later, I decided to follow
a modular monolith approach when building this project. Since I was already going with Spring I researched for solutions
in the ecosystem and found out about Spring Modulith that was exactly what I wanted. It keeps package management simple but
enforces strict constraints in terms of dependencies.
