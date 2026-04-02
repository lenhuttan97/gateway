# TASK-0002 [CORE] - Extract Duplicated Authorization Logic

## Status
🟠 High Priority

## Description
Admin-or-self authorization check repeated 5 times in UserController.

## Location
`UserController.java:55-57, 95-97, 111-113, 122-124, 133-135`

## Fix
Extract to a reusable method or use `@PreAuthorize("hasRole('ADMIN') or #userId == authentication.principal.id")`

## Related Issue
#6 in Code Review