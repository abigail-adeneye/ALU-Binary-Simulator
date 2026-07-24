# ALU & Binary Simulator

A simulated 32-bit Arithmetic Logic Unit (ALU) built at the logic-gate level, plus a companion library for converting between binary, decimal, and hexadecimal representations. Written for a computer organization course modeled on the ARMv8 architecture.

## Overview

The core constraint of this project: the ALU cannot use Java's built-in arithmetic or bitwise operators (`+`, `-`, `&`, `|`, etc.). Every operation — including addition and subtraction — is built from boolean logic on individual bits, the way a real processor's ALU works in hardware.

## ALU (`ALU.java`)

Simulates a 32-bit ALU with two 32-bit inputs, a control line selecting the operation, and three status flags.

**Supported operations** (selected via control line):
| Control | Operation |
|---|---|
| 0 | AND |
| 1 | OR |
| 2 | ADD |
| 6 | SUBTRACT |
| 7 | PASS INPUT B |

**Implementation details:**
- **Addition** is done with a hand-built ripple-carry adder: a 1-bit full adder (`addBit`) computes sum and carry-out for each bit position, with the carry chained across all 32 bits.
- **Subtraction** reuses the same adder — input B is bitwise inverted and a carry-in of 1 is fed in, implementing two's complement subtraction (A + (~B) + 1) without a dedicated subtractor circuit.
- **Flags** are computed alongside each operation: `zeroFlag` (result is all zeros), `carryFlag` (carry out of the most significant bit), and `overflowFlag` (signed overflow, detected by comparing the sign bits of the inputs against the sign bit of the result).
- `setInputA`, `setInputB`, and `getOutput` all perform deep copies, so external references can't mutate the ALU's internal state.

## Binary (`Binary.java`)

Conversion utilities between binary, decimal, and hexadecimal:
- `binToSDec` / `binToUDec` — binary to signed (two's complement) or unsigned decimal
- `sDecToBin` / `uDecToBin` — decimal to signed or unsigned binary, with range validation against the requested bit width
- `toString` — binary array to a readable string, grouped in 4-bit nibbles
- `toHexString` — binary array to hexadecimal, similarly grouped

## Testing

`TestALU.java` and `TestBinary.java` are instructor-provided validation suites (13 ALU tests, covering AND/OR/ADD/SUBTRACT, flag correctness, and deep-copy behavior; additional tests for binary/decimal/hex conversion and edge cases). All tests pass against the implementation in `ALU.java` and `Binary.java`.

## Files

| File | Purpose |
|---|---|
| `src/ALU.java` | 32-bit ALU implementation |
| `src/Binary.java` | Binary/decimal/hex conversion utilities |
| `src/TestALU.java` | Test suite for the ALU |
| `src/TestBinary.java` | Test suite for Binary conversions |

## Running it

```bash
javac -d bin src/*.java
java -cp bin TestALU
java -cp bin TestBinary
```
