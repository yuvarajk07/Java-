package Java8;

public class MethodRefrence {
    public static void main(String[] args) {
        int[] b = {10, 20, 30, 40, 50};

        MyClass m = new MyClass();
        FindEven f = m::getEven; 

        f.getFind(b); 
        //System.out.println(m.getAdd(b));
    }
}

@FunctionalInterface  
interface FindEven {
    public void getFind(int[] a);
    
   
}


class MyClass {
    public void getEven(int[] a) {
        System.out.println("Even numbers:");
        for (int i = 0; i < a.length; i++) {
            if (a[i] % 2 == 0) {
                System.out.println(a[i]);
            }
        }
    }

    public int getAdd(int[] a) {
        int total = 0;
        for (int x : a) {
            total += x;  
        }
        return total;
    }
}
