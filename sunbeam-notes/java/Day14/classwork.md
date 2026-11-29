
#Transaction managment 
*SELECT @@autocommit
*set autocommit = 1 
*ROLLBACK 
##con.setAutoCommit(false);
con.commit();

# Student class 
# Dbutil ---- 
# StudentDao --
public interface StudentDao extends AutoCloseable
#StudentDao Implementation imp (autocl , Studendao) , constructor(dbutil call) 
#Program (Test) 


## demo01 - Inter-thread communication
* wait()
* notify()

## demo02 - Member classes
* static member class 
  // local class -- declared inside method
  // local class in static method -- behaves like static member class
  // object can be created without object of outer class.
  // can access static members of outer class directly or with ClassName. 
  //Outer.Inner inObj = new Outer.Inner(); 

## demo03 - Member classes(Outer.Inner inObj = outObj.new Inner()) 
* non-static member class
  (outer class : outerfield1(st) , outerfield2 , field ) 
  (Inner class : final-innerfield(st) , innerfield2 , field() ) (Outer.this.field)

## demo04 - Member classes
* local class
* Note: Properties of anonymous inner class are similar to local class.

##FileNIO
Path path = Paths.get(srcPath);
use Files helper  class 
/*
 * Input a path from user.
 * If invalid path, give error.
 * If path is of directory, list contents.
 * If path is of file, display information.
 * */
// Using Files helper class


*******************



