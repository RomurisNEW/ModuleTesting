package edu.innotech;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

@DisplayName("Тест моки")
public class MockTests {

    @Test
    @DisplayName("Проверка корректной оценки")
    void testAddCorrectGrade() {
        Student student = new Student("Roman");

        GradeChecker checker = Mockito.mock(GradeChecker.class);
        Mockito.when(checker.checkGrade(4)).thenReturn(true);

        student.setGradeChecker(checker);
        student.addGrade(4);

        Assertions.assertEquals(1, student.getGrades().size());
        Assertions.assertEquals(4, student.getGrades().get(0));

    }

    @Test
    @DisplayName("Проверка некорректной оценки")
    void testAddInncorrectGrade() {
        Student student = new Student("Roman");

        GradeChecker checker = Mockito.mock(GradeChecker.class);
        Mockito.when(checker.checkGrade(99)).thenReturn(false);

        student.setGradeChecker(checker);

        Assertions.assertThrows(
                IllegalArgumentException.class, () -> student.addGrade(99)
        );

        Assertions.assertEquals(0, student.getGrades().size());
    }

    @Test
    @DisplayName("Рейтинг студента")
    public void testRaiting() {
        Student student = new Student("Roman");

        GradeChecker checker = Mockito.mock(GradeChecker.class);
        Mockito.when(checker.checkGrade(5)).thenReturn(true);

        StudentRepo repo = Mockito.mock(StudentRepo.class);
        Mockito.when(repo.getRaintingForGradeSum(5))
                .thenReturn(10);

        student.setGradeChecker(checker);
        student.setRepo(repo);
        student.addGrade(5);

        Assertions.assertEquals(10, student.raiting());
    }
}
