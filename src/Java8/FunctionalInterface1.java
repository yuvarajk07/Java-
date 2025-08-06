package Java8;

public class FunctionalInterface1 {
    public static void main(String[] args) {
        int[] b = {10, 20, 30, 40, 50};

        
        Total t = a -> {
            int total = 0;
            for (Integer x : a) {
                total += x;
            }
            return total;
        };
        System.out.println("Total: " + t.getTotal(b));

       
        Total t1 = a -> {
            int max = b[0];
            for (Integer n : a) {
                if (n > max) {
                    max = n;
                }
            }
            return max;
        };
        System.out.println("Max: " + t1.getTotal(b));
    }
}

@FunctionalInterface
interface Total {
    public int getTotal(int[] a);
}
