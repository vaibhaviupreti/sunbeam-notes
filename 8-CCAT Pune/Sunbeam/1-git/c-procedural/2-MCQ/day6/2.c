// 2)

// Syntax 1. typedef enum courses {DAC=1, KDAC, DMC, DESD, DBDA, DITISS} preferences;
// Syntax 2. enum {DAC, KDAC=1, DMC, DESD, DBDA, DITISS} preferences;
// Syntax 3. typedef enum {DAC, KDAC, DMC, DESD, DBDA=1, DITISS} preferences;
// Which of the following is true for the above enum declarations.

// A) For syntax 2, preferences is the name of the enum and for syntax 3, preferences is the variable of the enum.
// B) For syntax 1, DAC=1 will give syntax error.
// C) For syntax 2, preferences is the variable of the enum and for syntax 3, preferences is the name of the enum.
// D) For syntax 1, preferences is the variable of the enum.


//typedef(typedef int integer [typedef oldName newName] ) and enum
// Analysis:

// Syntax 1: typedef enum courses {...} preferences; 
// → preferences is a type name (nickname for enum courses).

// Syntax 2: enum {...} preferences; 
// → preferences is a variable of the enum type.

// Syntax 3: typedef enum {...} preferences; 
// → preferences is a type name (no courses, so anonymous enum).

// Hack: See typedef? Last word is the type name (e.g., preferences). No typedef? It’s a variable.