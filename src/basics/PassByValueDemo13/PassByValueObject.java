package basics.PassByValueDemo13;

class Employee {
    String name;
}

public class PassByValueObject {

    public static void changeEmployee(Employee e) {
        e = new Employee();
        e.name = "Rahul";
    }

    static void main(String[] args) {
        Employee emp = new Employee();
        emp.name = "Pradeep";

        changeEmployee(emp);

        System.out.println(emp.name);
    }
}
