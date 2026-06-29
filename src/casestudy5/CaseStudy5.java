package casestudy5;

public class CaseStudy5 {

    public static void main(String[] args) {

        Employee[] employees = new Employee[4];

        employees[0] = new SalariedEmployee(1000, "Ali", "Ahmed", "111");
        employees[1] = new HourlyEmployee(50, 45, "Sara", "Mohammed", "222");
        employees[2] = new CommissionEmployee(5000, 0.1, "Khalid", "Saleh", "333");
        employees[3] = new BasePlusCommissionEmployee(300, 4000, 0.2, "Nora", "Ali", "444");

        for (Employee emp : employees) {

            System.out.println(emp);
            System.out.println("Earnings: " + emp.earnings());
            if (emp instanceof BasePlusCommissionEmployee) {
                BasePlusCommissionEmployee bEmp = (BasePlusCommissionEmployee) emp;

                double newSalary = bEmp.getBaseSalary()+(bEmp.getBaseSalary() * 0.10);
                bEmp.setBaseSalary(newSalary);

                System.out.println("Base salary increased by 10%");
                System.out.println("New Earnings: " + bEmp.earnings());
            }
            
            
            
            
            
            
            System.out.println("Class: " + emp.getClass().getSimpleName());

            System.out.println("----------------------");
        }
    }
}
































