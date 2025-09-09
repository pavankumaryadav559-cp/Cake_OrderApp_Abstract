package com.abstract_demo1;

public class Cake {
	  String shape;
	  String flavour;
	  int quantity;
	  public static int price=400;
	  
	  Cake(String shape,String flavour,int quantity){
		  this.shape=shape;
		  this.flavour=flavour;
		  this.quantity=quantity*price;
	  }

	  public String getShape() {
		  return this.shape;
	  }

	  public String getFlavour() {
		  return this.flavour;
	  }

	  public int getQuantity() {
		  return this.quantity;
	  }

	  public void setShape(String shape) {
		  this.shape = shape;
	  }

	  public void setFlavour(String flavour) {
		  this.flavour = flavour;
	  }

	  public void setQuantity(int quantity) {
		  this.quantity = quantity;
	  }
	  @Override
	  public String toString() {
		  return "A "+this.shape+" "+this.flavour+" Cake of "+this.quantity+" KG is Ready @"+Cake.price;
				  
	  }
	  
}
