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

### `com.assembly`

#### `Main`

The application entry point. It reads an optional assembly file or directory path from the command-line arguments. If the path is a directory, `Main` runs every `.txt` file in it; otherwise, it creates an `Interpreter` for a single file and starts execution. It also reports when the supplied path is not found or when no text files are present.

### `com.assembly.core`

#### `Interpreter`

The execution controller for the assembly program. `Interpreter`:

- Stores the assembly source file and the number of operands expected by each supported opcode.
- Validates the file path and asks `Parser` to load the program into a `ProgramState`.
- Fetches each instruction using the program counter.
- Validates the opcode and operand count.
- Dispatches instructions to the appropriate instruction class.
- Advances the program counter before an instruction executes.
- Stops when `HALT` sets the program to inactive or reports an execution error.
- Produces a `MissingHaltException` if execution reaches the end of the instruction list without `HALT`.

`parseExample` contains a built-in example program that can be enabled during development. It is separate from normal file parsing.

#### `Parser`

Reads an assembly source file and converts it into the token format used by `Interpreter`. `Parser`:

- Uses `checkPath` to reject null, missing, or non-file paths.
- Reads the file with `Files.readAllLines`.
- Removes comments starting with `;`.
- Ignores blank lines.
- Recognizes labels in the form `label:` and stores the label's instruction index in `ProgramState`.
- Allows a label and an instruction to appear on the same line.
- Splits instructions on commas, spaces, and tabs.
- Converts opcodes to uppercase and register operands to the `Rn` format.
- Adds the `M` prefix to numeric memory operands used by `LOAD` and `STORE`.
- Places the parsed instruction lists in `ProgramState`.

#### `ProgramState`

Stores the complete runtime state of the simulated computer:

| Field | Type | Responsibility |
|---|---|---|
| `registers` | `int[8]` | Eight general-purpose registers, from `R0` through `R7`. |
| `memory` | `int[256]` | RAM locations with valid addresses from `0` through `255`. |
| `registersCount` | `int` | Defines the number of available registers. |
| `memorySize` | `int` | Defines the number of available memory locations. |
| `programCounter` | `int` | Index of the next instruction to execute. |
| `zeroFlag` | `boolean` | Set by arithmetic or comparison operations when a relevant result equals zero. |
| `negativeFlag` | `boolean` | Set by arithmetic or comparison operations when a relevant result is negative or less than the compared value. |
| `running` | `boolean` | Controls whether `Interpreter` continues executing instructions. |
| `instructions` | `List<List<String>>` | Parsed opcode and operand tokens waiting for execution. |
| `labels` | `Map<String, Integer>` | Maps label names to their corresponding instruction indices. |

`ProgramState` also validates register and memory writes. It throws `InvalidRegisterNameException` for invalid register indexes and `InvalidMemoryAddressException` for invalid memory addresses.

### `com.assembly.exceptions`

#### `DivisionByZeroException`

Thrown when `DIV` receives a divisor of zero. It describes the division error and stops the program before a division operation is attempted.

#### `FileNotFoundException`

Thrown by file-path validation or file-reading operations when the requested assembly file is null, missing, or cannot be read.

#### `InvalidMemoryAddressException`

Thrown when an instruction attempts to access memory outside the valid range of `0` through `255`.

#### `InvalidRegisterNameException`

Thrown when an instruction references or attempts to modify a register outside `R0` through `R7`.

#### `MissingHaltException`

Thrown or reported when the interpreter reaches the end of the parsed program while `HALT` has not stopped execution.

#### `UnknownOpcodeException`

Thrown when `Interpreter` encounters an unsupported opcode or an instruction with an incorrect number of operands.

### `com.assembly.instructions`

#### `ArithmeticInstructions`

Implements `MOV`, `ADD`, `SUB`, `MUL`, and `DIV`. It reads registers or literal values, writes calculation results to a destination register, updates the zero and negative flags for arithmetic results, and reports division by zero.

- `MOV Rx, value` copies a register or literal value into `Rx`.
- `ADD Rx, Ry, Rz` stores `Ry + Rz` in `Rx`.
- `SUB Rx, Ry, Rz` stores `Ry - Rz` in `Rx`.
- `MUL Rx, Ry, Rz` stores `Ry * Rz` in `Rx`.
- `DIV Rx, Ry, Rz` stores integer division `Ry / Rz` in `Rx`.

#### `BitwiseInstructions`

Implements Java integer bitwise operations and bit shifts:

- `AND Rx, Ry, Rz` stores `Ry & Rz` in `Rx`.
- `OR Rx, Ry, Rz` stores `Ry | Rz` in `Rx`.
- `XOR Rx, Ry, Rz` stores `Ry ^ Rz` in `Rx`.
- `NOT Rx, Ry` stores `~Ry` in `Rx`.
- `SHL Rx, Ry, n` stores `Ry << n` in `Rx`.
- `SHR Rx, Ry, n` stores `Ry >> n` in `Rx`.

#### `ComparisonInstructions`

Implements `CMP Rx, Ry`. It compares the values of the two operands, clears the zero and negative flags, sets `zeroFlag` when the values are equal, and sets `negativeFlag` when the first value is less than the second.

#### `JumpInstructions`

Implements unconditional and conditional jumps:

- `JMP` always sets the program counter to the target label.
- `JZ` jumps only when `zeroFlag` is set.
- `JN` jumps only when `negativeFlag` is set.
- `JNZ` jumps only when `zeroFlag` is not set.

Before changing the program counter, `JumpInstructions` verifies that the target label exists. Unknown labels stop execution and cause an error.

#### `MemoryInstructions`

Implements `LOAD` and `STORE`:

- `LOAD Rx, address` copies memory at the address into `Rx`.
- `STORE Rx, address` copies the value of `Rx` into memory at the address.

Memory operands may use `M50` or the equivalent numeric `50` form. `MemoryInstructions` validates addresses through `InstructionUtils`.

#### `OutputInstructions`

Implements console output and program termination:

- `PRINT Rx` reads a register and prints its value.
- `HALT` sets `running` to `false`, ending the interpreter loop.

#### `InstructionUtils`

Provides shared operand and state helpers used by the instruction classes. It validates register names, reads and writes registers, reads literal or register values, validates memory addresses, updates the zero and negative flags, and formats flag text for execution output.

## 4. Team Responsibilities

- **Adel:** `Parser`.
- **Mostafa:** `Interpreter` and `ProgramState`.
- **Nicole:** `ArithmeticInstructions`, `BitwiseInstructions`, and `ComparisonInstructions`.
- **Omar:** `JumpInstructions`, `MemoryInstructions`, and `OutputInstructions`.

## 5. Setup Instructions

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

## 6. Git Collaboration Workflow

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

### 6.1 Initial Setup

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

### 6.2 Daily Development Workflow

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

### 6.3 Integrating Changes into Main

When you have completed a task or a meaningful portion of your work:

1. Push your latest changes to your personal branch.
2. Open the repository on GitHub.
3. Create a Pull Request from your personal branch into `main`.
4. Wait for another team member to review your pull request.
5. Resolve any requested changes.
6. Merge the Pull Request after approval.

**Do not push directly to `main`.** All changes must go through Pull Requests.

### 6.4 Keeping Your Branch Updated

Whenever changes are merged into `main`, update your personal branch before continuing development.

```bash
git switch your-name
git pull origin main
```

If merge conflicts occur, resolve them before continuing.

### 6.5 Important Rules

- Each team member must use their own dedicated branch.
- Never commit directly to `main`.
- Do not work on another team member's branch unless explicitly coordinated.
- Pull the latest changes from `main` regularly.
- Write meaningful commit messages.
- Test your changes before creating a Pull Request.
- Communicate before modifying shared classes or interfaces.
- Keep Pull Requests focused and reviewable.

**Remember:** Your personal branch is where you develop. The `main` branch is where everyone's completed and reviewed work comes together.

## 7. Development Guidelines

- Follow the existing package structure.
- Keep classes focused on their assigned responsibilities.
- Use Lombok annotations where appropriate to avoid unnecessary boilerplate.
- Use the shared `ProgramState` to access and modify the simulated computer state.
- Use the custom exceptions in the exceptions package for the specified error conditions.
- Avoid modifying another team member's code without coordinating first.
- Test your changes before committing.
- Pull the latest changes before starting new work.

## 8. Project Reference

The original project requirements and instruction set are available in:

`resources/Project_Description.pdf`

Refer to this document for the complete instruction syntax, expected behavior, and error-handling requirements.

## 9. Project Deadline

**15 December 2026 – 23:59**

Project evaluation: **18 December 2026**, during the tutorial.
