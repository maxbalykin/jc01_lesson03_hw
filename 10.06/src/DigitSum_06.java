public class DigitSum_06 {
        public static void main(String[] args) {
            int number = 1234;

            if (number >= 1000 && number <= 9999) {
                int result = (number % 10) *
                        ((number / 10) % 10) *
                        ((number / 100) % 10) *
                        ((number / 1000) % 10);

                System.out.println("Произведение цифр = " + result);
            } else {
                System.out.println("Число не является четырехзначным!");
            }
        }
    }




