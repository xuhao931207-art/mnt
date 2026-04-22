package pwc.tax.crs.cli.utils;

public class RandomNumberUtil {
    private static final int NUMBER_LENGTH = 9;
    private static final int MAX_NUMBER = (int) java.lang.Math.pow(10.0d, 9.0d);
    private static final java.util.Random random = new java.util.Random();
    private static final java.lang.String FILE_PATH = "generated_numbers.txt";
    private static java.util.Set<java.lang.Integer> generatedNumbers = loadGeneratedNumbersFromFile();

    public static int generateUniqueRandomNumber() {
        int number = random.nextInt(MAX_NUMBER);
        while (!isUnique(number)) {
            number = random.nextInt(MAX_NUMBER);
        }
        generatedNumbers.add(number);
        saveGeneratedNumberToFile(number);
        return number;
    }

    private static boolean isUnique(int number) {
        return !generatedNumbers.contains(number);
    }

    private static java.util.Set<java.lang.Integer> loadGeneratedNumbersFromFile() {
        java.util.Set<java.lang.Integer> numbers = new java.util.HashSet<>();
        try (java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.FileReader(FILE_PATH))) {
            java.lang.String line;
            while ((line = reader.readLine()) != null) {
                numbers.add(java.lang.Integer.parseInt(line));
            }
        } catch (java.io.IOException e) {
            System.err.println("Failed to load generated numbers from file: " + e.getMessage());
        }
        return numbers;
    }

    private static void saveGeneratedNumberToFile(int number) {
        try (java.io.BufferedWriter writer = new java.io.BufferedWriter(new java.io.FileWriter(FILE_PATH, true))) {
            writer.write(java.lang.Integer.toString(number));
            writer.newLine();
        } catch (java.io.IOException e) {
            System.err.println("Failed to save generated number to file: " + e.getMessage());
        }
    }
}
