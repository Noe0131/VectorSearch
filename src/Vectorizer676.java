import java.util.Arrays;

public class Vectorizer676 {
    private double[] vector;

    public Vectorizer676(double[] vector) {
        this.vector = vector;
    }

    public String formText(String text) {
        text = text.replaceAll("\\s+", "");
        char[] chars = text.toCharArray();


        double[] vec = new double[676];
        for (int i = 0; i < Math.min(676, chars.length); i++) {
            vec[i] = (double) chars[i];
        }

        this.vector = vec;

        return text;

    }
    @Override
    public String toString() {

        return Arrays.toString(this.vector);
    }
}
