public class Homework {
    public static void main(String[] args) {
        double[] nums = {3.14, 2.71, -1.5, 4.2, -3.3,
                        0.5, -7.8, 6.6, -2.4, 8.9,
                        -0.9, 1.1, -4.4, 9.9, -5.5};

        double mean = 0.0;
        double count = 0;
        boolean t = false;
        for (double e : nums) {
            if (!t && e < 0) t = true;
            if (t && e > 0) {
                mean += e;
                count++;
            }
        }

        System.out.println(mean / count);
    }
}
