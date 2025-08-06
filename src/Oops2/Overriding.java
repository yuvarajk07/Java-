package Oops2;

public class Overriding {
	 public static void main(String[] args) {
	     SBI sbi = new SBI();
	     ICICI icici = new ICICI();

	     int amount = 1000;

	     System.out.println(sbi.getBankName() + " Tax (3%): " + sbi.calculateTax(amount));
	     System.out.println(icici.getBankName() + " Tax (5%): " + icici.calculateTax(amount));
	 }
	}


class Bank {
 public String getBankName() {
     return "Generic Bank";
 }

 public int calculateTax(int amount) {
     return amount+(amount*3/100); 
 }
}


class SBI extends Bank {
 @Override
 public String getBankName() {
     return "SBI";
 }
}


class ICICI extends Bank {
 @Override
 public String getBankName() {
     return "ICICI";
 }

 @Override
 public int calculateTax(int amount) {
     return amount+(amount*5/100);
 }
}



