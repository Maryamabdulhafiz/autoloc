# Spring Security Documentation

## Authentication
HTTP Basic authentication with two in-memory users.
Student has the USER role.
Admin has the ADMIN role.
Passwords are encoded using BCrypt.

## Authorization
Public endpoints allow anonymous access.
Protected endpoints require USER or ADMIN roles.
Admin endpoints require the ADMIN role.

## Test Results
Public: 200 - PASS
Anonymous: 401 - PASS
Student: 200 - PASS
Student accessing admin: 403 - PASS
Admin: 200 - PASS

All five curl verification tests passed.

## Production Considerations
In production, users should be stored in a database
with securely hashed passwords and assigned roles.
