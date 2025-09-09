package com.abstract_demo1;

public class OrderCake extends Cake {

	private String messsege;
	public OrderCake() {
		super("Round","Venilla",1);
	}
	
	public OrderCake(String shape, String flavour, int quantity) {
		super(shape, flavour, quantity);
	}
	

	public OrderCake(String shape, String flavour, int quantity, String messsege) {
		super(shape, flavour, quantity);
		this.messsege = messsege;
	}


	@Override
	public String toString() {
	String value="";
		if(messsege==null) {
		 value= super.toString();
		}else {
			value="A "+this.shape+" "+this.flavour+" Cake of"+this.quantity+" KG is Ready with Happy Birthday "+this.messsege+" @ "+Cake.price;
		}
		return value;
	}
	
}
