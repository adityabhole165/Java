

import java.util.Scanner;

public class evenodd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        if (number % 2 == 0) {
            System.out.println("EVEN number");
        } else {
            System.out.println("ODD");
        }
        sc.close();
    }
}
