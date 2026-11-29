package com.sunbeam;
enum Elements{
	HE(2,"Helium"),LI(3,"Lithium"),H(1,"Hydrogen");
	private int elementNumber; 
	private String elementName;
	private Elements(int elementNumber, String elementName) {
		this.elementNumber = elementNumber;
		this.elementName = elementName;
	}
	public int getElementNumber() {
		return elementNumber;
	}
	public void setElementNumber(int elementNumber) {
		this.elementNumber = elementNumber;
	}
	public String getElementName() {
		return elementName;
	}
	public void setElementName(String elementName) {
		this.elementName = elementName;
	} 
	
}
public class Program {

	public static void main(String[] args) {
		for(Elements e : Elements.values()) {
			System.out.println(e.getElementNumber() + "." + e.getElementName());
		}

	}

}
