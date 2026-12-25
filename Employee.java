public class Employee {
    String name;
    double salary;
    int workHours;
    int hireYear;

    Employee(String name, double salary, int workHours, int hireYear) {
        this.name = name;
        this.salary = salary;
        this.workHours = workHours;
        this.hireYear = hireYear;
    }

    double tax() {
        return salary > 1000 ? salary * 0.03 : 0;
    }

    double bonus() {
        return workHours > 40 ? (workHours - 40) * 30 : 0;
    }

    double raiseSalary() {
        int yil = 2021 - hireYear;
        if (yil < 10) return salary * 0.05;
        if (yil < 20) return salary * 0.10;
        return salary * 0.15;
    }

    @Override
    public String toString() {
        double netMaas = salary - tax() + bonus();
        return "Adı : " + name
                + "\nMaaşı : " + salary
                + "\nÇalışma Saati : " + workHours
                + "\nBaşlangıç Yılı : " + hireYear
                + "\nVergi : " + tax()
                + "\nBonus : " + bonus()
                + "\nMaaş Artışı : " + raiseSalary()
                + "\nVergi ve Bonuslar ile birlikte maaş : " + netMaas
                + "\nToplam Maaş : " + (netMaas + raiseSalary());
    }

    public static void main(String[] args) {
        System.out.println(new Employee("kemal", 2000, 45, 1985));
    }
}
