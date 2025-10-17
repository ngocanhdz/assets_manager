package vn.ngocanh.assetmanagement.asset.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import vn.ngocanh.assetmanagement.asset.domain.Partner;

@Repository
public interface PartnerRepository extends JpaRepository<Partner, Long> {
    Boolean existsByName(String name);

    // find all for read all partner
    List<Partner> findAll();

    // save for create user
    Partner save(Partner partner);

    // for update partner
    Partner findOneById(long id);

    void deleteById(long id);

    // for list good
    List<Partner> findByState(Boolean state);

    // for create good
    Partner findOneByName(String name);
}
