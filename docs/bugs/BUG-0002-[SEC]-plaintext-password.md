# BUG-0002 [SEC] - Plaintext Password on Admin Create

## Status
🔴 Critical

## Description
Admin-created users store plaintext passwords without hashing.

## Location
`UserServiceImpl.java:70`

## Code
```java
.password(cmd.getPassword())  // stored as-is!
```

## Fix
Use `passwordEncoder.encode(cmd.getPassword())` on user creation.

## Related Issue
#2 in Code Review