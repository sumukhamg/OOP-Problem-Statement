package employee_salary_calculation;

public class App {

    public static void main(String[] args) {
        FulltimeEmployee fe1 = new FulltimeEmployee(10000);
        PartTimeEmployee pe1 = new PartTimeEmployee(5000);
        fe1.calculateSalary();
        pe1.calculateSalary();
    }
}
