# BUG-0001 [SEC] - Password Exposed via API

## Status
🔴 Critical

## Description
Endpoint `getPassword()` returns plaintext password in API response.

## Location
`UserServiceImpl.java:225`

## Code
```java
.password(passwordEncoder.decode(user.getPassword()))
```

## Fix
Remove this endpoint entirely. Never expose passwords via API.

## Related Issue
#1 in Code Review