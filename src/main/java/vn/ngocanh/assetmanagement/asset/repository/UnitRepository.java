package vn.ngocanh.assetmanagement.asset.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import vn.ngocanh.assetmanagement.asset.domain.Unit;

@Repository
public interface UnitRepository extends JpaRepository<Unit, Long> {
    Unit findOneByName(String name);

}
