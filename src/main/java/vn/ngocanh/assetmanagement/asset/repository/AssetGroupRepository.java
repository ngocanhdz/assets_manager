package vn.ngocanh.assetmanagement.asset.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import vn.ngocanh.assetmanagement.asset.domain.AssetGroup;

@Repository
public interface AssetGroupRepository extends JpaRepository<AssetGroup, Long> {
    boolean existsByCode(String code);

    boolean existsByName(String name);

    @Query("SELECT a FROM AssetGroup a WHERE a.code LIKE 'NTS%' ORDER BY a.code DESC")
    List<AssetGroup> findTopByCodeStartingWithNTSOrderByCodeDesc();

    AssetGroup save(AssetGroup assetGroup);

    // for show group, export
    List<AssetGroup> findAll();

    // for get detail
    AssetGroup findOneById(long id);

    // for delete
    void deleteById(long id);

    List<AssetGroup> findByState(Boolean state);

    // for setGroup assetCategory
    AssetGroup findOneByName(String name);

}
