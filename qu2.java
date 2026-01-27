import java.util.Scanner;

public class qu2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the sentance ");
        String sentance = sc.nextLine();

        System.out.println("enter the word");
        String word = sc.nextLine();


        int count =0;
        int index =0;

        while ((index = sentance.indexOf(word, index)) != -1) {
            count++;
            index = index + word.length();
        }

        System.out.println(word + " occurred => " + count);





    }
}
