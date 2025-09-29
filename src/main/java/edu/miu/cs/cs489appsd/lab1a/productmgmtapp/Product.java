package edu.miu.cs.cs489appsd.lab1a.productmgmtapp;

public class Product {
	private java.math.BigInteger productId;
	private String name;
	private java.time.LocalDate dateSupplied;
	private int quantityInStock;
	private java.math.BigDecimal unitPrice;

	// 1) Default constructor
	public Product() {
	}

	// 2) Minimal constructor
	public Product(java.math.BigInteger productId) {
		this.productId = productId;
	}

	// 3) Full constructor
	public Product(java.math.BigInteger productId, String name, java.time.LocalDate dateSupplied,
				   int quantityInStock, java.math.BigDecimal unitPrice) {
		this.productId = productId;
		this.name = name;
		this.dateSupplied = dateSupplied;
		this.quantityInStock = quantityInStock;
		this.unitPrice = unitPrice;
	}

	public java.math.BigInteger getProductId() {
		return productId;
	}

	public void setProductId(java.math.BigInteger productId) {
		this.productId = productId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public java.time.LocalDate getDateSupplied() {
		return dateSupplied;
	}

	public void setDateSupplied(java.time.LocalDate dateSupplied) {
		this.dateSupplied = dateSupplied;
	}

	public int getQuantityInStock() {
		return quantityInStock;
	}

	public void setQuantityInStock(int quantityInStock) {
		this.quantityInStock = quantityInStock;
	}

	public java.math.BigDecimal getUnitPrice() {
		return unitPrice;
	}

	public void setUnitPrice(java.math.BigDecimal unitPrice) {
		this.unitPrice = unitPrice;
	}
}
