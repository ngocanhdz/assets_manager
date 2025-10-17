package vn.ngocanh.assetmanagement.asset.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import vn.ngocanh.assetmanagement.asset.domain.Good;

import java.util.List;

@Repository
public interface GoodRepository extends JpaRepository<Good, Long> {
    // valid code
    Boolean existsByCode(String code);

    Boolean existsByName(String name);

    @Query("SELECT g FROM Good g WHERE g.code LIKE 'HHDV%' ORDER BY g.code DESC")
    List<Good> findTopByCodeStartingWithHHDVOrderByCodeDesc();

    List<Good> findAll();

    // detail
    Good findOneById(long id);
}
