package edu.innotech;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

@ToString
@EqualsAndHashCode
public class Student {
    @Setter
    private StudentRepo repo;
    @Setter
    private GradeChecker gradeChecker;
    @Getter
    @Setter
    private String name;
    private List<Integer> grades = new ArrayList<>();

    public Student(String name) {
        this.name = name;
    }

    public List<Integer> getGrades() {
        return new ArrayList<>(grades);
    }

    @SneakyThrows
    public void addGrade(int grade) {
        if(!gradeChecker.checkGrade(grade)){
            throw new IllegalArgumentException(grade + " некорректная оценка");
        }

        grades.add(grade);
    }

    @SneakyThrows
    public int raiting() {
        return repo.getRaintingForGradeSum(
                grades.stream()
                        .mapToInt(x -> x)
                        .sum()
        );
    }
}