package java8Programs;

import java.util.Comparator;
import java.util.TreeSet;

public class Compare {

    static void main() {

        Emp e1 = new Emp(1, 1000, "Pradeep");
        Emp e2 = new Emp(2, 2000, "Kasi");
        Emp e3 = new Emp(3, 2000, "Jalla");

        TreeSet<Emp> tComparable = new TreeSet<>();
        tComparable.add(e1);
        tComparable.add(e2);
        tComparable.add(e3);
        System.out.println(tComparable);

        TreeSet<Emp> tComparator = new TreeSet<Emp>(new MyComparator());
        tComparator.add(e1);
        tComparator.add(e2);
        tComparator.add(e3);
        System.out.println(tComparator);


        Stu s1 = new Stu(1, 1000, "Pradeep");
        Stu s2 = new Stu(2, 2000, "Kasi");
        Stu s3 = new Stu(3, 2000, "Jalla");
        TreeSet<Stu> tConstructor = new TreeSet<>(Comparator.comparingInt(Stu::getSalary).thenComparing(Stu::getName));
        tConstructor.add(s1);
        tConstructor.add(s2);
        tConstructor.add(s3);
        System.out.println(tConstructor);

    }
}

class MyComparator implements Comparator {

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

    public Emp(int id, int salary, String name) {
        this.id = id;
        this.salary = salary;
        this.name = name;
    }

    public Emp() {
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
        return "Emp{" + "id=" + id + ", salary=" + salary + ", name='" + name + '\'' + '}';
    }

    @Override
    public int compareTo(Emp o) {
        return -Integer.compare(this.salary, o.salary);
    }
}

class Stu {
    private int id;
    private int salary;
    private String name;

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

    public Stu(int id, int salary, String name) {
        this.id = id;
        this.salary = salary;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Stu{" + "id=" + id + ", salary=" + salary + ", name='" + name + '\'' + '}';
    }
}
