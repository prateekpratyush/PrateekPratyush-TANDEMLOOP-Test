## Full Stack Developer Screening test for Tandemloop - Prateek Pratyush

This repository contains solutions for the screening test as part of the recruitment process at TANDEMLOOP.

---

## Language Used

Java

All problems are implemented using standard Java with basic syntax and logic, suitable for a beginner-level screening round.

---

##  Repository Structure

```
Project Name: Prateek Pratyush

├── Problem-1.java      // Calculator using class
├── Problem-2.java      // Generate series: 1, 3, 5, 7, ...
├── Problem-3.java      // Generate alternate series based on input
├── Problem-4.java      // Count divisibility using HashMap
└── README.md           // This file
```

---

##  Problem Descriptions and Approaches

###  Problem-1: Basic Calculator using Class
- **Input**: Two `double` values `a` and `b`, and an operation type (`"add"`, `"subtract"`, `"multiply"`, `"divide"`).
- **Approach**: A class with a method that uses a `switch-case` to perform the requested arithmetic operation.

---

###  Problem-2: Generate Series `1, 3, 5, 7, ...` up to n terms
- **Input**: Integer `a`
- **Output**: First `a` odd numbers
- **Approach**: Loop from `1`, generate and print `a` odd numbers using `2 * i + 1` formula.

---

###  Problem-3: Conditional Odd Number Series Based on Value of `a`
- **Input**: Integer `a`
- **Output**: Odd number series up to `(a-1)/2` terms
- **Approach**: If `a` is odd, print `(a)` odd numbers; if `a` is even, print `a - 1` odd numbers.

---

###  Problem-4: Count of Multiples in a List Using HashMap
- **Input**: Integer list – `[1, 2, 8, 9, 12, 46, 76, 82, 15, 20, 30]`
- **Output**: Map of `{divisor: count}` for divisors from 1 to 9
- **Approach**:
  - Initialize `HashMap<Integer, Integer>` for keys 1 to 9 with 0 values.
  - Loop through the list and check divisibility for each number with 1 to 9.
  - If divisible, increment the corresponding count in the map.

---

## How to Run the Code

1. Open terminal or command prompt.
2. Navigate to the folder where `.java` files are saved.
3. Compile and run each file using:

```bash
javac Problem-1.java
java Problem1

javac Problem-2.java
java Problem2

... and so on for each file.
```

##  Author

**Prateek Pratyush**  
Email: [prateekpratyush2002@gmail.com](mailto:prateekpratyush2002@gmail.com)  
GitHub: [https://github.com/prateekpratyush](https://github.com/prateekpratyush)


---

 No external help or libraries were used as per the test guidelines.
