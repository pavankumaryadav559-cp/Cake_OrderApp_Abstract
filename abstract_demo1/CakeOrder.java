package com.abstract_demo1;

import java.util.Scanner;

public class CakeOrder {

	public static void main(String[] args) {
		Scanner cp=new Scanner(System.in);
		System.out.println("Without messege(1)\nWith Messege(2)\nDefault(3)");
		int option=Integer.parseInt(cp.nextLine());
		if(option==1) {
			System.out.print("Entert Shape of Cake: ");
			String shape=cp.nextLine();
			System.out.print("Enter the Flavour of Cake: ");
			String flavour=cp.nextLine();
			System.out.println("Enter the Quantity: ");
			int Quantity=Integer.parseInt(cp.nextLine());
			var cake=new OrderCake(shape, flavour, Quantity);
			System.out.println(cake);
		}
		else if(option==2) {
			System.out.print("Entert Shape of Cake: ");
			String shape=cp.nextLine();
			System.out.print("Enter the Flavour of Cake: ");
			String flavour=cp.nextLine();
			System.out.println("Enter the Quantity: ");
			int Quantity=Integer.parseInt(cp.nextLine());
			System.out.print("Enter the Messege: ");
			String msg=cp.nextLine();
			var cake=new OrderCake(shape, flavour, Quantity,msg);
			System.out.println(cake);
		}else if(option==3){
			var cake=new OrderCake();
			System.out.println(cake);
		}
		
cp.close();
	}

}
