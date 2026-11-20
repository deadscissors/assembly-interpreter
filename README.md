# Assembly Code Interpreter

## 1. Technical Details

- **Language:** Java
- **Build Tool:** Apache Maven
- **Version Control:** Git and GitHub

## 2. Project Structure

```text
assembly-interpreter/
│
├── src/
│   ├── main/
│   │   └── java/
│   │       ├── com.assembly/
│   │       │   └── Main.java
│   │       │
│   │       ├── com.assembly.core/
│   │       │   ├── Interpreter.java
│   │       │   ├── Parser.java
│   │       │   └── ProgramState.java
│   │       │
│   │       ├── com.assembly.exceptions/
│   │       │   ├── DivisionByZeroException.java
│   │       │   ├── FileNotFoundException.java
│   │       │   ├── InvalidMemoryAddressException.java
│   │       │   ├── InvalidRegisterNameException.java
│   │       │   ├── MissingHaltException.java
│   │       │   └── UnknownOpcodeException.java
│   │       │
│   │       └── com.assembly.instructions/
│   │           ├── ArithmeticInstructions.java
│   │           ├── BitwiseInstructions.java
│   │           ├── ComparisonInstructions.java
│   │           ├── JumpInstructions.java
│   │           ├── MemoryInstructions.java
│   │           └── OutputInstructions.java
│   │
│   └── test/
│       └── java/
│
├── .github/
├── resources/
├── .gitignore
├── README.md
└── pom.xml
```

## 3. Package Responsibilities

### Main

**Main.java**

The entry point of the application.

Responsible for starting the interpreter and coordinating the initial execution process.

### Core

Contains the central execution logic, parsing functionality, and the simulated computer state.

| Class | Responsibility |
|---|---|
| Interpreter | Controls the execution of the assembly program and the fetch-decode-execute cycle. |
| Parser | Reads and processes the assembly source file, parses instructions, identifies labels, and resolves their corresponding instruction positions. |
| ProgramState | Stores the current state of the simulated computer, including the parsed instructions and label mappings. |

`ProgramState` stores the current state of the simulated computer and the loaded assembly program.

It contains the following variables:

| Variable | Type | Description |
|---|---|---|
| `registers` | `int[8]` | Represents the eight general-purpose registers (R0–R7). Each register stores an integer value that instructions can read from or write to. |
| `memory` | `int[256]` | Represents the computer's RAM, consisting of 256 memory locations with addresses ranging from 0 to 255. Each location stores an integer value. |
| `programCounter` | `int` | Stores the index of the next instruction to be executed. It is updated as the interpreter moves through the program or performs a jump. |
| `zeroFlag` | `boolean` | Indicates whether the result of an operation or comparison is zero. It is used by conditional jump instructions such as JZ and JNZ. |
| `negativeFlag` | `boolean` | Indicates whether the result of an operation or comparison is negative. It is used by the JN instruction. |
| `running` | `boolean` | Indicates whether the interpreter should continue executing the program. It becomes false when execution is stopped, for example by HALT. |
| `instructions` | `List<List<String>>` | Stores the parsed assembly instructions. Each instruction is represented as an array of strings containing the opcode and its operands. |
| `labels` | `Map<String, Integer>` | Maps label names to their corresponding instruction indices. The interpreter uses this mapping to determine where jump instructions should continue execution. |

All these variables are maintained in one class to provide a central representation of the simulated computer's state. The `Interpreter` reads and updates this state while executing the program.

### Exceptions

Contains custom exceptions for errors that the interpreter must detect.

| Exception | Purpose |
|---|---|
| DivisionByZeroException | Division by zero during DIV. |
| FileNotFoundException | Assembly file does not exist. |
| InvalidMemoryAddressException | Memory address outside the range 0–255. |
| InvalidRegisterNameException | Invalid register name (anything outside R0–R7). |
| MissingHaltException | Program reaches the end without encountering HALT. |
| UnknownOpcodeException | Unrecognized instruction keyword. |

### Instructions

Contains the classes responsible for implementing the supported assembly instructions.

| Class | Instructions |
|---|---|
| ArithmeticInstructions | MOV, ADD, SUB, MUL, DIV |
| BitwiseInstructions | AND, OR, XOR, NOT, SHL, SHR |
| ComparisonInstructions | CMP |
| JumpInstructions | JMP, JZ, JN, JNZ |
| MemoryInstructions | LOAD, STORE |
| OutputInstructions | PRINT, HALT |

## 4. Setup Instructions

### Prerequisites

Make sure you have installed:

1. Java JDK.
2. Visual Studio Code.
3. Extension Pack for Java.
4. Git.

### Clone the repository

Open a terminal and run:

```bash
git clone https://github.com/deadscissors/assembly-interpreter
```

Navigate into the project:

```bash
cd assembly-interpreter
```

### Build the project

Using Maven:

```bash
mvn clean install
```

## 5. Git Collaboration Workflow

Each team member must work on their own dedicated branch. This allows everyone to develop independently while keeping the `main` branch stable.

### Branch Structure

The repository will use the following structure:

```text
main
│
├── Adel
├── Mostafa
├── Nicole
└── Omar
```

- `main`: Contains the integrated and stable version of the project.
- `member/username`: Dedicated development branch for each team member.

### 5.1 Initial Setup

After cloning the repository, each team member must create their own branch.

First, synchronize with the main branch:

```bash
git switch main
git pull origin main
```

Create your personal branch:

```bash
git switch -c your-name
```

Publish your branch to GitHub:

```bash
git push -u origin your-username
```

You only need to create your personal branch once. Notice that branch names are case-sensitive.

### 5.2 Daily Development Workflow

Always make changes and commits on your personal branch.

Check your current branch:

```bash
git branch
```

Before starting work, synchronize your branch with the latest version of `main`:

```bash
git pull origin main
```

Make your changes, then commit them:

```bash
git add .
git commit -m "Describe your changes"
```

Push your changes to your personal branch:

```bash
git push
```

### 5.3 Integrating Changes into Main

When you have completed a task or a meaningful portion of your work:

1. Push your latest changes to your personal branch.
2. Open the repository on GitHub.
3. Create a Pull Request from your personal branch into `main`.
4. Wait for another team member to review your pull request.
5. Resolve any requested changes.
6. Merge the Pull Request after approval.

**Do not push directly to `main`.** All changes must go through Pull Requests.

### 5.4 Keeping Your Branch Updated

Whenever changes are merged into `main`, update your personal branch before continuing development.

```bash
git switch your-name
git pull origin main
```

If merge conflicts occur, resolve them before continuing.

### 5.5 Important Rules

- Each team member must use their own dedicated branch.
- Never commit directly to `main`.
- Do not work on another team member's branch unless explicitly coordinated.
- Pull the latest changes from `main` regularly.
- Write meaningful commit messages.
- Test your changes before creating a Pull Request.
- Communicate before modifying shared classes or interfaces.
- Keep Pull Requests focused and reviewable.

**Remember:** Your personal branch is where you develop. The `main` branch is where everyone's completed and reviewed work comes together.

## 6. Development Guidelines

- Follow the existing package structure.
- Keep classes focused on their assigned responsibilities.
- Use Lombok annotations where appropriate to avoid unnecessary boilerplate.
- Use the shared `ProgramState` to access and modify the simulated computer state.
- Use the custom exceptions in the exceptions package for the specified error conditions.
- Avoid modifying another team member's code without coordinating first.
- Test your changes before committing.
- Pull the latest changes before starting new work.

## 7. Project Reference

The original project requirements and instruction set are available in:

`resources/Project_Description.pdf`

Refer to this document for the complete instruction syntax, expected behavior, and error-handling requirements.

## 8. Project Deadline

**15 December 2026 – 23:59**

Project evaluation: **18 December 2026**, during the tutorial.
