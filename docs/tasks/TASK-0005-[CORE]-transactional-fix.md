# TASK-0005 [CORE] - Add @Transactional to Multi-Save Operations

## Status
🟡 Medium Priority

## Description
Two separate save() calls without @Transactional annotation can lead to data inconsistency.

## Location
`UserServiceImpl.java:103-104`

## Fix
Add @Transactional annotation to method.

## Related Issue
#13 in Code Review