package vn.ngocanh.assetmanagement.asset.service;

import org.springframework.stereotype.Service;

import vn.ngocanh.assetmanagement.asset.domain.AssetCategory;
import vn.ngocanh.assetmanagement.asset.domain.DTO.AssetCategoryDTO;
import vn.ngocanh.assetmanagement.asset.repository.AssetCategoryRepository;
import vn.ngocanh.assetmanagement.asset.repository.AssetGroupRepository;

import java.util.List;

@Service
public class AssetCategoryService {

    private final AssetGroupRepository assetGroupRepository;

    private final AssetCategoryRepository assetCategoryRepository;

    AssetCategoryService(AssetCategoryRepository assetCategoryRepository, AssetGroupRepository assetGroupRepository) {
        this.assetCategoryRepository = assetCategoryRepository;
        this.assetGroupRepository = assetGroupRepository;
    }

    public String generateAssetCategoryCode() {
        String prefix = "LTS";
        int sequence = 1;

        // Get the latest code from database
        List<AssetCategory> latest = assetCategoryRepository.findTopByCodeStartingWithLTSOrderByCodeDesc();
        if (!latest.isEmpty()) {
            String lastCode = latest.get(0).getCode();
            // Extract the number part from the code (last 3 digits)
            try {
                sequence = Integer.parseInt(lastCode.substring(3)) + 1;
            } catch (NumberFormatException e) {
                // If parsing fails, start from 1
                sequence = 1;
            }
        }

        String code;
        do {
            // Format the sequence number with leading zeros
            code = String.format("%s%03d", prefix, sequence);
            sequence++;
            // Check if we've exceeded the maximum possible codes
            if (sequence >= 1000) {
                throw new RuntimeException("Không thể tạo mã mới: đã hết dãy số có thể sử dụng");
            }
        } while (assetCategoryRepository.existsByCode(code));

        return code;
    }

    public Boolean existsByName(String name) {
        return this.assetCategoryRepository.existsByName(name);
    }

    public Boolean existsByCode(String code) {
        return this.assetCategoryRepository.existsByCode(code);
    }

    public AssetCategory handleSaveAssetCategory(AssetCategory assetCategory) {
        if (assetCategory.getCode() == null || assetCategory.getCode().isEmpty()) {
            assetCategory.setCode(generateAssetCategoryCode());
        }
        if (assetCategory.getMangageType() == null) {
            assetCategory.setMangageType(true);
        }
        return assetCategoryRepository.save(assetCategory);
    }

    public AssetCategory MappedDTOAssetCategory(AssetCategoryDTO assetCategoryDTO) {
        AssetCategory assetCategory = new AssetCategory();
        assetCategory.setMangageType(assetCategory.getMangageType());
        assetCategory.setCode(assetCategoryDTO.getCode());
        assetCategory.setName(assetCategoryDTO.getName());
        assetCategory.setNote(assetCategoryDTO.getNote());
        assetCategory.setAssetGroup(this.assetGroupRepository.findOneByName(assetCategoryDTO.getAssetGroup()));
        return assetCategory;
    }

    // read
    public List<AssetCategory> getAllCategory() {
        return this.assetCategoryRepository.findAll();
    }

    public AssetCategory getCategoryById(long id) {
        return this.assetCategoryRepository.findOneById(id);
    }

    public List<AssetCategory> getTrueStateCategories(Boolean state) {
        return this.assetCategoryRepository.findByState(state);
    }

    public AssetCategory getAssetCategoryByName(String name) {
        return this.assetCategoryRepository.findOneByName(name);
    }
}
