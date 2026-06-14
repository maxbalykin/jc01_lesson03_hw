public class Cube_08 {
    public static void main(String[] args) {

        double a = 5.0;

        double faceArea = Math.pow(a, 2);
        double totalArea = 6 * Math.pow(a, 2);
        double volume = Math.pow(a, 3);

        System.out.println("Площадь грани = " + faceArea);
        System.out.println("Площадь полной поверхности = " + totalArea);
        System.out.println("Объем куба = " + volume);
    }
}