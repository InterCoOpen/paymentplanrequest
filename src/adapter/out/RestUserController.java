package adapter.out;

import application.service.CreateUserService;
import dto.UserDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import mapper.UserMapper;
import domain.model.User;
import domain.port.out.UserRepository;

@RestController
@RequestMapping("/users")
public class RestUserController {
    private final CreateUserService createUserService;
    private final UserRepository userRepository;

    @Autowired
    public RestUserController(CreateUserService createUserService, UserRepository userRepository) {
        this.createUserService = createUserService;
        this.userRepository = userRepository;
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getUser(@PathVariable String id) {
        User user = userRepository.findById(id);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        UserDTO dto = UserMapper.toDTO(user);
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<Void> createUser(@RequestBody UserDTO userDTO) {
        createUserService.execute(userDTO);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
