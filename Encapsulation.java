
class Employee {

    private String name;
    private int age;
    private double salary;

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            System.out.println("Invalid name");
        }
    }

    public void setAge(int age) {
        if (age >= 18)
            this.age = age;
        else
            System.out.println("Invalid age");
    }

    public void setSalary(double salary) {
        if (salary >= 0)
            this.salary = salary;
        else
            System.out.println("Invalid salary");
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getSalary() {
        return salary;
    }
}

public class Encapsulation {
    public static void main(String[] args) {

        Employee e = new Employee();

        e.setName("Jubaid");
        e.setAge(25);
        e.setSalary(35000.0);

        System.out.println("Name: " + e.getName());
        System.out.println("Age: " + e.getAge());
        System.out.println("Salary: " + e.getSalary());
    }
}


