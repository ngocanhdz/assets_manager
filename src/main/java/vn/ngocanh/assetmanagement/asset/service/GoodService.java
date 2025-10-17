package vn.ngocanh.assetmanagement.asset.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import vn.ngocanh.assetmanagement.asset.domain.Good;
import vn.ngocanh.assetmanagement.asset.domain.GoodPartner;
import vn.ngocanh.assetmanagement.asset.domain.Partner;
import vn.ngocanh.assetmanagement.asset.domain.Unit;
import vn.ngocanh.assetmanagement.asset.repository.AssetLineRepository;
import vn.ngocanh.assetmanagement.asset.repository.GoodPartnerRepository;
import vn.ngocanh.assetmanagement.asset.domain.DTO.GoodDTO;
import vn.ngocanh.assetmanagement.asset.repository.GoodRepository;
import vn.ngocanh.assetmanagement.asset.repository.UnitRepository;

@Service
public class GoodService {

    private final GoodPartnerRepository goodPartnerRepository;

    private final PartnerService partnerService;

    private final AssetLineService assetLineService;

    private final AssetLineRepository assetLineRepository;

    private final AssetCategoryService assetCategoryService;

    private final UnitRepository unitRepository;
    @Autowired
    private GoodRepository goodRepository;

    GoodService(UnitRepository unitRepository, AssetCategoryService assetCategoryService,
            AssetLineRepository assetLineRepository, AssetLineService assetLineService, PartnerService partnerService,
            GoodPartnerRepository goodPartnerRepository) {
        this.unitRepository = unitRepository;
        this.assetCategoryService = assetCategoryService;
        this.assetLineRepository = assetLineRepository;
        this.assetLineService = assetLineService;
        this.partnerService = partnerService;
        this.goodPartnerRepository = goodPartnerRepository;
    }

    // valid code
    public Boolean existsByCode(String code) {
        return this.goodRepository.existsByCode(code);
    }

    // valid name
    public Boolean existsByName(String name) {
        return this.goodRepository.existsByName(name);
    }

    public List<Unit> getAllUnits() {
        return this.unitRepository.findAll();
    }

    // automatic create code when it is empty with format HHDV + 6 digits
    public String generateGoodCode() {
        String prefix = "HHDV";
        int sequence = 1;

        List<Good> lastGoodCode = this.goodRepository.findTopByCodeStartingWithHHDVOrderByCodeDesc();
        if (!lastGoodCode.isEmpty()) {
            String lastCode = lastGoodCode.get(0).getCode();
            String sequenceStr = lastCode.replace(prefix, "");
            sequence = Integer.parseInt(sequenceStr) + 1;
        }

        // Format with leading zeros (6 digits)
        String formattedSequence = String.format("%06d", sequence);
        return prefix + formattedSequence;
    }

    public Good handleSaveGood(Good good) {
        if (good.getCode() == null || good.getCode().isEmpty()) {
            good.setCode(generateGoodCode());
        }
        return this.goodRepository.save(good);
    }

    public Good MappedDTOGood(GoodDTO goodDTO) {
        Good good = new Good();
        good.setName(goodDTO.getName());
        good.setNote(goodDTO.getNote());
        good.setType(goodDTO.getType());
        good.setUnit(this.unitRepository.findOneByName(goodDTO.getUnit()));
        good.setGroup(goodDTO.getGroup());
        good.setCode(goodDTO.getCode());
        good.setAssetCategory(this.assetCategoryService.getAssetCategoryByName(goodDTO.getAssetCategory()));
        good.setAssetLine(this.assetLineService.getAssetLineByName(goodDTO.getAssetLine()));

        // Save the Good entity first
        good = this.goodRepository.save(good);

        // Now create and save the GoodPartner relationships
        List<String> partners = goodDTO.getPartner();
        for (String partner : partners) {
            Partner truePartner = this.partnerService.getPartnerByName(partner);
            GoodPartner goodPartner = new GoodPartner();
            goodPartner.setGood(good);
            goodPartner.setPartner(truePartner);
            this.goodPartnerRepository.save(goodPartner);
        }
        return good;
    }

    public List<Good> getAllGoods() {
        return this.goodRepository.findAll();
    }

    @Transactional
    public Good getGoodById(long id) {
        return this.goodRepository.findOneById(id);
    }
}
