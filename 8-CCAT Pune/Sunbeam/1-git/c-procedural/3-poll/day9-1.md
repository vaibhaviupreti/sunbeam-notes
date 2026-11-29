### Answer
**C. 8 6 4 2 0**

**Explanation**: The global variable `x` (initialized to 12) is used in `fun()` because the local `x` in `main()` is not passed to `fun()`. The function `fun()` modifies the global `x` by subtracting 2, prints it, and recursively calls itself until `x` becomes 0. The sequence starts from `x = 12 - 2 = 10`, then `10 - 2 = 8`, and continues until `x = 0`.

---

### Revision Notes
- **Global vs Local**: Global variables are accessible in all functions unless shadowed by a local variable.
- **Function Parameters**: If a function doesn’t take parameters, it uses global variables.
- **Recursion**: Check the condition (`if(x)`) to determine when recursion stops.
- **printf("%2d")**: Prints integer with at least 2 spaces (right-aligned).

---

### Dry Run (Step-by-Step)
1. Global `x = 12`.
2. `main()`: Local `x = 10` (not used in `fun()`).
3. `fun()`: Accesses global `x`.
   - `x -= 2` → `x = 12 - 2 = 10`, print `10`.
   - `x = 10` (non-zero), call `fun()`.
4. `fun()`: `x -= 2` → `x = 10 - 2 = 8`, print `8`.
   - `x = 8`, call `fun()`.
5. `fun()`: `x -= 2` → `x = 8 - 2 = 6`, print `6`.
   - `x = 6`, call `fun()`.
6. `fun()`: `x -= 2` → `x = 6 - 2 = 4`, print `4`.
   - `x = 4`, call `fun()`.
7. `fun()`: `x -= 2` → `x = 4 - 2 = 2`, print `2`.
   - `x = 2`, call `fun()`.
8. `fun()`: `x -= 2` → `x = 2 - 2 = 0`, print `0`.
   - `x = 0`, `if(0)` is false, stop recursion.
9. Output: `10 8 6 4 2 0`.



%3d: Min 3 chars, right-aligned, spaces pad left: 7 → __7.
%-3d: Min 3 chars, left-aligned, spaces pad right: 7 → 7__.
%03d: Min 3 chars, zero-padded: 7 → 007.
%+d: Shows sign (+ for positive): 7 → +7.
% d: Space for positive, - for negative: 7 → _7.
%.2d: Min 2 digits, zero-padded: 7 → 07.
%5d: Min 5 chars, right-aligned, spaces pad left: 123 → __123.
%-05d: Min 5 chars, left-aligned, zero-pad ignored, spaces used: 123 → 123__.