public class TriangleCalculator_01 {


    public static void main(String[] args) {

        double a=3.0;
        double b=5.0;
        double area;
        double perimeter;

        area = 0.5 * a * b;
        perimeter = a + b + Math.sqrt(a * a + b * b);

        System.out.println("Площадь = " + area);
        System.out.println("Периметр = " + perimeter);

    }
}