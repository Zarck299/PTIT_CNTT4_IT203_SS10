package Bai5;

abstract class Employee {
    protected String name;
    protected double baseSalary;

    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }
    public abstract double calculateSalary();
}
interface BonusCalculator {
    double getBonus();
}
class OfficeStaff extends Employee {
    public OfficeStaff(String name, double baseSalary) {
        super(name, baseSalary);
    }
    @Override
    public double calculateSalary() {
        return baseSalary;
    }
}
class Manager extends Employee implements BonusCalculator {

    private double bonus;

    public Manager(String name, double baseSalary, double bonus) {
        super(name, baseSalary);
        this.bonus = bonus;
    }

    @Override
    public double getBonus() {
        return bonus;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + getBonus();
    }
}

public class Main {
    public static void main(String[] args) {

        Employee staff = new OfficeStaff("Nguyễn Văn A", 8000000);
        Employee manager = new Manager("Trần Thị B", 15000000, 5000000);

        System.out.println("=== BẢNG LƯƠNG NHÂN VIÊN ===");

        printSalary(staff);
        printSalary(manager);
    }

    public static void printSalary(Employee e) {
        System.out.println("Tên: " + e.name);
        System.out.println("Lương cơ bản: " + e.baseSalary);

        if (e instanceof BonusCalculator) {
            BonusCalculator b = (BonusCalculator) e;
            System.out.println("Thưởng KPI: " + b.getBonus());
        } else {
            System.out.println("Thưởng KPI: Không có");
        }

        System.out.println("Lương cuối cùng: " + e.calculateSalary());
        System.out.println("----------------------------");
    }
}