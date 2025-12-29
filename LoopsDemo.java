import java.util.Scanner;

public class LoopsDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        for(int i = 1; i <= 10; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        for(int i = 1; i <= 5; i++) {
            for(int j = 1; j <= 5; j++) {
                System.out.print(i * j + " ");
            }
            System.out.println();
        }

        int number = 5;
        int guess = 0;

        while(guess != number) {
            System.out.print("Guess number: ");
            guess = sc.nextInt();
        }
        System.out.println("Correct Guess");

        String password = "";
        int attempts = 0;

        while(!password.equals("java") && attempts < 3) {
            System.out.print("Enter password: ");
            password = sc.next();
            attempts++;
        }

        if(password.equals("java")) {
            System.out.println("Access Granted");
        } else {
            System.out.println("Access Blocked");
        }

        int choice;

        do {
            System.out.println("1. Print Numbers");
            System.out.println("2. Exit");
            choice = sc.nextInt();

            if(choice == 1) {
                for(int i = 1; i <= 5; i++) {
                    System.out.print(i + " ");
                }
                System.out.println();
            }

        } while(choice != 2);
    }
}
