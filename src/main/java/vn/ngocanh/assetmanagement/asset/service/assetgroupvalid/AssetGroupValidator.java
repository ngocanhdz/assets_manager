package vn.ngocanh.assetmanagement.asset.service.assetgroupvalid;

import org.springframework.stereotype.Service;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import vn.ngocanh.assetmanagement.asset.domain.DTO.AssetGroupDTO;
import vn.ngocanh.assetmanagement.asset.service.AssetGroupService;

@Service
public class AssetGroupValidator implements ConstraintValidator<AssetGroupChecked, AssetGroupDTO> {
    private final AssetGroupService assetGroupService;

    public AssetGroupValidator(AssetGroupService assetGroupService) {
        this.assetGroupService = assetGroupService;
    }

    @Override
    public boolean isValid(AssetGroupDTO assetGroupDTO, ConstraintValidatorContext context) {
        boolean valid = true;
        String code = assetGroupDTO.getCode();
        String name = assetGroupDTO.getName();

        // validate code
        if (code != null && !code.isEmpty()) {
            // Check length
            if (code.length() > 6) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate("Mã nhóm không được vượt quá 6 ký tự")
                        .addPropertyNode("code")
                        .addConstraintViolation();
                valid = false;
            }

            // Check special characters
            if (!code.matches("^[a-zA-Z0-9_/]+$")) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate(
                        "Mã nhóm chỉ được chứa chữ cái, số, dấu gạch dưới (_) và dấu gạch chéo (/)")
                        .addPropertyNode("code")
                        .addConstraintViolation();
                valid = false;
            }

            // Check if code exists
            if (assetGroupService.existsByCode(code)) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate("Mã nhóm đã tồn tại")
                        .addPropertyNode("code")
                        .addConstraintViolation();
                valid = false;
            }
        }

        // Validate name
        if (name != null && !name.isEmpty()) {
            // Check length
            if (name.length() > 50) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate("Tên nhóm không được vượt quá 50 ký tự")
                        .addPropertyNode("name")
                        .addConstraintViolation();
                valid = false;
            }
            // Check if name exists
            if (assetGroupService.existsByName(name)) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate("Tên nhóm đã tồn tại")
                        .addPropertyNode("name")
                        .addConstraintViolation();
                valid = false;
            }
        }

        return valid;
    }
}
