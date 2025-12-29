public class MultiplicationTable {
    public static void main(String[] args) {

        for(int i = 1; i <= 100; i++) {
            System.out.print(i + " ");
        }

        System.out.println();

        for(int i = 2; i <= 100; i += 2) {
            System.out.print(i + " ");
        }

        System.out.println();

        int sum = 0;
        for(int i = 1; i <= 100; i++) {
            sum += i;
        }
        System.out.println(sum);

        for(int i = 1; i <= 10; i++) {
            for(int j = 1; j <= 10; j++) {
                System.out.println(i + " x " + j + " = " + (i * j));
            }
            System.out.println();
        }
    }
}
