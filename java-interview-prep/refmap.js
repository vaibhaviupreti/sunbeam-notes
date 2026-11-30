// Resolves study references (file + page) from the notes.  Usage: node refmap.js  -> writes refs.json
// Needs pdftotext (ships with Git for Windows: run from Git Bash).
const fs = require('fs'), path = require('path'), { execFileSync } = require('child_process');
const root = path.resolve(__dirname, '..');

const J = '1-sunbeam-github/java/', A = '1-sunbeam-github/advjava/', N = '5-codeWithArrays/java/notes/', C = '5-codeWithArrays/';
const d = n => J + ({ 1: 'Day1/notes/day01', 2: 'Day2/notes/day02', 3: 'Day3/notes/day03', 4: 'Day4/notes/day04', 5: 'Day5/day05', 6: 'Day6/day06', 7: 'Day7/day7', 8: 'Day8/day8', 9: 'Day9/day9', 10: 'Day10/day10', 11: 'Day11/day11', 12: 'Day12/day12', 13: 'Day13/day13', 14: 'Day14/day14' })[n] + '.pdf';
const a = n => `${A}day0${n}/day0${n}.pdf`;
const help = (day, p) => `${A}day${day}/day${day}_data/day${day}_help/${p}`;
const src = A + 'day18/healthcare_backend_monolithic_jwt/src/main/java/com/healthcare/';
const HIB = C + 'Hibernate Complete Notes.pdf';
const DBT = '1-sunbeam-github/dbt/';

// key: [file, regex used to find the most relevant page(s) in a PDF]
const M = {
  jdk: [d(1), 'JDK vs JRE|JRE|bytecode'], datatypes: [d(2), 'Data types|widening|narrowing'], wrapper: [d(2), 'wrapper|boxing'], oop: [d(2), 'pillar|Encapsulation|Abstraction'], ctor: [d(2), 'Constructor'],
  pkg: [d(3), 'Package'], arrays: [d(3), 'Array|ragged'], overload: [d(4), 'overload'], static: [d(4), 'static (field|method|block|keyword)'], singleton: [d(4), 'Singleton'], assoc: [d(4), 'Association|Composition|Aggregation'],
  casting: [d(5), 'casting|instanceof'], inherit: [d(5), 'Inheritance|Up-casting|instanceof'], final: [d(5), 'final (keyword|method|class|variable)'], override: [d(5), 'overrid'], abstract: [d(5), 'abstract'], equals: [d(5), 'equals'],
  objectcls: [d(6), 'hashCode|Object class'], marker: [d(6), 'Cloneable|Marker'], string: [d(6), 'String (literal|object)|StringBuilder'], resource: [d(6), 'try-with-resource|AutoCloseable|Closeable'],
  jvm: [d(7), 'Classloader|memory area|JIT|Method area'], exception: [d(7), 'exception'], generics: [d(7), 'Generic|bounded'], erasure: [d(8), 'erasure|Generic method'], compare: [d(8), 'Comparable|Comparator'],
  colhier: [d(8), 'Collection Hierarchy|Iterable|Collection interface'], list: [d(9), 'ArrayList|LinkedList|Vector'], failfast: [d(9), 'Fail-fast|Fail-safe|Iterator'], queue: [d(10), 'Queue|Deque'], set: [d(10), 'HashSet|TreeSet'], map: [d(10), 'HashMap|bucket|load factor'],
  j8iface: [d(11), 'Default method|Static method'], lambda: [d(11), 'Lambda'], funciface: [d(11), 'Functional Interface|Predicate'], stream: [d(11), 'Stream|intermediate|terminal'],
  methodref: [d(12), 'Method reference|collect'], enum: [d(12), 'enum'], reflect: [d(12), 'Reflection'], annot: [d(12), 'Annotation|@Retention'], serial: [d(13), 'Serial|transient'],
  thread: [d(13), 'Thread (creation|life|method)|Runnable|Daemon'], sync: [d(13), 'synchroniz'], itc: [d(14), 'wait\\(|notify|Inter-thread'], nested: [d(14), 'Inner class|static member|Local class'], datetime: [d(14), 'Date and Time|LocalDate'], nio: [d(14), 'NIO'],
  jdbc: [J + 'Day13/JDBC/day01.pdf', 'DriverManager|PreparedStatement|SQL Injection'], jdbctx: [J + 'Day14/jdbc_images/jdbc_15.pdf', 'Transaction|ResultSet|Isolation'],
  n_thread: [N + '7. Multi Threading.pdf', 'ReentrantLock|deadlock|synchronized'], n_conc: [N + '8. Multi Threading Enhancements.pdf', 'ReentrantLock|Executor|ThreadLocal|Callable'], n_gc: [N + '16 Garbage Collection.pdf', 'eligible'], n_jvm: [N + '21. JVM Architecture.pdf', 'Class Loader|Heap Area'], n_coll: [N + '14 Collections Frame Work.pdf', 'ConcurrentHashMap|WeakHashMap|IdentityHashMap'], n_exc: [N + '6. Exception Handling.pdf', 'finally|throws|custom'], n_lang: [N + '10. java.lang package.pdf', 'StringBuffer|hashCode|intern'], n_oops: [N + '5. OOPS.pdf', 'overriding|polymorphism|constructor'],
  servlet: [a(1), 'Servlet|Tomcat|HTTP'], servletlife: [a(2), 'init|RequestDispatcher|ServletConfig|sendRedirect'], session: [a(3), 'Cookie|Session|ServletContext'], jsp: [a(4), 'implicit object|Directive|Life cycle'], jstl: [a(5), 'JSTL|EL implicit'], filter: [a(6), 'Filter|Maven'],
  hib: [HIB, 'SessionFactory'], hibstate: [HIB, 'Transient|Detached|Persistent state'], hibassoc: [HIB, 'OneToMany|one-to-many|ManyToMany'], hibcache: [HIB, 'second level cache|first level cache'], hibfetch: [HIB, 'lazy|fetch'], hql: [HIB, 'HQL|Criteria'], hibget: [HIB, 'load\\(|get\\(|merge|persist'],
  cascade: [help(10, 'readmes/Regarding Cascading in JPA n Hibernate.txt')], lazyinit: [help(10, 'readmes/regarding lazyinit exception.txt')], entityvalue: [help(11, 'hibernate/Entity Vs Value Types.txt')],
  di: [help(11, 'Spring/D.I Details.txt')], springann: [help(12, 'readmes/Spring Annotations.txt')], mvc: [help(12, 'mvc-help/Regarding MVC.txt')], mvcflow: [help(13, 'readmes/Spring MVC Flow.txt')], mvcdetail: [help(12, 'readmes/Spring MVC Details.txt')],
  bootwhy: [help(13, 'spring boot/Why n What is spring boot.txt')], bootann: [help(13, 'spring boot/spring boot annotations.txt')], rest: [help(14, 'REST/readmes/REST simplified.txt')], restcons: [help(14, 'REST/readmes/REST Constraints.txt')], cors: [help(14, 'REST/readmes/Regarding CORS.txt')], restctl: [help(14, 'REST/readmes/RestController vs MVC Controller n Annotations.txt')], respentity: [help(14, 'REST/readmes/regarding ResponseEntity.txt')], swagger: [help(14, 'REST/readmes/Regarding Swagger.txt')],
  datajpa: [help(14, 'Spring Data JPA/regarding spring data JPA.txt')], datajpaint: [help(15, 'Spring Data JPA/Spring Data JPA internal working.txt')], paging: [help(15, 'Advanced REST/readmes/Regarding Pagination & Sorting.txt')], validation: [help(16, 'Validation Annotations.txt')], excboot: [help(16, 'regarding spring boot exc handling n validations.txt')], testing: [help(15, 'Advanced REST/readmes/Regarding Spring Boot Testing.txt')], beans: [help(15, 'Advanced REST/readmes/Ways of spring bean creation.txt')], modelmapper: [help(15, 'Advanced REST/readmes/Regarding ModelMapper.txt')],
  aop: [help(16, 'AOP/readme_aop.txt')], logging: [help(16, 'AOP/Regarding logging framework in Java.txt')], security: [help(17, 'Spring Security Details Flow and Internal.txt')], secarch: [help(17, 'spring security/Spring Security Architecture n steps.txt')], csrf: [help(17, 'spring security/readmes/Why do we disable CSRF with Stateless REST APIs.txt')], basicauth: [help(17, 'spring security/readmes/Regarding Basic Authentication.txt')], hmac: [help(17, 'spring security/readmes/HMAC SHA.txt')],
  jwtcode: [src + 'security/JwtUtils.java'], seccode: [src + 'security/SecurityConfiguration.java'], gexc: [src + 'exc_handler/GlobalExceptionHandler.java'],
  bootpdf: [C + 'SPRINGBOOT NOTES BY ASHOK PATE.pdf', 'actuator|auto.?configuration|starter'], bootannpdf: [C + 'SpringBoot Annotation Notes.pdf', '@SpringBootApplication|@Autowired|@Qualifier'], spring: [C + 'DurgaSoft Spring Notes.pdf', 'Dependency Injection|bean scope'],
  sqlq: [DBT + 'Database Interview Frequently Asked Queries/Database Interview Frequently Asked Queries.pdf', 'salary|highest|duplicate'], acid: [DBT + 'DBT/ACID Properties in RDBMS/ACID Properties in RDBMS.pdf', 'Atomicity|Isolation'], dbtnotes: [DBT + 'DBT/DBT Notes/DBT Student Notes for Sunbeam.pdf', 'inner join|outer join|normalization'], rapid: [DBT + 'DBT-Rapid-Fire-Sheet.pdf'], mongo: [DBT + 'DBT/NoSQL and MongoDB PDFs/NoSQL - Reference # 1.pdf'],
  q240: [C + 'java/Java Interview 240 Question.pdf'], q8: [C + 'java/Java 8 interview Question_2.pdf'], snip: [C + 'MostImpJavaSnippetQuestion.pdf'], mock: ['Sharon-provided-Mock Interview.pdf']
};

const out = {}; let bad = 0;
for (const [k, [f, re]] of Object.entries(M)) {
  const abs = path.join(root, f);
  if (!fs.existsSync(abs)) { console.log('MISSING', k, f); bad++; continue; }
  const e = { f };
  if (re && f.endsWith('.pdf')) {
    let t = '';
    try { t = execFileSync('pdftotext', ['-layout', abs, '-'], { maxBuffer: 1e8, stdio: ['ignore', 'pipe', 'ignore'] }).toString(); } catch { }
    const pages = t.split('\f').map((s, i) => ({ p: i + 1, n: (s.match(new RegExp(re, 'gi')) || []).length, toc: (s.match(/\.{5,}/g) || []).length > 5 }))
      .filter(x => x.n && !x.toc).sort((x, y) => y.n - x.n || x.p - y.p);
    if (pages.length) e.p = pages.slice(0, 2).map(x => x.p).sort((x, y) => x - y).join(', ');
    console.log(k.padEnd(12), 'p', (e.p || '-').padEnd(9), pages.slice(0, 2).map(x => x.n).join('/'));
  }
  out[k] = e;
}
fs.writeFileSync(path.join(__dirname, 'refs.json'), JSON.stringify(out, null, 1));
console.log('refs', Object.keys(out).length, 'missing', bad);
