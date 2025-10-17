package vn.ngocanh.assetmanagement.asset.service;

import java.util.List;

import org.springframework.stereotype.Service;

import vn.ngocanh.assetmanagement.asset.domain.Role;
import vn.ngocanh.assetmanagement.asset.domain.User;
import vn.ngocanh.assetmanagement.asset.repository.RoleRepository;
import vn.ngocanh.assetmanagement.asset.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    public UserService(UserRepository userRepository, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    public User handleSaveUser(User user) {
        return this.userRepository.save(user);
    }

    public Role getRoleByRoleName(String name) {
        return this.roleRepository.findOneByName(name);
    }

    public List<User> getAllUser() {
        return this.userRepository.findAll();
    }

    public User getUserById(long id) {
        return this.userRepository.findOneById(id);
    }

    public void handleDeleteUser(long id) {
        this.userRepository.deleteById(id);
    }

    public User getUserByEmail(String email) {
        return this.userRepository.findOneByEmail(email);
    }
}
