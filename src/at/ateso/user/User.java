package at.ateso.user;

import at.ateso.Gender;

import java.util.Objects;
import java.util.UUID;

public class User {
    private UUID uid;
    private String firstName;
    private String lastName;
    private Gender gender;

    public User(UUID uid, String firstName, String lastName, Gender gender){
        this.uid = uid;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
    }

    public User(UUID uid, String firstName){
        this.uid = uid;
        this.firstName = firstName;
    }

    public UUID getUid() {
        return uid;
    }

    public void setUid(UUID uid) {
        this.uid = uid;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(uid, user.uid) && Objects.equals(firstName, user.firstName) && Objects.equals(lastName, user.lastName) && gender == user.gender;
    }

    @Override
    public int hashCode() {
        return Objects.hash(uid, firstName, lastName, gender);
    }

}
