import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ContentFilter {
    private final ArgumentParser argsParser;
    private final Statistics stats;
    private PrintWriter intWriter = null;
    private PrintWriter floatWriter = null;
    private PrintWriter stringWriter = null;

    public ContentFilter(ArgumentParser argsParser) {
        this.argsParser = argsParser;
        this.stats = new Statistics();
    }

    public void process() {
        // Создаем выходную директорию, если ее нет
        Path outputDir = Paths.get(argsParser.getOutputPath());
        try {
            Files.createDirectories(outputDir);
        } catch (IOException e) {
            System.err.println("Не удалось создать выходную директорию: " + e.getMessage());
            return;
        }

        try {
            // Обрабатываем каждый входной файл
            for (String inputFile : argsParser.getInputFiles()) {
                processInputFile(inputFile, outputDir);
            }

        } catch (IOException e) {
            System.err.println("Ошибка ввода-вывода: " + e.getMessage());
        } finally {
            // Закрываем файлы в finally
            closeWriter(intWriter);
            closeWriter(floatWriter);
            closeWriter(stringWriter);
        }
        // Вывод статистики
        printStatistics();
    }

    private void processInputFile(String inputFile, Path outputDir) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile))) {
            String line;
            if (intWriter == null) {
                intWriter = openFile(outputDir, argsParser.getPrefix() + "integers.txt", argsParser.isAppendMode());
            }
            if (floatWriter == null) {
                floatWriter = openFile(outputDir, argsParser.getPrefix() + "floats.txt", argsParser.isAppendMode());
            }
            if (stringWriter == null) {
                stringWriter = openFile(outputDir, argsParser.getPrefix() + "strings.txt", argsParser.isAppendMode());
            }

            while ((line = reader.readLine()) != null) {
                if (isInteger(line)) {
                    long value = Long.parseLong(line);
                    stats.addInteger(value);
                    intWriter.println(line);
                } else if (isFloat(line)) {
                    double value = Double.parseDouble(line);
                    stats.addFloat(value);
                    floatWriter.println(line);
                } else {
                    stats.addString(line);
                    stringWriter.println(line);
                }
            }
        } catch (IOException e) {
            System.err.println("Ошибка при чтении файла " + inputFile + ": " + e.getMessage());
        }
    }

    private PrintWriter openFile(Path outputDir, String fileName, boolean append) throws IOException {
        Path filePath = outputDir.resolve(fileName);
        return new PrintWriter(new FileWriter(filePath.toFile(), append));
    }

    private void closeWriter(PrintWriter writer) {
        if (writer != null) {
            writer.close();
        }
    }

    private boolean isInteger(String s) {
        try {
            Long.parseLong(s);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean isFloat(String s) {
        try {
            Double.parseDouble(s);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private void printStatistics() {
        if (argsParser.isShortStats()) {
            stats.printShortStatistics();
        } else if (argsParser.isFullStats()) {
            stats.printFullStatistics();
        }
    }
}
