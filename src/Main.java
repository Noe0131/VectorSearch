import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        //標準処理
        String text = ConsoleInput.readText();
        String[] word = text.split(" ");
        System.out.println("入力された文字");

        Vectorizer676 v = new Vectorizer676(new double[]{});
        v.formText("noe");

        System.out.println(v);
    }
}

