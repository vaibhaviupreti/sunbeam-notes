*demo01 : finalize method 

* javap java.lang.String
  javap -p java.lang.String(private data members) 
  javap -c java.lang.String(Byte code)
  javap -v java.lang.String(Byte code + constant pool)
  

*demo02 : *// handling the possible errors -- programmatically
	  *// detect the possible errors -- programmatically
		// handling of problem -- may not be acceptable in all scenarios
	  *// detect the problem and throw the problem
	  *// detect the problem and throw the problem (// divide operator may throw ArithmeticException) (multiple catch) 
  	  **// detect the problem and throw the problem (// divide operator may throw ArithmeticException) (multiple catch(alternate) 
	  // detect the problem and throw the problem( finally block) 
  	  *// detect the problem and throw the problem as checked exception ( throws Exception)	

*demo03 : InvalidTimeException(invalidField , invalidValue) , time class (hrs , mins , secs) 

##generic Theory
## demo01 - Generic Programming ( // Java collections -- type-safety problem -- till Java 1.4) 
* Generic class till Java 1.4 ( Double , Date , Integer(class cast) (main1)  
* ArrayList of Objects(main2)  // Java collections -- type-safety problem -- till Java 1.4


## demo02 - Generic Programming //generic programming -- Java 5.0 or above
* Generic class since Java 5.0 ( Double , Date , Integer(class cast) (main1)  , raw type(null)--returns Object 
* ArrayList of Integer

## demo03 - Bounded generic types (generic class with bounded type parameter(T) , T extends Number)
* Generic class with bounded type parameter (Integer , Double , Number ) (sysout-print) 
* String , boolean, Object 

## demo04 - Unbounded generic type references
* (Unbounded generic type references) ( ? is wildcard -- any type is okay while creating object)
* (upper-bounded generic type references)(any type is okay that is Number or inherited from Number)
* ( lower-bounded generic type references) ( any type is okay that is Number or its super-class)  
* printAnyBox() , printNumberBox() , printSuperNumberBox() (static non-generic method) (printAnyBox(Box<?> b))
  (create 4 boxes --- String , Integer , Number(double) , Object) (printBox() -- In Box)

## demo05 -Generic method 
  printObjectArray (object , string) ---- (// generic method using java.lang.Object -- till Java 1.4) 
  printTypedArray (create array --Integer , String , Double)( // generic method using generic type param -- since Java 5.0)  
  printNumberArray(Integer , String , Double) -- (// generic method using bounded generic type param -- since Java 5.0)


