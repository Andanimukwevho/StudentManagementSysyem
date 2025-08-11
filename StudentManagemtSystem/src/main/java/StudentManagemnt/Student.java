package StudentManagemnt;

import java.util.ArrayList;
import java.util.List;

public class Student {

    private String id;
    private String name;
    private int age;
    private List<Double> grades = new ArrayList<>();

    public Student(String id, String name, int age) {
        id = id;
        this.name = name;
        this.age = age;

    }

    public String getId() {
        return id;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Double> getGrades() {
        return grades;
    }

    public void addGrade(double grade) {
        grades.add(grade);
    }

    public double calculateAverage() {

        if (grades.isEmpty()) return 0.0;
        double sum = 0;

        for (double g : grades) sum += g;

        return sum / grades.size();
    }

    @Override
    public String toString() {
        return "Student{" +
                "Id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", grades=" + grades +
                '}';
    }
}

