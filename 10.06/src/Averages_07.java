public class Averages_07 {
    public static void main(String[] args) {

        double a = -2.0;
        double b = 4.0;

        double arithmeticMean = (Math.pow(a, 3) + Math.pow(b, 3)) / 2;
        double geometricMean = Math.sqrt(Math.abs(a) * Math.abs(b));

        System.out.println("Среднее арифметическое кубов = " + arithmeticMean);
        System.out.println("Среднее геометрическое модулей = " + geometricMean);
    }
}