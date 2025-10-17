package vn.ngocanh.assetmanagement.asset.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import vn.ngocanh.assetmanagement.asset.domain.GoodPartner;

@Repository
public interface GoodPartnerRepository extends JpaRepository<GoodPartner, Long> {

}
