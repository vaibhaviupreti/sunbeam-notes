## demo05 -Generic method 
  printObjectArray  ---- (// generic method using java.lang.Object -- till Java 1.4) 
  printTypedArray  ( // generic method using generic type param -- since Java 5.0)  
  printNumberArray (// generic method using bounded generic type param -- since Java 5.0)


##demo01: equals method and Fraction class 

##demo02: Comparable and Fraction class 

##demo03: Comparable generic and Fraction class 


## demo02 -- Comparable (natural Ordering) 
* Arrays.sort() primitive (Arrays.toString, Arrays.sort) 
* class Product: id, name, price
* Product1 -- compare by id
* Product2 -- compare by name
* Product3 -- compare by price 
* Arrays.sort(arr);

## demo03 -- Comparator
* class Product: id, name, price
* ProductNameComparator
* ProductPriceAscComparator 
* ProductPriceDescComparator
* Arrays.sort(arr, comparator);

## Comparator 
com.domain : Employee 
com.util : CompareByEmpid , CompareByName , CompareBySalary 
com.sunbeam : Program ( getArray() , printRecord(Employee[] arr) , menuList()) 

## demo04 -- Collection framework -- List
* Collection methods
    * add()
    * size()
    * toString()
    * for-each loop
    * remove()
    * clear()
    * iterator()


