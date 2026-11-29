#Create Statement 
  * SELECT query 
  * Insert query
  
#Prepared Statement 
*SELECT quere(marks > ? ) ( Scan the marks --> get marks (resultset))   
 String sql = "SELECT * FROM students WHERE marks > ?";

#calling stored-Procedures
* preparecall(con) 
* call sp_getstudents(?) 
* call sp_getmarks(?,?) 
  stmt.registerOutParameter(2, Types.DOUBLE);

#Movies class : - id(int) , title(String) , rating(double)
List<Movie> list = new ArrayList<>();
list.add(new Movie(1, "Star Wars", 7.5));
list.add(new Movie(2, "Godfather", 8.0));
list.add(new Movie(3, "Hidden Figures", 7.0));
list.add(new Movie(4, "Bruce Almighty", 6.5));
list.add(new Movie(5, "Forest Gump", 8.5));


## demo04 - PrintStream
* formatted output

## demo05 - Reader/Writer
* Character encoding i.e. 
* FileReader
* FileWriter
* FileInputStream , InputStreamReader(for Reading) 
* FileWriter 
* FileOutputStream , OutputStreamWriter (for writing) 


##menudriven code 



*************************************************
#demo02 
Creating process in java( rt.exec(note) , process.waitfor()) 

##demo04
*Creating the thread in java 
*// thread creation - method 1
// step1: create a new class inherited from thread class and override its run() method.
// step2: create object of that thread class and call its start() method.
*// thread creation - method 2
// step1: create a new class inherited from Runnable interface and implement its run() method.
// step2: create object of Thread class with the object of above Runnable class and call thread's start() method


##demo05 - Daemon threads
// thread is by default non-daemon thread (foreground)
// daemon (background) threads are for giving services to non-daemon (foreground) threads.
// when all non-daemon threads in a java process are terminated, the JVM exits.
// due to this all daemon threads are automatically (forcefully) terminated.

// main thread is non-daemon thread (foreground)
* setDaemon()

## demo06 - Thread args

* join() and priority
*// calling thread i.e. main will wait for completion given thread i.e. th2 
*// calling thread i.e. main will wait for completion given thread i.e. th1 

## FAR daigram 

##demo07 
// getState(); 

##demo08
#// race condition -- when deposit() and withdraw() methods are not declared synchronized
#// avoid race condition -- when deposit() and withdraw() methods are not declared synchronized
// using "synchronized" block
#// avoid race condition -- declare deposit() and withdraw() methods are as synchronized


