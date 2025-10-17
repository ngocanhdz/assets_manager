package vn.ngocanh.assetmanagement.asset.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import vn.ngocanh.assetmanagement.asset.domain.AssetCategory;

@Repository
public interface AssetCategoryRepository extends JpaRepository<AssetCategory, Long> {
    boolean existsByCode(String code);

    boolean existsByName(String name);

    @Query("SELECT a FROM AssetCategory a WHERE a.code LIKE 'LTS%' ORDER BY a.code DESC")
    List<AssetCategory> findTopByCodeStartingWithLTSOrderByCodeDesc();

    AssetCategory save(AssetCategory assetCategory);

    // for show group, export
    List<AssetCategory> findAll();

    // for get detail
    AssetCategory findOneById(long id);

    // for delete
    void deleteById(long id);

    // get list state true for list good
    List<AssetCategory> findByState(Boolean state);

    // get by Name for create good
    AssetCategory findOneByName(String name);
}
