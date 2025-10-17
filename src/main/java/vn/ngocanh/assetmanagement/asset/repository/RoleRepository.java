package vn.ngocanh.assetmanagement.asset.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import vn.ngocanh.assetmanagement.asset.domain.Role;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {

    Role findOneByName(String name);

}
