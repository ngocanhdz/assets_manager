package vn.ngocanh.assetmanagement.asset.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import vn.ngocanh.assetmanagement.asset.domain.AssetLine;

@Repository
public interface AssetLineRepository extends JpaRepository<AssetLine, Long> {
    boolean existsByCode(String code);

    boolean existsByName(String name);

    @Query("SELECT a FROM AssetLine a WHERE a.code LIKE 'DTS%' ORDER BY a.code DESC")
    List<AssetLine> findTopByCodeStartingWithDTSOrderByCodeDesc();

    AssetLine save(AssetLine assetLine);

    // for show Line, export
    List<AssetLine> findAll();

    // for get detail
    AssetLine findOneById(long id);

    // for delete
    void deleteById(long id);

    // for list for good
    List<AssetLine> findByState(Boolean state);

    // for create good
    AssetLine findOneByName(String name);
}
