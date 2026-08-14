# 🛡️ Java Security Log Analyzer

A Java-based cybersecurity tool that analyzes security log files, detects failed login attempts, identifies suspicious IP addresses, and assigns risk levels based on the number of failed attempts.

## 📌 Overview

Security logs contain valuable information about authentication activity and potential attacks.

This project analyzes login events from a log file and identifies repeated failed login attempts. It then calculates a risk level for each IP address.

The project is designed for educational and defensive cybersecurity purposes.

## ✨ Features

- Analyze security log files
- Detect failed login attempts
- Identify source IP addresses
- Count failed login attempts
- Assign risk levels
- Detect potentially suspicious activity
- Generate a console-based security report
- Handle missing or unreadable log files

## 🛠️ Technologies

- Java
- Object-Oriented Programming
- File Handling
- BufferedReader
- HashMap
- Enum
- Exception Handling

## 📂 Project Structure

```text
java-security-log-analyzer/
│
├── src/
│   ├── Main.java
│   ├── LogAnalyzer.java
│   ├── SecurityEvent.java
│   └── RiskLevel.java
│
├── logs/
│   └── security.log
│
├── README.md
└── .gitignore
