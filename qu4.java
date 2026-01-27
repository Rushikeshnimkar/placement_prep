import java.util.Scanner;

public class qu4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String sentane = sc.nextLine();

        String[] str1 = sentane.split("[^a-zA-Z]+");
        System.out.println(str1.length);


    }
}
