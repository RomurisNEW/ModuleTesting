//package edu.innotech;
//
//import org.junit.jupiter.api.*;
//import org.junit.jupiter.api.extension.BeforeEachCallback;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.junit.jupiter.api.extension.ExtensionContext;
//import org.junit.jupiter.params.ParameterizedTest;
//import org.junit.jupiter.params.provider.MethodSource;
//import org.mockito.Mockito;
//
//public class Tests {
//
//    @Test
//    public void testRaiting(){
//        Student stud = new Student("vasia");
//        stud.addMark(4);
//        StudentRepo repo = Mockito.mock(StudentRepo.class);
//        stud.setRepo(repo);
//        Mockito.when(repo.getRaintingForGradeSum(Mockito.anyInt()))
//                        .thenReturn(10);
//
//        Assertions.assertEquals(10, stud.raiting());
//    }
//
//    @RepeatedTest(value = 4, name = "Корректные оценки добавляются в список оценок")
//    public void marksInRange(RepetitionInfo repetitionInfo) {
//        Student stud = new Student("vasia");
//        int num = repetitionInfo.getCurrentRepetition() + 1;
//        stud.addMark(num);
//        Assertions.assertEquals(stud.getMarks().get(0), num);
//    }
//
//    @ParameterizedTest(name = "Добавление неверных оценок кидает исключение")
//    @MethodSource("edu.innotech.MarksGenerator#ints")
//    public void marksNotInRange(int x) {
//        Student stud = new Student("vasia");
//        Assertions.assertThrows(IllegalArgumentException.class, () -> stud.addMark(x));
//    }
//}
//
//class EducationExtention implements BeforeEachCallback{
//
//    @Override
//    public void beforeEach(ExtensionContext context) throws Exception {
//        System.out.println("tests extention");
//    }
//}