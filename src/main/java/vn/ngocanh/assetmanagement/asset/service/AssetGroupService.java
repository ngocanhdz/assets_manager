package vn.ngocanh.assetmanagement.asset.service;

import java.util.List;

import org.springframework.stereotype.Service;
import vn.ngocanh.assetmanagement.asset.domain.AssetGroup;
import vn.ngocanh.assetmanagement.asset.domain.DTO.AssetGroupDTO;
import vn.ngocanh.assetmanagement.asset.repository.AssetGroupRepository;

@Service
public class AssetGroupService {
    private final AssetGroupRepository assetGroupRepository;

    public AssetGroupService(AssetGroupRepository assetGroupRepository) {
        this.assetGroupRepository = assetGroupRepository;
    }

    // for category list group
    public List<AssetGroup> getAssetGroupByState(Boolean state) {
        return this.assetGroupRepository.findByState(state);
    }

    // automatic create code when it is empty with format NTS + 3 digits
    public String generateAssetGroupCode() {
        String prefix = "NTS";
        int sequence = 1;

        // Get the latest code from database
        List<AssetGroup> latest = assetGroupRepository.findTopByCodeStartingWithNTSOrderByCodeDesc();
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
        } while (assetGroupRepository.existsByCode(code));

        return code;
    }

    public boolean existsByName(String name) {
        return assetGroupRepository.existsByName(name);
    }

    public boolean existsByCode(String code) {
        return this.assetGroupRepository.existsByCode(code);
    }

    public AssetGroup handleSaveAssetGroup(AssetGroup assetGroup) {
        if (assetGroup.getCode() == null || assetGroup.getCode().isEmpty()) {
            assetGroup.setCode(generateAssetGroupCode());
        }
        return assetGroupRepository.save(assetGroup);
    }

    // for detail
    public AssetGroup getGroupById(long id) {
        return this.assetGroupRepository.findOneById(id);
    }

    // for delete
    public void handleDeleteAssetGroup(long id) {
        this.assetGroupRepository.deleteById(id);
    }

    public AssetGroup MappedDTOAssetGroup(AssetGroupDTO assetGroupDTO) {
        AssetGroup assetGroup = new AssetGroup();
        assetGroup.setCode(assetGroupDTO.getCode());
        assetGroup.setName(assetGroupDTO.getName());
        assetGroup.setNote(assetGroupDTO.getNote());
        return assetGroup;
    }

    // for show group
    public List<AssetGroup> getAllAssetGroup() {
        return this.assetGroupRepository.findAll();
    } // for bulk save with auto-generated codes

    public List<AssetGroup> saveAllAssetGroups(List<AssetGroup> assetGroups) {
        // Find the highest existing code sequence
        String prefix = "NTS";
        int sequence = 1;

        List<AssetGroup> latest = assetGroupRepository.findTopByCodeStartingWithNTSOrderByCodeDesc();
        if (!latest.isEmpty()) {
            String lastCode = latest.get(0).getCode();
            try {
                sequence = Integer.parseInt(lastCode.substring(3)) + 1;
            } catch (NumberFormatException e) {
                sequence = 1;
            }
        }

        // Generate codes for AssetGroups that don't have codes
        for (AssetGroup assetGroup : assetGroups) {
            if (assetGroup.getCode() == null || assetGroup.getCode().isEmpty()) {
                String code;
                do {
                    code = String.format("%s%03d", prefix, sequence);
                    sequence++;
                    if (sequence >= 1000) {
                        throw new RuntimeException("Không thể tạo mã mới: đã hết dãy số có thể sử dụng");
                    }
                } while (assetGroupRepository.existsByCode(code));

                assetGroup.setCode(code);
                System.out.println("Generated code: " + code + " for " + assetGroup.getName());
            }
        }
        return (List<AssetGroup>) assetGroupRepository.saveAll(assetGroups);
    }
}
