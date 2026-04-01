# TASK-0001 [CORE] - Fix Blocking JPA in Reactive Chain

## Status
🟠 High Priority

## Description
All service methods use blocking JPA calls inside reactive chain (Mono.just().publishOn(Schedulers.boundedElastic())), defeating the purpose of WebFlux.

## Location
All service classes (UserServiceImpl, AuthenticationServiceImpl, etc.)

## Fix Options
1. Use R2DBC for truly reactive DB access, OR
2. Use `Mono.fromCallable()` with proper scheduler for blocking calls

## Related Issue
#5 in Code Review