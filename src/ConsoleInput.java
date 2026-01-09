import java.util.Scanner;

public class ConsoleInput {

     public static String readText() {
         Scanner sc = new Scanner(System.in);
         System.out.println("文字を入力してください");
         return sc.next();
    }
}
