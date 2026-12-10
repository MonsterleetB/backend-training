package personal.backend_training.entities;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import personal.backend_training.enums.Gender;

import java.time.LocalDate;
import java.util.Date;
import java.util.Objects;

import static jakarta.persistence.EnumType.STRING;

@Entity
@Table(name = "users") // Needed because of user is a reserved keyword
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    /// Username must not be blank, unique and must not be too long
    @NotBlank
    @Size(max = 64)
    @Column(unique=true)
    private String username;

    @NotNull
    @JsonFormat(pattern="yyyy-MM-dd")
    private LocalDate birthdate;

    // I just realized that we don't technically need to keep the country
    // since we only store french users, but might as well keep it
    // to include other countries in the future
    /// Country must not be blank and must not be too long
    @NotBlank
    @Size(max = 64)
    private String country;

    @Enumerated(STRING)
    private Gender gender = Gender.UNSPECIFIED;

    private String phoneNumber;



    public User() {}

    public User(String username, LocalDate birthdate, String country) {
        this(username, birthdate, country, null, null);
    }

    public User(String username, LocalDate birthdate, String country, Gender gender, String phoneNumber) {
        this.username = username;
        this.birthdate = birthdate;
        this.country = country;
        this.gender = (gender != null) ? gender : Gender.UNSPECIFIED;
        this.phoneNumber = phoneNumber;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public LocalDate getBirthdate() {
        return birthdate;
    }

    public void setBirthdate(LocalDate birthdate) {
        this.birthdate = birthdate;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String toString() {
        String dataString =  "User{" +
                "username='" + username + '\'' +
                ", birthdate=" + birthdate +
                ", country='" + country + '\'' +
                ", gender='" + gender.name() + '\'';

        if (phoneNumber != null) {
            dataString += ", phoneNumber='" + phoneNumber + '\'';
        }

        return dataString + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof User user)) return false;
        return Objects.equals(id, user.id) && Objects.equals(username, user.username) && Objects.equals(birthdate, user.birthdate) && Objects.equals(country, user.country) && gender == user.gender && Objects.equals(phoneNumber, user.phoneNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, username, birthdate, country, gender, phoneNumber);
    }
}
