#include<stdio.h>
int main()
{
    signed char ch=-129;//256-129=127
    unsigned char ch1=-7;//256-|x| => 249
    printf("%c",ch1-ch);// 249-127= 122 //z
    return 0;
}


// | Character | ASCII |

// | 'A'       | 65    |
// | 'Z'       | 90    |

// | 'a'       | 97    |
// | 'z'       | 122   |

// | '0'       | 48    |
// | '9'       | 57    |

// | Character | ASCII | Why it's important                            |
// | --------- | ----- | --------------------------------------------- |
// | `' '`     | 32    | Space handling in strings, char logic         |
// | `'\n'`    | 10    | Newline – used in output & escape handling    |
// | `'\t'`    | 9     | Tab spacing – formatting logic                |
// | `'='`     | 61    | Used in comparisons & assignments             |
// | `'/'`     | 47    | Division, also in comment `//`  

// '%' → 37 (modulo)

// '&' → 38 (bitwise AND)

// '\r' → 13 (used in output formatting \r overwrite)

// '<', '>' → 60, 62 (used in conditions)              |


