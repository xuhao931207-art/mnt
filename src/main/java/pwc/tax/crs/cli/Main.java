package pwc.tax.crs.cli;

public class Main {
    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(Main.class);
    private static final java.lang.String FILE_PATH = "sn.txt";

    public static void main(java.lang.String[] args) throws java.io.IOException {
        if (args.length != 2) {
            System.out.println("Usage: java Main <type> <directory>");
            return;
        }
        java.lang.String type = args[0];
        java.lang.String directory = args[1];
        if (!isValidType(type)) {
            System.out.println("Invalid type. Only 'PERSON', 'ORG', and 'ORG_NO_PERSON' are supported.");
            return;
        }
        java.io.File file = new java.io.File(directory);
        if (!file.exists()) {
            System.out.println("Directory does not exist:" + directory);
            return;
        }
        java.io.File outDir = new java.io.File(file, "out");
        if (!outDir.exists()) {
            outDir.mkdir();
        }
        printXlsxFilesInDirectory(directory, type, outDir);
    }

    private static boolean isValidType(java.lang.String type) {
        java.lang.String[] validTypes = new java.lang.String[]{"PERSON", "ORG", "ORG_NO_PERSON"};
        for (java.lang.String validType : validTypes) {
            if (validType.equals(type)) {
                return true;
            }
        }
        return false;
    }

    private static int extractYear(java.lang.String dateString) {
        java.time.LocalDate date = java.time.LocalDate.parse(dateString);
        return date.getYear();
    }

    private static void printXlsxFilesInDirectory(java.lang.String directory, java.lang.String t, java.io.File outDir) throws java.io.IOException {
        pwc.tax.crs.cli.enums.CrsAccountType type = pwc.tax.crs.cli.enums.CrsAccountType.valueOf(t);
        java.io.File dir = new java.io.File(directory);
        java.io.File[] files = dir.listFiles((dir1, name) -> name.endsWith(".xlsx"));
        int sn = getExecutionCount();
        if (files == null) {
            return;
        }
        for (java.io.File file : files) {
            log.info("Processing {}", file.getName());
            try (java.io.InputStream inputStream = java.nio.file.Files.newInputStream(file.toPath())) {
                pwc.tax.crs.cli.dto.CrsResult res = pwc.tax.crs.cli.utils.CRSUtil.buildXml(inputStream, type, sn);
                java.io.File targetFile = new java.io.File(outDir, res.getMessageRefId() + ".xml");
                org.apache.commons.io.FileUtils.writeStringToFile(targetFile, res.getXml(), java.nio.charset.StandardCharsets.UTF_8);
                sn++;
            }
        }
        log.info("Final sn:{}", sn);
        saveExecutionCount(sn);
    }

    private static int getExecutionCount() {
        int count = 0;
        try (java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.FileReader(FILE_PATH))) {
            java.lang.String line = reader.readLine();
            if (line != null) {
                count = java.lang.Integer.parseInt(line);
            }
        } catch (java.io.FileNotFoundException e) {
        } catch (java.lang.Exception e) {
            System.err.println("Failed to read execution count: " + e.getMessage());
        }
        return count;
    }

    private static void saveExecutionCount(int count) {
        try (java.io.BufferedWriter writer = new java.io.BufferedWriter(new java.io.FileWriter(FILE_PATH))) {
            writer.write(java.lang.Integer.toString(count));
        } catch (java.io.IOException e) {
            System.err.println("Failed to save execution count: " + e.getMessage());
        }
    }
}
