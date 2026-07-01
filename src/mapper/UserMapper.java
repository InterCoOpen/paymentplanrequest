package mapper;

import domain.model.User;
import dto.UserDTO;

public class UserMapper {
    public static User toEntity(UserDTO dto) {
        return new User(dto.getId(), dto.getName());
    }

    public static UserDTO toDTO(User user) {
        return new UserDTO(user.getId(), user.getName());
    }
}

