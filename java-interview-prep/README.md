# Java Interview: 450 Questions and Answers

**Read:** [Java-Interview-450.pdf](Java-Interview-450.pdf) (the `.html` file is the same book for a browser).

Covers core Java, collections, Java 8 to 25, concurrency, JVM, JDBC and servlets, Hibernate/JPA, Spring and Spring Boot, REST, security, microservices, Kafka, SQL, design and coding. Question types: MCQ, one word, one liner, descriptive, code snippet and scenario. Each answer links to the study material.

## Update it

1. Edit a file in `src/`.
2. Run `node build.js --verify` (needs Node.js, a JDK 21 or later, and Chrome or Edge).
3. Commit the changed source, PDF and HTML.

`--verify` compiles and runs every code snippet and fails if the written answer differs from the real output.

## Question format

```
@@ mcq | final,jdk | hot
Question text
* the correct option
- a wrong option
- a wrong option
- a wrong option
Explanation.

@@ line | string
Question text            (use "word" for one-word answers)
= The answer
Optional explanation.

@@ desc | map             (or "scenario")
Question text
~
The answer. Supports lists, tables and fenced code.

@@ snippet | string
What is the output?
(a fenced java block: statements only, or declarations, then a line "//---", then statements)
= first output line
= second output line     (or "= Compilation error", or "= throws SomeException")
Explanation.
```

- The part after the type is a list of reference keys from `refs.json` (your notes) or `links.json` (web).
- `hot` adds the "Frequently asked" star.
- MCQ options are shuffled automatically, so do not refer to option letters in explanations.
- Question numbers and the contents table are generated.
- To change note paths or page numbers, edit `refmap.js` and run `node refmap.js` (needs `pdftotext`, included with Git for Windows).
- Tips are in `src/tips.md`; colours are in `style.css`.
