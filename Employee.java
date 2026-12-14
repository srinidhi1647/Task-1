class Employee {

    private String name;
    private int salary;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public int getSalary() {
        return salary;
    }

    public static void main(String[] args) {

        Employee e = new Employee();

        e.setName("Srinidhi");
        e.setSalary(25000);

        System.out.println(e.getName());
        System.out.println(e.getSalary());
    }
}
