# TASK-0007 [PERF] - Fix Default Page Size Integer.MAX_VALUE

## Status
🟡 Medium Priority

## Description
Invalid pagination params default to Integer.MAX_VALUE, causing potential OOM.

## Location
`UserServiceImpl.java:124`

## Fix
Set reasonable default page size (e.g., 20 or 50).

## Related Issue
#15 in Code Review