package adapter.out;

import adapter.in.InMemoryUserRepository;
import application.service.CreateUserService;
import dto.UserDTO;

public class ConsoleController {
    public static void main(String[] args) {
        CreateUserService service = new CreateUserService(new InMemoryUserRepository());
        UserDTO userDTO = new UserDTO("1", "Alice");
        service.execute(userDTO);
        System.out.println("Utilisateur créé : " + userDTO.getName());
    }
}
