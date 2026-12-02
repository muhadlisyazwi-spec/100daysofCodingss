
import java.util.Scanner;

public class day092 {
    public static void main(String[] args) {
        Scanner y = new Scanner(System.in);
        double desimal = y.nextDouble();
        System.out.println("Bilangan "+Math.ceil(desimal));
        System.out.println("Bilangan "+Math.floor(desimal));
        System.out.println("Bilangan "+Math.round(desimal));
    }
}
