package projects.araprog.autosearchsystem;

import org.springframework.stereotype.Service;

@Service
public class UserService {
    
    public UserRecord getUserByID(Long id){
        UserRecord urecord = new UserRecord(
            UserRepository.finduserNameById(id),

        );
        return urecord();
    }

    public UserRecord createUser(UserRecord newUserRecord){

    }
}