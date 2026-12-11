# Week 01: Java Basics

First week of Java. The goal was to get comfortable with writing, compiling, and running small programs, and to learn the core building blocks: printing, variables, data types, casting, operators, the `Math` class, and reading user input.

## 🎯 Topics Covered

- Printing to the console with `System.out.println` and `System.out.print`
- Escape sequences (`\n`, `\"`, `\\`)
- Variables and primitive types (`int`, `long`, `double`, `char`) and `String`
- Reassigning variables
- Type casting and converting strings to numbers with `Integer.parseInt`
- Integer vs. floating-point division
- Increment and decrement operators
- `Math` methods (`pow`, `sqrt`, `floor`, `ceil`, `abs`, `round`)
- Reading input with `Scanner`

## 📝 Tasks

| File | What it practices | Output |
|------|-------------------|--------|
| [`HelloWorld.java`](./HelloWorld.java) | First program, printing a message | `Hello,Java` |
| [`Task1.java`](./Task1.java) | Multiple print statements | `A` then `B` on separate lines |
| [`Task2.java`](./Task2.java) | Escape sequences: newline, quotes, backslash | `Line1` / `Line 2` / `Name,Hafiz Obaid ur Rehman Ahmad` / `She said "hi"` / `Path: C:\temp` |
| [`Task3.java`](./Task3.java) | `double` and `String` variables | `30.0` / `Hafiz Obaid ur Rehman Ahmad` |
| [`Task4.java`](./Task4.java) | `int` variables and reassignment | `10` / `12` / `13` |
| [`Task5.java`](./Task5.java) | `long` and `char` | `300001` / `c` |
| [`Task6.java`](./Task6.java) | Updating a variable (`max = max + 1`), `char` | `107` / `A` |
| [`Task7.java`](./Task7.java) | Casting `double` to `int`, `Integer.parseInt`, adding parsed values | `3` / `7` / `12` / `13` / `25` |
| [`Task8.java`](./Task8.java) | `Math.pow`, integer vs. decimal division | `1024.0` / `3` / `3.5` |
| [`Task9.java`](./Task9.java) | `Math.sqrt`, `floor`, `ceil`, `abs`, `round` | `4.0` / `3.0` / `4.0` / `5` / `4` |
| [`Task10.java`](./Task10.java) | Increment (`++`) and decrement (`--`) | `10` |
| [`Task11.java`](./Task11.java) | Reading name and age with `Scanner` | Prompts for input, then prints a greeting |

## ▶️ How to Run

From this folder:

```bash
javac Task1.java
java Task1
```

Swap `Task1` for any other file name (without `.java`).

`Task11` waits for keyboard input, so type your name and press Enter, then type your age and press Enter.

## 💡 Key Takeaways

- `7 / 2` gives `3` because both operands are integers, while `7.0 / 2` gives `3.5`.
- Casting `(int) 3.99` truncates to `3`; it does not round.
- `Math.round(3.5)` gives `4`, while `Math.floor` and `Math.ceil` return `double` values.
- The file name must match the public class name.

## 🛠️ Note on `main`

Most files here use `static void main(String[] args)` without `public`. This runs on **JDK 25+**. On an older JDK, use the classic form:

```java
public static void main(String[] args)
```

`Task9` and `Task11` already use the classic form and work on any version.

---

⬅️ [Back to the main repo](../README.md)
