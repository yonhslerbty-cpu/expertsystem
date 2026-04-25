package projects.araprog.autosearchsystem;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/users")
public class UserController {

    static final Logger UserControllerLogger = LoggerFactory.getLogger(UserController.class);

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserRecord> getUserByID(@PathVariable("id") Long id){
        UserControllerLogger.info("Called getUserNameByID with id = ", id);
        return ResponseEntity.status(HttpStatus.OK).header("gta4", "123").body(userService.getUserByID(id));
    }

    @PostMapping
    public ResponseEntity<UserRecord> createUser(@RequestBody UserRecord newUserRecord){
        UserControllerLogger.info("Called createUser");
        return ResponseEntity.status(HttpStatus.CREATED).header("gta4", "123").body(userService.createUser(newUserRecord));
    }

    
}
