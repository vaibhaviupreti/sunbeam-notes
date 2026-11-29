

## demo04 --- refer directly 
* class A (showRecord() , printRecord()) 
* class B (printRecord() , displayRecord() )

## demo05
* class Shape (protected area) (acceptRecord() , calculateArea() , printRecord(print area))
* class Rectangle extends Shape(Float ->length , breadth)  (acceptRecord() , calculateArea()) 
* class Circle extends Shape(radius) (acceptRecord() , calculateArea() )


## demo06 
* class Shape( protected float area) (parmaless ctor , toString , getter, calculateArea() -- empty)
* class Rectangle ( float -- length , breadth) (parmaless ctor , calculateArea() , setter )
* acceptRecord(Shape shape) , printRecord(Shape shape) 
* class Circle(radius) (parmaless ctor , setter , calculateArea)   

##demo07
* class Parent ( display (final) 
* class Child( cannot override final method) 

##demo08 
* class Time ( final) ( hrs, min ,secs , display()) 
* class GoodTime extends TIme( error) cannot extend final method 
// final classes cannot be inherited into any sub-class.
// "effectively" all methods in final class become final.



