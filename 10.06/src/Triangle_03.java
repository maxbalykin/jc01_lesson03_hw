public class Triangle_03 {
    public static void main(String[] args) {
        double x1 = 0, y1 = 0;
        double x2 = 4, y2 = 0;
        double x3 = 0, y3 = 3;

        double a = Math.sqrt((x2 - x1) * (x2 - x1) + (y2 - y1) * (y2 - y1));
        double b = Math.sqrt((x3 - x2) * (x3 - x2) + (y3 - y2) * (y3 - y2));
        double c = Math.sqrt((x3 - x1) * (x3 - x1) + (y3 - y1) * (y3 - y1));

        double P = a + b + c;

        double p = P / 2;
        double S = Math.sqrt(p * (p - a) * (p - b) * (p - c));

        System.out.println("Периметр = " + P);
        System.out.println("Площадь = " + S);
    }
}
