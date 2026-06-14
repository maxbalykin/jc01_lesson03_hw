public class EquilateralTriangle_09 {
    public static void main(String[] args) {

        double a = 6.0;

        double area = Math.sqrt(3) / 4 * a * a;
        double height = Math.sqrt(3) / 2 * a;
        double r = Math.sqrt(3) / 6 * a;
        double R = Math.sqrt(3) / 3 * a;

        System.out.println("Площадь = " + area);
        System.out.println("Высота = " + height);
        System.out.println("r (вписанная) = " + r);
        System.out.println("R (описанная) = " + R);
    }
}