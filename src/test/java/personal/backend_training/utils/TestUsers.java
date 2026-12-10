package personal.backend_training.utils;

import personal.backend_training.entities.User;
import personal.backend_training.enums.Gender;

import java.time.LocalDate;

/// A list of different functions generating test users to avoid duplication
public class TestUsers {

    public static User testUser1() { return new User("jean83", LocalDate.of(1985, 1, 1), "france", Gender.MAN, "06 07 86 59 42"); }

    public static User testUser2() {
        return new User("Christine06", LocalDate.of(1986, 2, 2), "fr");
    }

    public static User testUser3() {
        return new User("S0PHIE59", LocalDate.of(1995, 3, 3), "France");
    }

    public static User testUserTooYoung() {
        return new User("googoogaga", LocalDate.now(), "France");
    }

    public static User testUserFuture()  { return new User("Marty", LocalDate.now().plusYears(1), "France"); }

    public static User testUserNotFrench() {
        return new User("JamesUSA", LocalDate.of(1999,4,4), "USA");
    }

    public static User testUserForeignYoung() {
        return new User("ElNino", LocalDate.now(), "Spain");
    }

    public static User testUserWrongPhone() {
        return new User("phoneless", LocalDate.of(1987, 1, 1), "france", Gender.OTHER, "123");
    }

    public static User testUserDummy() {
        return new User("dummy", LocalDate.now(), "dummy");
    }
}
