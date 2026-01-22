package com.dcl.bms.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "bikes")
public class Bike {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "Bike_Id", nullable = false, unique = true)
	private int id;
	@Column(name = "Bike_model", nullable = false)
	private String model;
	@Column(name = "Bike_brand", nullable = false)
	private String brand;	
	@Column(name = "Bike_color", nullable = false)
	private String color;
	@Column(name = "Bike_price", nullable = false)
	private int price;


	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}
	
	@Override
	public String toString() {
		return "Bike [id=" + id + ", model=" + model + ", brand=" + brand + ", color=" + color + ", price=" + price
				+ "]";
	}

	
}
