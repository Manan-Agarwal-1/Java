public class Basic_3 {
    public static void main(String[] args) {

        //Arithimatic Operator

        int solvedThisWeek = 25;
        int solvedLastWeek = 15;
        int total = solvedThisWeek + solvedLastWeek;
        int difference = solvedThisWeek - solvedLastWeek;
        int projected = solvedThisWeek * 4;
        int average = solvedThisWeek / 7;
        int remainder = solvedThisWeek % 7;
        System.out.println(total);
        System.out.println(difference);
        System.out.println(projected);
        System.out.println(average);
        System.out.println(remainder);

                //Relational Operator

                int currentStreak = 45;
                int targetStreak = 50;
                System.out.println(currentStreak == targetStreak);
                System.out.println(currentStreak != targetStreak);
                System.out.println(currentStreak > targetStreak);
                System.out.println(currentStreak < targetStreak);
                System.out.println(currentStreak >= targetStreak);
                System.out.println(currentStreak <= targetStreak);

                //Logical Operator

                boolean completedDSA = true;
                boolean completedCore = false;
                System.out.println(completedDSA && completedCore);
                System.out.println(completedDSA || completedCore);
                System.out.println(!completedCore);

                //Assignment Operator

                int ratingPoints = 100;
                ratingPoints += 20;  // ratingPoints = ratingPoints + 20
                System.out.println(ratingPoints);
                ratingPoints -= 10;  // ratingPoints = ratingPoints - 10
                System.out.println(ratingPoints);
                ratingPoints *= 2;   // ratingPoints = ratingPoints * 2
                System.out.println(ratingPoints);
                ratingPoints /= 4;   // ratingPoints = ratingPoints / 4
                System.out.println(ratingPoints);
                ratingPoints %= 30;  // ratingPoints = ratingPoints % 30
                System.out.println(ratingPoints);

                //Unary Operator

                int activeUsers = 100;
                int prefix = ++activeUsers;
                // AU on inc -> 101
                // copied to prefix so prefix -> 101
                int postfix = activeUsers++;
                // AU = 101
                // Use first , copy in postfix , postfix ->101
                //then inc took place , AU -> 102

                System.out.println(prefix);
                // 101
                System.out.println(postfix);
                //101
                System.out.println(activeUsers);
                //102

    }
}