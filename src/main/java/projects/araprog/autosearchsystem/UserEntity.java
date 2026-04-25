package projects.araprog.autosearchsystem;

@Entity
public class UserEntity {
    Long userID;
    String userName;
    UserPermissions userRole;
    String userBirthDate;
    String userPhoneNumber;
    String userEmail;
    String userPassword;
}