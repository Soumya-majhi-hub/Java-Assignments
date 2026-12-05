
import java.io.*;
import java.util.*;

public class WordFrequency {
    public static void main(String[] args) {

        HashMap<String, Integer> frequency = new HashMap<>();

        try {
            BufferedReader br = new BufferedReader(
                new FileReader("input.txt"));

            String line;

            while ((line = br.readLine()) != null) {

                String[] words = line.toLowerCase()
                                     .split("\\W+");

                for (String word : words) {
                    if (!word.isEmpty()) {
                        frequency.put(word,
                            frequency.getOrDefault(word, 0) + 1);
                    }
                }
            }

            br.close();

            BufferedWriter bw = new BufferedWriter(
                new FileWriter("output.txt"));

            for (String word : frequency.keySet()) {
                bw.write(word + " : " + frequency.get(word));
                bw.newLine();
            }

            bw.close();

            System.out.println("Word frequency counted successfully!");
            System.out.println("Check output.txt file.");

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}
