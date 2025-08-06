package Oops2;

public class Main {
    public static void main(String[] args) {
        
        Adder adder = new Adder();
        System.out.println("Adder Results:");
        System.out.println("add(int, int): " + adder.add(5, 10));
        System.out.println("add(int, long): " + adder.add(5, 10000000000L));
        System.out.println("add(long, long): " + adder.add(10000000000L, 20000000000L));

        
        Bank1 bank = new Bank1();
        System.out.println("\nBank Results:");
        System.out.println("No parameters: " + bank.findLoanEligibilityAmount());
        System.out.println("With salary: " + bank.findLoanEligibilityAmount(5000));
        System.out.println("With salary and property: " + bank.findLoanEligibilityAmount(5000, 1000000));
    }
}


class Adder {
    public int add(int num1, int num2) {
        return num1 + num2;
    }

    public long add(int num1, long num2) {
        return num1 + num2;
    }

    public long add(long num1, long num2) {
        return num1 + num2;
    }
}

class Bank1 {
    public int findLoanEligibilityAmount() {
        return 30000;
    }

    public int findLoanEligibilityAmount(int salary) {
        return (salary * 10) + 30000;
    }

    public int findLoanEligibilityAmount(int salary, int propertyValue) {
        return (propertyValue / 2) + (salary * 10) + 30000;
    }
}





