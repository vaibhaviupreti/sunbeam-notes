### 1. Answer in four steps
1. **Define** it in one sentence.
2. **Explain** how it works.
3. **Example** from code or your project.
4. **Trade-off**: when you would not use it.

Stop there and let the interviewer ask the follow-up.

### 2. When you do not know
Say what you do know, reason aloud from first principles and state your assumption. "I have not used that. I would expect it to work like this, and I would check the documentation." Do not invent an answer.

### 3. Memory hooks
| Topic | Hook |
| equals / hashCode | Equal objects must have equal hashes, not the reverse |
| Generics | PECS: Producer Extends, Consumer Super |
| Overload / override | Overload is chosen by the compiler, override by the object |
| String comparison | `==` is identity, `equals` is content |
| HashMap | hash, index, equals, treeify at 8, resize at 0.75 |
| Threads | `volatile` gives visibility, not atomicity |
| Deadlock | Same lock order everywhere |
| @Transactional | Proxy based: self-calls and checked exceptions surprise people |
| Hibernate | N+1: look at the SQL log, fetch what you need |
| Kafka | Order is per partition; make consumers idempotent |

### 4. Traps in code-output questions
- Integer cache: `==` is true only from -128 to 127 by default.
- Compound assignment casts silently, so values can overflow.
- `String` concatenation evaluates left to right.
- Fields and static methods are not polymorphic.
- Static blocks run once; instance blocks run before each constructor body.
- Streams do nothing without a terminal operation.
- `list.remove(1)` removes an index, not the value 1.
- `finally` runs even after `return`.
- `orElse` always evaluates its argument.

### 5. MCQ technique
- Predict the answer before reading the options.
- Eliminate options containing "always" or "never" unless the rule really is absolute.
- For output questions, first ask: does it compile? Does it throw? Only then trace the output.

### 6. Coding round
1. Restate the problem and ask about nulls, empty input, size and duplicates.
2. Describe the simple solution and its complexity.
3. Improve it: hash map, two pointers, sliding window, stack, heap or binary search.
4. Write readable code with good names.
5. Walk through one normal and one edge case.
6. State time and space complexity.

Practise by pattern, not by memorising problems: [NeetCode roadmap](https://neetcode.io/roadmap).

### 7. Scenario and design questions
Clarify requirements, estimate load, draw the simple design, then discuss bottlenecks, failures, data consistency, security and monitoring. For production problems always **measure before you fix**.

### 8. Your project is the easiest marks
- Prepare a two-minute explanation and one diagram.
- Know your tables, relationships, main APIs, authentication flow and exception handling.
- Prepare three stories: a hard bug, a design decision and a disagreement you resolved. Use Situation, Task, Action, Result.
- Never claim experience you do not have. Describe course and personal projects honestly and in depth.

### 9. Study plan (3 weeks)
| Days | Focus |
| 1 to 4 | Parts 1 to 4: core Java, strings, exceptions, generics |
| 5 to 8 | Parts 5 to 7: collections, streams, modern Java |
| 9 to 11 | Parts 8 and 9: concurrency and JVM |
| 12 to 16 | Parts 10 to 12: web, Hibernate, Spring |
| 17 to 19 | Parts 13 to 15: services, SQL, design, coding |
| 20 | Only the ★ questions and everything you marked |
| 21 | Two mock interviews, spoken aloud |

Revise missed questions after 1 day, 3 days and 7 days.

### 10. Interview day
- Re-read your resume; every word on it can become a question.
- Test camera, microphone, IDE and internet 30 minutes early.
- Think for a few seconds before answering; speak in short, structured points.
- Keep two questions ready for the interviewer, about the team's stack and what success looks like in six months.

### 11. Where to practise further
- Notes: `5-codeWithArrays/java/Java Interview 240 Question.pdf`, `5-codeWithArrays/MostImpJavaSnippetQuestion.pdf` and `Sharon-provided-Mock Interview.pdf`.
- Official: [Dev.java](https://dev.java/learn/), [Spring Boot reference](https://docs.spring.io/spring-boot/reference/), [Spring Security reference](https://docs.spring.io/spring-security/reference/).
- Mock interview videos: search YouTube for [Java Spring Boot mock interview](https://www.youtube.com/results?search_query=java+spring+boot+mock+interview+3+years). Channels that appeared in research include Code Decode and GenZ Career. Their videos were not watched or checked while making this book, so compare any answer with official documentation.

### How this book was made
The questions were written for this book and organised around your notes and topics that recur in 2026 interview guides. Public sources are mostly blogs and question lists, not verified company interview data. Every code-output answer was compiled and run on Java 21. Statements about newer releases (Java 25, Spring Boot 4) should be checked against the current official documentation.
