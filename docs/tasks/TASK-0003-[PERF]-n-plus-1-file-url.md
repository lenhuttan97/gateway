# TASK-0003 [PERF] - Fix N+1 Query in File URLs

## Status
🟡 Medium Priority

## Description
Loop calls `nextcloudService.getFileUrl()` per file in `UserServiceImpl.retrieves()`.

## Location
`UserServiceImpl.java:188-210`

## Fix
Batch the external Nextcloud API calls instead of calling in loop.

## Related Issue
#7 in Code Review