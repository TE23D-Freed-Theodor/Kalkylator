import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        while (true) {
            Scanner scanner = new Scanner(System.in);

            System.out.println("Meny:");
            System.out.println("1. Addition");
            System.out.println("2. Subtraktion");
            System.out.println("3. Multiplikation");
            System.out.println("4. Division");
            System.out.println("5. Avsluta");
            System.out.println("");
            System.out.println("Vilket alternativ väljer du?");
            int val = scanner.nextInt();

            if (val == 5) {
                System.exit(0);
            }

            System.out.println("");

            System.out.println("Vilket är det första talet?");
            int tal1 = scanner.nextInt();

            System.out.println("Vilket är det andra talet?");
            int tal2 = scanner.nextInt();

            switch(val) {
                case 1:
                    System.out.println("Svaret är: " + (tal1 + tal2));
                    break;
                case 2:
                    System.out.println("Svaret är: " + (tal1 - tal2));
                    break;
                case 3:
                    System.out.println("Svaret är: " + (tal1 * tal2));
                    break;
                case 4:
                    System.out.println("Svaret är: " + (tal1 / tal2));
                    break;
            }

            System.out.println("Tryck på valfri knapp för att fortsätta!");
            scanner.nextLine();
            scanner.nextLine();
        }
    }
}
