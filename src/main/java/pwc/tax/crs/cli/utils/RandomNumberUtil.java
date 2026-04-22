package pwc.tax.crs.cli.utils;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

/**
 * 随机号生成工具：通过本地文件避免重复。
 */
public class RandomNumberUtil {
    private static final int MAX_NUMBER = (int) Math.pow(10.0d, 9.0d);
    private static final Random RANDOM = new Random();
    private static final String GENERATED_NUMBER_FILE_PATH = "generated_numbers.txt";
    private static final Set<Integer> generatedNumbers = loadGeneratedNumbersFromFile();

    public static int generateUniqueRandomNumber() {
        int randomNumber = RANDOM.nextInt(MAX_NUMBER);
        while (!isUnique(randomNumber)) {
            randomNumber = RANDOM.nextInt(MAX_NUMBER);
        }

        generatedNumbers.add(randomNumber);
        saveGeneratedNumberToFile(randomNumber);
        return randomNumber;
    }

    private static boolean isUnique(int number) {
        return !generatedNumbers.contains(number);
    }

    private static Set<Integer> loadGeneratedNumbersFromFile() {
        Set<Integer> numbers = new HashSet<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(GENERATED_NUMBER_FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                numbers.add(Integer.parseInt(line));
            }
        } catch (IOException exception) {
            System.err.println("Failed to load generated numbers from file: " + exception.getMessage());
        }
        return numbers;
    }

    private static void saveGeneratedNumberToFile(int number) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(GENERATED_NUMBER_FILE_PATH, true))) {
            writer.write(Integer.toString(number));
            writer.newLine();
        } catch (IOException exception) {
            System.err.println("Failed to save generated number to file: " + exception.getMessage());
        }
    }
}
