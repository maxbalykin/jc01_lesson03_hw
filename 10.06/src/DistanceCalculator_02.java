public class DistanceCalculator_02 {
    public static void main(String[] args) {

        double x1 = 2.0;
        double y1 = 3.0;

        double x2 = 6.0;
        double y2 = 7.0;

        double distance = Math.sqrt((x2 - x1) * (x2 - x1) + (y2 - y1) * (y2 - y1));

        System.out.println("Расстояние между точками = " + distance);
    }
}