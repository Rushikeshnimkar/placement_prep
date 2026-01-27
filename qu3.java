import java.util.Scanner;

public class qu3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the word");
        String word = sc.nextLine();
        int len =  word.length();
        boolean flag =false;
         char [] ch =  word.toCharArray();
        for(int i =0 ; i < len/2 ; i++){
                if(ch[i] == ch[len-i-1]){
                    flag = true;
                }
                else {
                    flag = false;
                    break;
                }
        }
        if(flag){
            System.out.println("palindrom");
        }
        else{
            System.out.println("not palindrom");
        }


    }
}
