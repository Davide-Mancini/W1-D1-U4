import java.util.Scanner;

public class es2 {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        System.out.println("INserisci la prima stringa");
        String s1 = scanner.nextLine();
        System.out.println("INserisci la seconda stringa");
        String s2 = scanner.nextLine();
        System.out.println("INserisci la terza stringa");
        String s3 = scanner.nextLine();
        System.out.println("Hai inserito queste tre stringhe in ordine: "+s1+s2+s3);
        System.out.println("Hai inserito queste tre stringhe in ordine inverso: "+s3+s2+s1);
    }
}
