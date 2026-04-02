# BUG-0004 [SEC] - Inverted Token Expiration Logic

## Status
🔴 Critical

## Description
`isTokenExpired()` returns true when token is VALID (not expired), causing inverted logic in `validateToken()`.

## Location
`JwtUtil.java:51`

## Code
```java
return expiration.after(new Date()); // returns true when NOT expired
```

## Fix
Rename to `isTokenValid()` or invert the logic: `return expiration.before(new Date())`.

## Related Issue
#4 in Code Review