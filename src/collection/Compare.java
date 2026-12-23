package collection;

import java.util.Comparator;
import java.util.TreeSet;

public class Compare {

    static void main() {

        Employe e1 = new Employe(1, 1000, "Pradeep");
        Employe e2 = new Employe(2, 2000, "Kasi");
        Employe e3 = new Employe(3, 2000, "Jalla");

        TreeSet<Employe> tComparable = new TreeSet<>();
        tComparable.add(e1);
        tComparable.add(e2);
        tComparable.add(e3);
        System.out.println(tComparable);

        TreeSet<Employe> tComparator = new TreeSet<Employe>(new MyComparator());
        tComparator.add(e1);
        tComparator.add(e2);
        tComparator.add(e3);
        System.out.println(tComparator);


        Student s1 = new Student(1, 1000, "Pradeep");
        Student s2 = new Student(2, 2000, "Kasi");
        Student s3 = new Student(3, 2000, "Jalla");
        TreeSet<Student> tConstructor = new TreeSet<>(Comparator.comparingInt(Student::getSalary).thenComparing(Student::getName));
        tConstructor.add(s1);
        tConstructor.add(s2);
        tConstructor.add(s3);
        System.out.println(tConstructor);

    }
}

class MyComparator implements Comparator {

    @Override
    public int compare(Object o1, Object o2) {
        Employe p1 = (Employe) o1;
        Employe p2 = (Employe) o2;

        if (p1.getSalary() > p2.getSalary()) return 1;
        else if (p1.getSalary() < p2.getSalary()) return -1;
        else return p1.getName().compareTo(p2.getName());
    }
}

class Employe implements Comparable<Employe> {

    private int id;
    private int salary;
    private String name;

    public Employe(int id, int salary, String name) {
        this.id = id;
        this.salary = salary;
        this.name = name;
    }

    public Employe() {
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
        return "Employe{" +
                "id=" + id +
                ", salary=" + salary +
                ", name='" + name + '\'' +
                '}';
    }

    @Override
    public int compareTo(Employe o) {
        return -Integer.compare(this.salary, o.salary);
    }
}

class Student {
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

    public Student(int id, int salary, String name) {
        this.id = id;
        this.salary = salary;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student{" + "id=" + id + ", salary=" + salary + ", name='" + name + '\'' + '}';
    }
}
