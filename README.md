# SecureVault – Password Security Toolkit (Java)

A command-line Java application that helps users create and check secure passwords.

## Features
- **Password strength checker** – scores a password out of 100 (Weak / Medium / Strong) and gives suggestions to improve it
- **Common password detection** – warns if the password is a well-known weak one (e.g. `123456`, `password`)
- **Secure password generator** – creates random passwords using `SecureRandom`, always including uppercase, lowercase, digits and special characters
- **SHA-256 hashing** – shows how passwords are stored securely as hashes instead of plain text

## Concepts used
- Object-Oriented Programming (classes, encapsulation, separation of responsibilities)
- Strings, loops, conditions and `switch`
- Collections (`List`, `Set`)
- Exception handling
- Java security APIs (`SecureRandom`, `MessageDigest`)

## How to run
```bash
javac SecureVault.java
java SecureVault
```

## Sample output
```
===== SecureVault - Password Security Toolkit =====
1. Check password strength
2. Generate a strong password
3. Hash a password (SHA-256)
4. Exit
Choose an option: 1
Enter password: hello123
Score : 50/100
Level : MEDIUM
Suggestions:
 - Add an uppercase letter.
 - Add a special character like @, # or !.
```

## Author
Sri Chethana K – B.Tech CSE (Cybersecurity), CVR College of Engineering
