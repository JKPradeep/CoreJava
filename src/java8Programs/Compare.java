package java8Programs;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;

public class Compare {

    static void main(String[] args) {
        Emp emp1 = new Emp(1, 1000, "Pradeep");
        Emp emp2 = new Emp(2, 2000, "Kasi");
        Emp emp3 = new Emp(3, 2000, "Jalla");

        List<Emp> employees = new ArrayList<>();
        employees.add(emp1);
        employees.add(emp2);
        employees.add(emp3);

        // TreeSet uses Emp's natural ordering, defined by Comparable.
        TreeSet<Emp> employeesByNaturalOrder = new TreeSet<>();
//        employeesByNaturalOrder.add(emp1);
//        employeesByNaturalOrder.add(emp2);
//        employeesByNaturalOrder.add(emp3);
        employeesByNaturalOrder.addAll(employees);
        System.out.println("TreeSet using Comparable: " + employeesByNaturalOrder);

        // TreeSet uses MyComparator to sort employees by salary, then name.
        TreeSet<Emp> employeesByComparator = new TreeSet<>(new MyComparator());
        employeesByComparator.addAll(employees);
        System.out.println("TreeSet using MyComparator: " + employeesByComparator);

        // Stream sorted with a separate Comparator implementation.
        List<Emp> employeesSortedByComparator = employees.stream()
                .sorted(new MyComparator())
                .toList();
        System.out.println("Stream sorted using MyComparator: " + employeesSortedByComparator);

        // Stream sorted with a lambda expression.
        List<Emp> employeesSortedByLambda = employees.stream()
                .sorted((first, second) -> {
                    int salaryComparison =
                            Integer.compare(first.getSalary(), second.getSalary());

                    if (salaryComparison != 0) {
                        return salaryComparison;
                    }

                    return first.getName().compareTo(second.getName());
                })
                .toList();

        List<Emp> employeesSortedByLambda1 = employees.stream()
                .sorted((em1, em2) -> em1.getSalary() > em2.getSalary() ? 1
                                        : em1.getSalary() < em2.getSalary() ? -1
                                        : em1.getName().compareTo(em2.getName()))
                .toList();
        System.out.println("Stream sorted using a lambda: " + employeesSortedByLambda);

        // Stream sorted with Comparator factory methods and method references.
        List<Emp> employeesSortedByMethodReference = employees.stream()
                .sorted(Comparator.comparingInt(Emp::getSalary)
                        .thenComparing(Emp::getName))
                .toList();
        System.out.println("Stream sorted using method references: "
                + employeesSortedByMethodReference);

        // The same comparator logic written with lambda expressions.
        List<Emp> employeesSortedByComparatorLambda = employees.stream()
                .sorted(Comparator.comparingInt((Emp employee) -> employee.getSalary())
                        .thenComparing((Emp employee) -> employee.getName()))
                .toList();
        System.out.println("Stream sorted using comparator lambdas: "
                + employeesSortedByComparatorLambda);

        Stu student1 = new Stu(1, 1000, "Pradeep");
        Stu student2 = new Stu(2, 2000, "Kasi");
        Stu student3 = new Stu(3, 2000, "Jalla");

        // A comparator can be supplied directly when constructing a TreeSet.
        TreeSet<Stu> studentsBySalaryAndName = new TreeSet<>(
                Comparator.comparingInt(Stu::getSalary)
                        .thenComparing(Stu::getName));

        studentsBySalaryAndName.add(student1);
        studentsBySalaryAndName.add(student2);
        studentsBySalaryAndName.add(student3);

        System.out.println("Students sorted by salary and name: "
                + studentsBySalaryAndName);
    }
}

/**
 * Sorts employees by salary in ascending order, then by name in ascending order.
 */
class MyComparator implements Comparator<Emp> {

    @Override
    public int compare(Emp first, Emp second) {
        int salaryComparison = Integer.compare(first.getSalary(), second.getSalary());

        if (salaryComparison != 0) {
            return salaryComparison;
        }

        return first.getName().compareTo(second.getName());
    }
}

class MyComparator1 implements Comparator {

    @Override
    public int compare(Object o1, Object o2) {
        Emp p1 = (Emp) o1;
        Emp p2 = (Emp) o2;

        if (p1.getSalary() > p2.getSalary()) return 1;
        else if (p1.getSalary() < p2.getSalary()) return -1;
        else return p1.getName().compareTo(p2.getName());
    }
}


class Emp implements Comparable<Emp> {
    private int id;
    private int salary;
    private String name;

    /**
     * Natural ordering: salary descending.
     * Employees with the same salary compare as equal in this ordering.
     */
    @Override
    public int compareTo(Emp other) {
        return Integer.compare(other.salary, this.salary);
    }

    public Emp(int id, int salary, String name) {
        this.id = id;
        this.salary = salary;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Emp{" +
                "id=" + id +
                ", salary=" + salary +
                ", name='" + name + '\'' +
                '}';
    }
}

class Stu {
    private int id;
    private int salary;
    private String name;

    public Stu(int id, int salary, String name) {
        this.id = id;
        this.salary = salary;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Stu{" +
                "id=" + id +
                ", salary=" + salary +
                ", name='" + name + '\'' +
                '}';
    }
}