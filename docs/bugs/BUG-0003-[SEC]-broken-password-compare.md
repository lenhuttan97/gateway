# BUG-0003 [SEC] - Broken Password Comparison

## Status
🔴 Critical

## Description
Password comparison uses `encode().equals()` which never matches due to salt generation.

## Location
`AuthenticationServiceImpl.java:43`

## Code
```java
if (!passwordEncoder.encode(request.getPassword()).equals(user.getPassword()))
```

## Fix
Use `passwordEncoder.matches(rawPassword, encodedPassword)` instead.

## Related Issue
#3 in Code Review