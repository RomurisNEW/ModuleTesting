//package edu.innotech;
//
//import org.junit.jupiter.api.*;
//import org.junit.jupiter.params.ParameterizedTest;
//import org.junit.jupiter.params.provider.MethodSource;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//
//public class StudentTest {
//
//    @Test
//    @DisplayName("Проверка инкапсуляции при добавлении оценки")
//    void testCheckEncapsulation() {
//        Student st = new Student("Roman");
//        st.addGrade(5);
//
//        st.getGrades().add(66);
//
//        assertEquals(1, st.getGrades().size());
//        assertEquals(5, st.getGrades().get(0));
//    }
//
//    @Test
//    @DisplayName("Добавление корректной оценки")
//    void testCheckValidGrades() {
//        Student st = new Student("Roman");
//        st.addGrade(4);
//        st.addGrade(3);
//
//        assertEquals(2, st.getGrades().size());
//        assertEquals(4, st.getGrades().get(0));
//        assertEquals(3, st.getGrades().get(1));
//    }
//
//    @DisplayName("Добавление корректной оценки (все доступные варианты)")
//    @RepeatedTest(value = 4, name = "корректная оценка добавлена")
//    void testCheckValidAllGrades(RepetitionInfo repetitionInfo) {
//        Student st = new Student("Roman");
//        int count = repetitionInfo.getCurrentRepetition() + 1;
//        st.addGrade(count);
//        Assertions.assertEquals(st.getGrades().get(0), count);
//    }
//
//    @Test
//    @DisplayName("Проверка изменения имени")
//    void testCheckRaname(){
//        Student st = new Student("Ivan");
//        st.setName("Roman");
//
//        assertEquals("Roman", st.getName());
//    }
//
//    @Test
//    @DisplayName("Одинаковые студенты с одинаковыми оценками")
//    void testCheckNameWithGrades(){
//        Student st1 = new Student("Ivan");
//        Student st2 = new Student("Ivan");
//
//        st1.addGrade(5);
//        st2.addGrade(5);
//
//        assertEquals(st1, st2);
//    }
//
//    @ParameterizedTest(name = "Добавление неверных оценок")
//    @MethodSource("edu.innotech.GradesGenerator#invalidGrades")
//    void gradesNotInRange(int x){
//        Student st = new Student("Roman");
//        assertThrows(IllegalArgumentException.class, () -> st.addGrade(x));
//    }
//
//    @Test
//    @DisplayName("Сверка разных студентов")
//    void testNotEqualsDifferentStudents (){
//        Student st1 = new Student("Roman");
//        Student st2 = new Student("Roman");
//        st1.addGrade(5);
//        st2.addGrade(4);
//        assertNotEquals(st1, st2);
//
//        Student st3 = new Student("Ivan");
//        Student st4 = new Student("Anna");
//        st3.addGrade(2);
//        st4.addGrade(2);
//        assertNotEquals(st3, st4);
//
//    }
//
//    @Test
//    @DisplayName("Студенты не равны")
//    void testNotEquals(){
//        Student st1 = new Student("Roman");
//        Student st2 = new Student("Alex");
//        assertNotEquals(st1, st2);
//    }
//
//    @Test
//    @DisplayName("Студенты равны, оценки разные")
//    void testNotEqualsGradesAndStudentEquals(){
//        Student st1 = new Student("Roman");
//        Student st2 = new Student("Roman");
//        st1.addGrade(2);
//        st2.addGrade(3);
//        assertNotEquals(st1, st2);
//    }
//
//    @Test
//    @DisplayName("Проверка имени с самим собой")
//    void equalsSameObject(){
//        Student st = new Student("Roman");
//        assertTrue(st.equals(st));
//    }
//
//    @Test
//    @DisplayName("Проверка на с другим классом")
//    void equalsDifferentClass(){
//        Student st = new Student("Roman");
//        assertFalse(st.equals("Roman"));
//    }
//
//    @Test
//    @DisplayName("Проверка на null")
//    void equalsNull(){
//        Student st = new Student("Roman");
//        assertFalse(st.equals(null));
//    }
//
//
//    @Test
//    @DisplayName("Проверка хэшкодов")
//    void testEqualsHashCode(){
//        Student st1 = new Student("Roman");
//        Student st2 = new Student("Roman");
//        assertEquals(st1.hashCode(), st2.hashCode());
//    }
//}
