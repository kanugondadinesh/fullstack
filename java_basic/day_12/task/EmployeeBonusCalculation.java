class EmployeeBonus {

    double calculateBonus(double salary, String rating) {

        if (rating.equals("A")) {

            return salary * 0.20;

        } else if (rating.equals("B")) {

            return salary * 0.10;

        } else {

            return salary * 0.05;

        }

    }

    double calculateBonus(double salary, int experience) {

        if (experience >= 5) {

            return salary * 0.15;

        } else {

            return salary * 0.05;

        }

    }

    double calculateBonus(double salary, String rating, int experience) {

        double bonus = calculateBonus(salary, rating);

        if (experience >= 5) {

            bonus = bonus + (salary * 0.10);

        }

        return bonus;

    }

}

public class EmployeeBonusCalculation {

    public static void main(String[] args) {

        EmployeeBonus eb = new EmployeeBonus();

        System.out.println("Bonus by Rating: " + eb.calculateBonus(50000, "A"));

        System.out.println("Bonus by Experience: " + eb.calculateBonus(50000, 6));

        System.out.println("Bonus by Rating & Experience: " + eb.calculateBonus(50000, "A", 6));

    }

}

