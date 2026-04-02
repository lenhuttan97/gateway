# TASK-0006 [CORE] - Global Exception Handler Enhancement

## Status
🟡 Medium Priority

## Description
Missing generic handler for Exception.class and MethodArgumentNotValidException. Unhandled exceptions return raw 500 with stack trace.

## Location
`GlobalExceptionHandler.java`

## Fix
Add handlers for Exception.class and MethodArgumentNotValidException.

## Related Issue
#14 in Code Review