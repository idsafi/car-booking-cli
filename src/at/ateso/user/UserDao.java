package at.ateso.user;

import at.ateso.Gender;

import java.util.UUID;

public class UserDao {
    private static final User[] users;

    static {
        users = new User[]{
                new User(UUID.fromString("2ea85178-fada-4279-9d5e-eea627049fa2"), "James", "Mikel", Gender.MALE),
                new User(UUID.fromString("576590ff-57a1-4df3-8430-79980eb42343"), "Jamila", "Wondre", Gender.FEMALE)
        };
    }

    public User[] getUsers(){
        return users;
    }
}
