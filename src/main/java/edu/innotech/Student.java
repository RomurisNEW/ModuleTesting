package edu.innotech;

import lombok.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

@ToString
@EqualsAndHashCode
public class Student {

    @Setter
    StudentRepo repo;

    @Getter
    @Setter
    private String name;
    private List<Integer> marks = new ArrayList<>();

    public Student(String name) {
        this.name = name;
    }

    public void addMark(int mark) {
        if (mark < 2 || mark > 5) throw new IllegalArgumentException("wrong mark" + mark);
        marks.add(mark);
    }

    public List<Integer> getMarks() {
        return new ArrayList<>(marks);
    }

    @SneakyThrows
    public int raiting() {
        return repo.getRaintingForGradeSum(
        marks.stream()
                .mapToInt(x -> x)
                .sum()
        );
    }
}
