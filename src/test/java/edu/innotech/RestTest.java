package edu.innotech;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.*;

public class RestTest {

    @BeforeEach
    public void addStudent() {
        RestAssured.given()
                .baseUri("http://localhost:8080/student/")
                .contentType(ContentType.JSON)
                .body("""
                        {
                        "id": 1,
                        "name": "Ivan",
                        "marks": [4, 3, 3, 5]
                        }
                        """)
                .when()
                .post();

        RestAssured.given()
                .baseUri("http://localhost:8080/student/")
                .contentType(ContentType.JSON)
                .body("""
                        {
                        "id": 2,
                        "name": "Kirill",
                        "marks": [4, 4, 5, 5]
                        }
                        """)
                .when()
                .post();
    }

    @AfterEach
    public void deleteStudent() {
        RestAssured.given()
                .baseUri("http://localhost:8080/student/1")
                .when()
                .delete();

        RestAssured.given()
                .baseUri("http://localhost:8080/student/2")
                .when()
                .delete();
    }

    @Test
    @DisplayName("Тест 1 - GET запрос существующего студента по ID")
    public void getStudentAccessRequest() {
        int id = 1;
        Student st = RestAssured.given()
                .baseUri("http://localhost:8080/student/" + id)
                .contentType(ContentType.JSON)
                .when().get().then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .extract().as(Student.class);
        System.out.println(st);
    }

    @Test
    @DisplayName("Тест 2 - GET запрос несуществуюшего студента по ID")
    public void getStudentNotAccessRequest() {
        int id = 100;
        RestAssured.given()
                .baseUri("http://localhost:8080/student/" + id)
                .contentType(ContentType.JSON)
                .when().get().then()
                .statusCode(404)
                .body(Matchers.blankOrNullString());
    }

    @Test
    @DisplayName("Тест 3 - POST запрос с созданием студента")
    public void postAddNewStudent() {
        RestAssured.given()
                .baseUri("http://localhost:8080/student/")
                .contentType(ContentType.JSON)
                .body("""
                        {
                            "id": 2,
                            "name": "Roman",
                            "marks": [ 2, 4, 5
                            ]
                        }
                        """)
                .when().post().then()
                .statusCode(201);

        RestAssured.given()
                .baseUri("http://localhost:8080/student/2")
                .when().get().then()
                .statusCode(200)
                .body("name", Matchers.equalTo("Roman"));
    }

    @Test
    @DisplayName("Тест 4 - POST запрос обнолвения студента, если студент с таким ID ранее был")
    public void postUpdateStudent() {
        RestAssured.given()
                .baseUri("http://localhost:8080/student/")
                .contentType(ContentType.JSON)
                .body("""
                        {
                            "id": 2,
                            "name": "Roman",
                            "marks": [ 2, 4, 5, 5, 5, 3
                            ]
                        }
                        """)
                .when().post().then()
                .statusCode(201);

    }

    @Test
    @DisplayName("Тест 5 - POST добавление студента без ID")
    public void postAddStudentWithoutId() {
        int id = RestAssured.given()
                .baseUri("http://localhost:8080/student/")
                .contentType(ContentType.JSON)
                .body("""
                        {
                            "name": "Roman",
                            "marks": [ 2, 2, 2
                            ]
                        }
                        """)
                .when().post().then()
                .statusCode(201)
                .extract().as(int.class);
        System.out.println(id);

        RestAssured.given()
                .baseUri("http://localhost:8080/student/" + id)
                .when()
                .delete();

    }

    @Test
    @DisplayName("Тест 6 - POST ошибка добавления студента без имени (name = null)")
    public void postNameNull() {
        RestAssured.given()
                .baseUri("http://localhost:8080/student/")
                .contentType(ContentType.JSON)
                .body("""
                        {
                        "id": 2,
                        "name": null,
                        "marks": [2, 4, 5]
                        }
                        """)
                .when().post().then()
                .statusCode(400);
    }

    @Test
    @DisplayName("Тест 7 - DELETE удаление студента с реальным ID")
    public void deleteValidStudent() {
        RestAssured.given()
                .baseUri("http://localhost:8080/student/1")
                .when().delete().then()
                .statusCode(200);
    }

    @Test
    @DisplayName("Тест 8 - DELETE удаление несуществующего студента")
    public void deleteNotValidIdStudent() {
        deleteStudent();
        RestAssured.given()
                .baseUri("http://localhost:8080/student/1")
                .when().delete().then()
                .statusCode(404);
    }

    @Test
    @DisplayName("Тест 9 - GET/topStudent, студентов нет в базе")
    public void getTopStudentEmpty() {
        deleteStudent();
        RestAssured.given()
                .baseUri("http://localhost:8080/topStudent")
                .when().get().then()
                .statusCode(200)
                .body(Matchers.blankOrNullString());
    }

    @Test
    @DisplayName("Тест 10 - GET/topStudent, ни у одного студента нет оценок")
    public void getTopStudentEmptyMarks() {
        deleteStudent();
        RestAssured.given()
                .baseUri("http://localhost:8080/student")
                .contentType(ContentType.JSON)
                .body("""
                        {
                        "id": 2,
                        "name": "Alex",
                        "marks": []
                        }
                        """)
                .when().post().then()
                .statusCode(201);

        RestAssured.given()
                .baseUri("http://localhost:8080/student")
                .contentType(ContentType.JSON)
                .body("""
                        {
                        "id": 3,
                        "name": "Peter",
                        "marks": []
                        }
                        """)
                .when().post().then()
                .statusCode(201);

        RestAssured.given()
                .baseUri("http://localhost:8080/topStudent")
                .when().get().then()
                .statusCode(200)
                .body(Matchers.blankOrNullString());
    }

    @Test
    @DisplayName("Тест 11 - GET/topStudent максимальная оценка, либо оценок больше всего")
    public void getTopStudentMaxSumMarks() {
        RestAssured.given()
                .baseUri("http://localhost:8080/student")
                .contentType(ContentType.JSON)
                .body("""
                        {
                        "id": 23,
                        "name": "Roman",
                        "marks": [5,5,5]
                        }
                        """)
                .when().post();

        Student[] student = RestAssured.given()
                .baseUri("http://localhost:8080/topStudent")
                .when().get().then()
                .statusCode(200)
                .extract().as(Student[].class);

        Assertions.assertEquals(1, student.length);
        Assertions.assertEquals(23, student[0].getId());
        Assertions.assertNotNull(student[0].name);


        RestAssured.given()
                .baseUri("http://localhost:8080/student/23")
                .when().delete();
    }

    @Test
    @DisplayName("Тест 12 - GET/topStudent несколько студентов с одинаковым средним баллом")
    public void getTopStudent() {

        RestAssured.given()
                .baseUri("http://localhost:8080/student")
                .contentType(ContentType.JSON)
                .body("""
                        {
                        "id": 3,
                        "name": "Roman",
                        "marks": [5,4,5,4]
                        }
                        """)
                .when().post();

        Student[] student = RestAssured.given()
                .baseUri("http://localhost:8080/topStudent")
                .when().get().then()
                .statusCode(200)
                .extract().as(Student[].class);

        Assertions.assertEquals(2, student.length);
        Assertions.assertTrue(student[0].getId() == 2 || student[0].getId() == 3);
        Assertions.assertTrue(student[1].getId() == 2 || student[1].getId() == 3);
        Assertions.assertNotNull(student[0].getName());
        Assertions.assertNotNull(student[0].getMarks());
        Assertions.assertNotNull(student[1].getName());
        Assertions.assertNotNull(student[1].getMarks());

        RestAssured.given()
                .baseUri("http://localhost:8080/student/3")
                .when().delete();
    }
}





















//    @Test
//    @SneakyThrows
//    public void MyTest() {
//        int id = 1;
//        Student st1 = new Student();
//        ObjectMapper mapper = new ObjectMapper();
//        Student st = RestAssured.given()
//                .baseUri("http://localhost:8080/student/" + id)
//                .contentType(ContentType.JSON)
//                .body(mapper.writeValueAsBytes(st1))
//                .when().get().then()
//                .statusCode(200)
//                .contentType(ContentType.JSON)
//                .body("id", Matchers.equalTo(id))
//                .extract().as(Student.class);
//        System.out.println(st);
//
//        String json = mapper.writeValueAsString(st1);
//        JsonPath jsonPath = new JsonPath(json);
//        id = jsonPath.getInt("id");
//        System.out.println(id);
//    }