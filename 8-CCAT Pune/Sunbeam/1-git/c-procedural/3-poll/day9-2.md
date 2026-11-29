### Answer
**18**

**Explanation**: The function `fun1(x, y)` recursively calls itself, decrementing `x` by 1 and adding `x` to `y` until `x == 0`, then returns `y`. Starting with `fun1(5, 3)`, it computes: `fun1(5, 3) → fun1(4, 8) → fun1(3, 12) → fun1(2, 15) → fun1(1, 17) → fun1(0, 18) → 18`.

Your answer (`18`) is **correct**.

---

### Revision Notes
- **Recursion**: Tracks parameter changes until base case (`x == 0`).
- **Parameter Update**: `x` decrements, `y` accumulates `x + y`.
- **Trick**: Sum `y` updates to find final value.
- **Memorize**: Recursive calls transform `y` based on `x`.

---

### Dry Run (Minimal)
1. `fun1(5, 3)`: `x=5`, `y=3` → call `fun1(5-1, 5+3)` → `fun1(4, 8)`.
2. `fun1(4, 8)`: `x=4`, `y=8` → call `fun1(4-1, 4+8)` → `fun1(3, 12)`.
3. `fun1(3, 12)`: `x=3`, `y=12` → call `fun1(3-1, 3+12)` → `fun1(2, 15)`.
4. `fun1(2, 15)`: `x=2`, `y=15` → call `fun1(2-1, 2+15)` → `fun1(1, 17)`.
5. `fun1(1, 17)`: `x=1`, `y=17` → call `fun1(1-1, 1+17)` → `fun1(0, 18)`.
6. `fun1(0, 18)`: `x=0`, return `y=18`.
7. Output: `18`.

---

### Exam Tip
- **Speed Trick**: For recursive MCQs, trace 1-2 steps, then check pattern or final value in options.
- **Trap**: Ensure base case (`x == 0`) and parameter updates (`x-1`, `x+y`) are clear.