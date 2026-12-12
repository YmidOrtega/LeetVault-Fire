# LeetVault-Fire

**My LeetCode solutions in Java: 76 problems, from #1 Two Sum to #2390 Removing Stars From a String.**
Practice in algorithms and data structures: arrays and strings, two pointers, sliding windows, hash maps,
stacks and queues, linked lists, binary trees and dynamic programming.

> A learning project. The solutions are as I wrote them while practicing, not polished afterwards.

## Layout

Each problem has its own package under `src/`, named after its LeetCode number and title:

```
src/
├── N01_TwoSum/TwoSum.java
├── N02_AddTwoNumbers/AddTwoNumbers.java
├── ...
└── N2390_RemovingStarsFromAString/RemovingStarsFromAString.java
```

Each class holds the method LeetCode asks for, with the signature the problem gives, so it can be pasted
back into LeetCode as is.

## Run one

Any JDK works. To call a solution, compile it next to a small class of your own:

```bash
javac -d out src/N12_IntegerToRoman/IntegerToRoman.java
```

```java
System.out.println(new N12_IntegerToRoman.IntegerToRoman().intToRoman(2025)); // MMXXV
```

---

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="docs/img/plate-dark.svg" />
  <img src="docs/img/plate-light.svg" alt="Plate: LeetVault-Fire, handbuilt by Ymid Ortega, Java, 76 LeetCode problems, number 1 to 2390, since 2025. Serial: intToRoman of 2025 is MMXXV, and romanToInt of MMXXV is 2025" width="880" />
</picture>

<sub>The serial is two of the solutions run back to back: #12 writes the year the vault started in Roman
numerals, and #13 reads it back. By [Ymid Ortega](https://github.com/YmidOrtega).</sub>
