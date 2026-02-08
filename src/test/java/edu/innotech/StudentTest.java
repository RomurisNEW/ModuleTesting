package edu.innotech;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


public class StudentTest {

    @Test
    void testCheckMarkIncapsulate() {
        Student student = new Student("Roman");
        student.addMark(5);

        student.getMarks().add(2);

        assertEquals(1, student.getMarks().size());
        assertEquals(5, student.getMarks().get(0));
    }

    @Test
    void testCheckMarks(){
        Student student = new Student("Kolya");
        student.addMark(3);

        assertEquals(1, student.getMarks().size());
        assertEquals(3, student.getMarks().get(0));
    }

    @Test
    void testCheckName(){
        Student student = new Student("Olga");
        student.setName("Anna");

        assertEquals("Anna", student.getName());
    }

    @Test
    void testAddInvalidMark(){
        Student student = new Student("Evgen");

        assertThrows(IllegalArgumentException.class, () -> student.addMark(6));
    }
}
