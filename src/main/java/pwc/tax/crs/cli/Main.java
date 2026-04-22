package pwc.tax.crs.cli;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import org.apache.commons.io.FileUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pwc.tax.crs.cli.dto.CrsResult;
import pwc.tax.crs.cli.enums.CrsAccountType;
import pwc.tax.crs.cli.utils.CRSUtil;

/**
 * CRS CLI 启动类：读取目录中的 Excel 文件并批量生成 XML。
 */
public class Main {
    private static final Logger log = LoggerFactory.getLogger(Main.class);
    private static final String SERIAL_NUMBER_FILE_PATH = "sn.txt";

    public static void main(String[] args) throws IOException {
        if (args.length != 2) {
            System.out.println("Usage: java Main <type> <directory>");
            return;
        }

        String accountTypeArg = args[0];
        String sourceDirectoryPath = args[1];
        if (!isValidType(accountTypeArg)) {
            System.out.println("Invalid type. Only 'PERSON', 'ORG', and 'ORG_NO_PERSON' are supported.");
            return;
        }

        File sourceDirectory = new File(sourceDirectoryPath);
        if (!sourceDirectory.exists()) {
            System.out.println("Directory does not exist:" + sourceDirectoryPath);
            return;
        }

        File outputDirectory = new File(sourceDirectory, "out");
        if (!outputDirectory.exists()) {
            outputDirectory.mkdir();
        }

        processXlsxFiles(sourceDirectoryPath, accountTypeArg, outputDirectory);
    }

    private static boolean isValidType(String type) {
        String[] validTypes = new String[]{"PERSON", "ORG", "ORG_NO_PERSON"};
        for (String validType : validTypes) {
            if (validType.equals(type)) {
                return true;
            }
        }
        return false;
    }

    /**
     * 遍历目录下全部 xlsx 文件，按顺序生成 xml 并更新流水号。
     */
    private static void processXlsxFiles(String directoryPath, String accountType, File outputDirectory) throws IOException {
        CrsAccountType crsAccountType = CrsAccountType.valueOf(accountType);
        File directory = new File(directoryPath);
        File[] excelFiles = directory.listFiles((dir, name) -> name.endsWith(".xlsx"));

        int currentSerialNumber = getExecutionCount();
        if (excelFiles == null) {
            return;
        }

        for (File excelFile : excelFiles) {
            log.info("Processing {}", excelFile.getName());
            try (InputStream inputStream = Files.newInputStream(excelFile.toPath())) {
                CrsResult result = CRSUtil.buildXml(inputStream, crsAccountType, currentSerialNumber);
                File targetXmlFile = new File(outputDirectory, result.getMessageRefId() + ".xml");
                FileUtils.writeStringToFile(targetXmlFile, result.getXml(), StandardCharsets.UTF_8);
                currentSerialNumber++;
            }
        }

        log.info("Final sn:{}", currentSerialNumber);
        saveExecutionCount(currentSerialNumber);
    }

    private static int getExecutionCount() {
        int count = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(SERIAL_NUMBER_FILE_PATH))) {
            String line = reader.readLine();
            if (line != null) {
                count = Integer.parseInt(line);
            }
        } catch (FileNotFoundException ignored) {
            // 首次运行时文件不存在，默认从 0 开始。
        } catch (Exception exception) {
            System.err.println("Failed to read execution count: " + exception.getMessage());
        }
        return count;
    }

    private static void saveExecutionCount(int count) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(SERIAL_NUMBER_FILE_PATH))) {
            writer.write(Integer.toString(count));
        } catch (IOException exception) {
            System.err.println("Failed to save execution count: " + exception.getMessage());
        }
    }
}
