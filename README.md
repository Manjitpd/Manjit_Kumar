# Java Solutions for Programming Problems

## Repository Information
- **Project Name**: Java Programming Solutions
- **Name**: [Your Full Name]         
- **Programming Language**: Java 
- **IDE/Compiler**: Requires Java 8 or above

## Problem Descriptions and Solutions

### Problem 1: Calculator Class
**Description**: Create a calculator that performs basic arithmetic operations (Addition, Subtraction, Multiplication, Division) using a class.

**Solution**: 
- `Problem1.java` contains a `Calculator` class that takes two double values and an operation type
- Supports multiple operation name formats (full names, short names, symbols)
- Includes error handling for division by zero and invalid operations

### Problem 2: Odd Number Series (Type 1)
**Description**: Generate a series of odd numbers based on input integer `a`

**Solution**: 
- `Problem2.java` generates the first `a` odd numbers
- Pattern: For input `a`, output is `1, 3, 5, ..., (2a-1)`

### Problem 3: Odd Number Series (Type 2)
**Description**: Generate odd numbers with a different pattern based on input

**Solution**: 
- `Problem3.java` generates odd numbers up to the largest odd number ≤ input
- For odd input: generates all odd numbers up to input
- For even input: generates all odd numbers up to (input - 1)

### Problem 4: Multiple Count Dictionary
**Description**: Count how many numbers in an array are multiples of 1-9

**Solution**: 
- `Problem4.java` takes an integer array and returns a dictionary with counts
- Efficiently checks each number against all divisors 1-9

## How to Run
1. Compile all Java files:
   ```bash
   javac Problem-1.java Problem-2.java Problem-3.java Problem-4.java