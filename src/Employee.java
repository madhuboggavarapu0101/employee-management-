public class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;

    public Employee(){
    }

    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }
//        @Override
//    public String toString() {
//        return "Employee{" +
//                "id=" + id +
//                ", name='" + name + '\'' +
//                ", Department='" + department + '\'' +
//                ", salary=" + salary +
//                '}';
//    }

    public void displayEmployee(){
        System.out.println("Employee ID: " + id);
        System.out.println("Employee name: " + name);
        System.out.println("Department name: " + department);
        System.out.println("Salary: " + salary);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}
