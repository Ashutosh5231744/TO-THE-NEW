
Java Learning Summary (Till Operators)

Today I learned the basics of Java and completed the initial setup.

1. JDK, JRE and JVM
JDK (Java Development Kit) is used to develop Java applications.
JRE (Java Runtime Environment) is used to run Java applications.
JVM (Java Virtual Machine) executes Java bytecode.
2. Java Installation and Setup
Installed JDK successfully.
Verified installation using:
java -version
javac -version
Installed Java extensions in VS Code.
3. First Java Program
public class Hello2 {
    public static void main(String[] args) {
        System.out.println("Hello Ashutosh");
    }
}
4. Variables

Variables are used to store data.

Example:

int age = 22;
String name = "Ashutosh";
5. Data Types
Integer
int age = 22;
Decimal
double salary = 25000.50;
Character
char grade = 'A';
Boolean
boolean isPlaced = true;
String
String name = "Ashutosh";
6. Operators
Arithmetic Operators

Used for mathematical calculations.

int a = 10;
int b = 5;

System.out.println(a + b); // 15
System.out.println(a - b); // 5
System.out.println(a * b); // 50
System.out.println(a / b); // 2
System.out.println(a % b); // 0
Relational Operators

Used for comparison.

a > b
a < b
a >= b
a <= b
a == b
a != b
Logical Operators
&&   // AND
||   // OR
!    // NOT

Example:

boolean result = (10 > 5) && (20 > 10);
System.out.println(result);
Assignment Operators
int x = 10;

x += 5;
x -= 5;
x *= 2;
x /= 2;
Key Learnings
Java program starts from the main() method.
System.out.println() is used to print output.
Variables store data.
Data types define the type of data.
Operators perform calculations, comparisons, and logical operations.

# Java Conditional Statements - Short Notes

## What is a Conditional Statement?

Conditional statements are used to make decisions in a program.

Example:

* Agar age 18 se zyada hai → Vote kar sakta hai.
* Agar marks 40 se kam hain → Fail.

---

## 1. if Statement

Jab sirf ek condition check karni ho.

```java
int age = 20;

if(age >= 18){
    System.out.println("Eligible for voting");
}
```

Output:

```
Eligible for voting
```

---

## 2. if-else Statement

Jab condition true aur false dono cases handle karne ho.

```java
int a = 22;
int b = 33;

if(a > b){
    System.out.println("True");
}
else{
    System.out.println("False");
}
```

Output:

```
False
```

---

## 3. if-else-if Ladder

Jab multiple conditions check karni ho.

```java
int marks = 75;

if(marks >= 90){
    System.out.println("Grade A");
}
else if(marks >= 80){
    System.out.println("Grade B");
}
else if(marks >= 70){
    System.out.println("Grade C");
}
else{
    System.out.println("Fail");
}
```

Output:

```
Grade C
```

---

## 4. Nested if

Ek if ke andar doosra if.

```java
int age = 20;
boolean hasLicense = true;

if(age >= 18){
    if(hasLicense){
        System.out.println("Can Drive");
    }
}
```

---

## 5. Switch Statement

Jab fixed values compare karni ho.

```java
int day = 2;

switch(day){
    case 1:
        System.out.println("Monday");
        break;

    case 2:
        System.out.println("Tuesday");
        break;

    default:
        System.out.println("Invalid Day");
}
```

Output:

```
Tuesday
```

---

## break Keyword

`break` switch ko stop kar deta hai.

```java
case 1:
    System.out.println("Monday");
    break;
```

---

## Important Operators Used in Conditions

### Relational Operators

```java
>
<
>=
<=
==
!=
```

Example:

```java
if(a > b)
```

### Logical Operators

```java
&&   // AND
||   // OR
!    // NOT
```

Example:

```java
if(age >= 18 && age <= 60)
```

---

## Interview One-Liners

* `if` → Single condition check karta hai.
* `if-else` → True aur False dono handle karta hai.
* `if-else-if ladder` → Multiple conditions check karta hai.
* `switch` → Fixed values ke basis par decision leta hai.
* `break` → Switch ko stop karta hai.
