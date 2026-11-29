In C, characters like 'A', 'D', 'C' are stored as their ASCII values.

Character	ASCII
'A'	65
'C'	67
'D'	68
--------------------------------------------------------------------

~65 = -66    // because ~65 = -(65+1)
~'A' → ~65 → -66
~'D' → ~68 → -69

rule:
~n = -(n + 1)
--------------------------------------------------------------------

Characters are stored as numbers (ASCII), so you can do arithmetic:
char result = ch1 + ch2 + ch3;
--------------------------------------------------------------------

