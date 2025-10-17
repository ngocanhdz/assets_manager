package vn.ngocanh.assetmanagement.asset.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import vn.ngocanh.assetmanagement.asset.domain.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    User findOneById(long id);

    User save(User user);

    List<User> findAll();

    void deleteById(long id);

    User findOneByEmail(String email);
}
