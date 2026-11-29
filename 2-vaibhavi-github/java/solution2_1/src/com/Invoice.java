package com;

public class Invoice {
	private String partNumber;
	private String description;
	private int quantity;
	private double pricePerItem;
	
//	ctor
	public Invoice(String partNumber, String description, int quantity, double pricePerItem){
		this.partNumber = partNumber;
		this.description = description;
		this.quantity = quantity;
		this.pricePerItem = pricePerItem;
	}

	public String getPartNumber() {
		return partNumber;
	}

	public void setPartNumber(String partNumber) {
		this.partNumber = partNumber;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		if (quantity>0) this.quantity = quantity;
		else this.quantity = 0;
	}

	public double getPricePerItem() {
		return pricePerItem;
	}

	public void setPricePerItem(double pricePerItem) {
		if (pricePerItem>0) this.pricePerItem = pricePerItem;
		else this.pricePerItem = 0;
	}
	
//	methods
	public double calculateInvoiceAmount() {
		return quantity*pricePerItem;
	}
	
	
}
