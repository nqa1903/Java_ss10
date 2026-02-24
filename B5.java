public class B5 {
    public static void main(String[] args) {
        Employee staff = new OfficeStaff("Lan", 8000);
        Employee manager = new Manager("Minh", 12000, 3000);

        printSalary(staff);
        printSalary(manager);
    }

    static void printSalary(Employee e) {
        double bonus = 0;
        if (e instanceof BonusCalculator) {
            bonus = ((BonusCalculator) e).getBonus();
        }
        System.out.println("Tên: " + e.name);
        System.out.println("Lương cơ bản: " + e.baseSalary);
        System.out.println("Thưởng: " + bonus);
        System.out.println("Tổng lương: " + e.calculateSalary());
        System.out.println();
    }
}

abstract class Employee {
    protected String name;
    protected double baseSalary;

    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    abstract double calculateSalary();
}

interface BonusCalculator {
    double getBonus();
}

class OfficeStaff extends Employee {
    public OfficeStaff(String name, double baseSalary) {
        super(name, baseSalary);
    }

    double calculateSalary() {
        return baseSalary;
    }
}

class Manager extends Employee implements BonusCalculator {
    private double bonus;

    public Manager(String name, double baseSalary, double bonus) {
        super(name, baseSalary);
        this.bonus = bonus;
    }

    public double getBonus() {
        return bonus;
    }

    double calculateSalary() {
        return baseSalary + getBonus();
    }
}