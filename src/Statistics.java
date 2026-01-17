public class Statistics {
    // Для целых чисел
    private long intCount = 0;
    private long intMin = Long.MAX_VALUE;
    private long intMax = Long.MIN_VALUE;
    private long intSum = 0;

    // Для вещественных чисел
    private long floatCount = 0;
    private double floatMin = Double.MAX_VALUE;
    private double floatMax = -Double.MAX_VALUE;
    private double floatSum = 0;

    // Для строк
    private long stringCount = 0;
    private int stringMinLength = Integer.MAX_VALUE;
    private int stringMaxLength = 0;

    public void addInteger(long value) {
        intCount++;
        intMin = Math.min(intMin, value);
        intMax = Math.max(intMax, value);
        intSum += value;
    }

    public void addFloat(double value) {
        floatCount++;
        floatMin = Math.min(floatMin, value);
        floatMax = Math.max(floatMax, value);
        floatSum += value;
    }

    public void addString(String value) {
        stringCount++;
        int length = value.length();
        stringMinLength = Math.min(stringMinLength, length);
        stringMaxLength = Math.max(stringMaxLength, length);
    }

    // Геттеры для статистики
    public long getIntCount() { return intCount; }
    public long getIntMin() { return intMin; }
    public long getIntMax() { return intMax; }
    public long getIntSum() { return intSum; }
    public double getIntAverage() {
        return intCount == 0 ? 0 : (double) intSum / intCount;
    }

    public long getFloatCount() { return floatCount; }
    public double getFloatMin() { return floatMin; }
    public double getFloatMax() { return floatMax; }
    public double getFloatSum() { return floatSum; }
    public double getFloatAverage() {
        return floatCount == 0 ? 0 : floatSum / floatCount;
    }

    public long getStringCount() { return stringCount; }
    public int getStringMinLength() { return stringMinLength; }
    public int getStringMaxLength() { return stringMaxLength; }

    public void printShortStatistics() {
        System.out.println("Краткая статистика:");
        System.out.println("Целые числа: " + getIntCount());
        System.out.println("Вещественные числа: " + getFloatCount());
        System.out.println("Строки: " + getStringCount());
    }

    public void printFullStatistics() {
        System.out.println("=== ЦЕЛЫЕ ЧИСЛА ===");
        System.out.println("Количество: " + getIntCount());
        if (getIntCount() > 0) {
            System.out.println("Минимальное: " + getIntMin());
            System.out.println("Максимальное: " + getIntMax());
            System.out.println("Сумма: " + getIntSum());
            System.out.printf("Среднее: %.2f\n", getIntAverage());
        }

        System.out.println("\n=== ВЕЩЕСТВЕННЫЕ ЧИСЛА ===");
        System.out.println("Количество: " + getFloatCount());
        if (getFloatCount() > 0) {
            System.out.println("Минимальное: " + getFloatMin());
            System.out.println("Максимальное: " + getFloatMax());
            System.out.println("Сумма: " + getFloatSum());
            System.out.printf("Среднее: %.3f\n", getFloatAverage());
        }

        System.out.println("\n=== СТРОКИ ===");
        System.out.println("Количество: " + getStringCount());
        if (getStringCount() > 0) {
            System.out.println("Минимальная длина: " + getStringMinLength());
            System.out.println("Максимальная длина: " + getStringMaxLength());
        }
    }
}
