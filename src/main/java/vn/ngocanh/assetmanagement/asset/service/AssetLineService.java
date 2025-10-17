package vn.ngocanh.assetmanagement.asset.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vn.ngocanh.assetmanagement.asset.domain.AssetLine;
import vn.ngocanh.assetmanagement.asset.domain.DTO.AssetLineDTO;
import vn.ngocanh.assetmanagement.asset.repository.AssetLineRepository;

@Service
public class AssetLineService {
    @Autowired
    private AssetLineRepository assetLineRepository;

    public String generateAssetLineCode() {
        String prefix = "DTS";
        int sequence = 1;
        String code;

        // Get the latest code from database
        List<AssetLine> latest = assetLineRepository.findTopByCodeStartingWithDTSOrderByCodeDesc();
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

        do {
            // Format the sequence number with leading zeros
            code = String.format("%s%03d", prefix, sequence);
            sequence++;
            // Check if we've exceeded the maximum possible codes
            if (sequence >= 1000) {
                throw new RuntimeException("Không thể tạo mã mới: đã hết dãy số có thể sử dụng");
            }
        } while (assetLineRepository.existsByCode(code));

        return code;
    }

    public boolean existsByName(String name) {
        return assetLineRepository.existsByName(name);
    }

    public boolean existsByCode(String code) {
        return assetLineRepository.existsByCode(code);
    }

    public List<AssetLine> getAllAssetLine() {
        return assetLineRepository.findAll();
    }

    public AssetLine handleSaveAssetLine(AssetLine assetLine) {
        if (assetLine.getCode() == null || assetLine.getCode().isEmpty()) {
            assetLine.setCode(generateAssetLineCode());
        }
        return assetLineRepository.save(assetLine);
    }

    public AssetLine MappedDTOAssetLine(AssetLineDTO assetLineDTO) {
        AssetLine assetLine = new AssetLine();
        assetLine.setCode(assetLineDTO.getCode());
        assetLine.setName(assetLineDTO.getName());
        assetLine.setNote(assetLineDTO.getNote());
        return assetLine;
    }

    public AssetLine getLineById(long id) {
        return this.assetLineRepository.findOneById(id);
    }

    // for list line
    public List<AssetLine> getTrueStateAssetLines(Boolean state) {
        return this.assetLineRepository.findByState(state);
    }

    // for create good
    public AssetLine getAssetLineByName(String name) {
        return this.assetLineRepository.findOneByName(name);
    }
}
