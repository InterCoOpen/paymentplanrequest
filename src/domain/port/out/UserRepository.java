package domain.port.out;

import domain.model.User;

public interface UserRepository {
    User findById(String id);
    void save(User user);
}

