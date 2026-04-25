package projects.araprog.autosearchsystem;

public record UserRecord(
    String userName,
    UserPermissions userRole,
    String userBirthDate,
    String userPhoneNumber,
    String userEmail,
    String userPassword
){
}
