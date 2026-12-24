public class FizzBuzz {

    public static String generate(int n) {
        String result = "1";

        for (int i = 2; i <= n; i++) {
            result += ",";

            if (i % 3 == 0 && i % 5 == 0) {
                result += "FizzBuzz";
            } else if (i % 3 == 0) {
                result += "Fizz";
            } else if (i % 5 == 0) {
                result += "Buzz";
            } else {
                result += i;
            }
        }

        return result;
    }
}