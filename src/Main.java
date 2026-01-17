public class Main {
    public static void main(String[] args) {
        System.out.println("Working Directory = " + System.getProperty("user.dir"));
        ArgumentParser parser = new ArgumentParser();
        try {
            parser.parse(args);
            if (parser.getInputFiles().isEmpty()) {
                System.err.println("Не указаны входные файлы");
                return;
            }
            ContentFilter filter = new ContentFilter(parser);
            filter.process();
        } catch (IllegalArgumentException e) {
            System.err.println("Ошибка в аргументах: " + e.getMessage());
        }
    }
}