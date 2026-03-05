public class SwitchUpdate {
    public static void main(String[] args) {
       var day = 6; // int day=6

       String s1= switch (day) {
            case 1, 2, 3, 4, 5 -> "Weekday";
            case 6, 7 -> "Weekend";
            default -> "No Day";
        };

        System.out.println(s1);


        /*
         * String result= switch (day) {
         * case 1 -> "Monday";
         * case 2 -> "Tuesday";
         * case 3 -> "Wednesday";
         * case 4 -> "Thursday";
         * case 5 -> "Friday";
         * case 6 -> "Saturday";
         * default -> "No Day";
         * };
         * System.out.println(result);
         */

        /*
         * switch (day) {
         * 
         * case 1 -> System.out.println("Monday");
         * case 2 -> System.out.println("Tuesday");
         * case 3 -> System.out.println("Wednesday");
         * case 4 -> System.out.println("Thursday");
         * case 5 -> System.out.println("Friday");
         * case 6 -> System.out.println("Saturday");
         * default -> System.out.println("No Day");
         * }
         */
    }
}