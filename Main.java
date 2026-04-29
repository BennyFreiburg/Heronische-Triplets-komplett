import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("heronian_triplets.txt"))) {
            int limit = 500;
            for (int a = 1; a <= limit; a++) {
                for (int b = a; b <= limit; b++) {
                    for (int c = b; c <= limit; c++) {
                        if (isValidTriangle(a, b, c)) {
                            double s = (a + b + c) / 2.0;
                            double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));
                            if (isWholeNumber(area)) {
                                String output = String.format("Heronisches Dreieck: (%d, %d, %d)\t\tFläche: %.0f", a, b, c, area);
                                System.out.println(output);
                                writer.write(output);
                                writer.newLine();
                            }
                        }
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static boolean isValidTriangle(int a, int b, int c) {
        return a + b > c && a + c > b && b + c > a;
    }

    private static boolean isWholeNumber(double value) {
        return value == Math.floor(value);
    }
}