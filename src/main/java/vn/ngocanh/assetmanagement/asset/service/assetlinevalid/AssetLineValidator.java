package vn.ngocanh.assetmanagement.asset.service.assetlinevalid;

import org.springframework.stereotype.Service;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import vn.ngocanh.assetmanagement.asset.domain.DTO.AssetLineDTO;
import vn.ngocanh.assetmanagement.asset.service.AssetLineService;

@Service
public class AssetLineValidator implements ConstraintValidator<AssetLineChecked, AssetLineDTO> {
    private final AssetLineService assetLineService;

    public AssetLineValidator(AssetLineService assetLineService) {
        this.assetLineService = assetLineService;
    }

    @Override
    public boolean isValid(AssetLineDTO assetLineDTO, ConstraintValidatorContext context) {
        boolean valid = true;
        String code = assetLineDTO.getCode();
        String name = assetLineDTO.getName();

        // validate code
        if (code != null && !code.isEmpty()) {
            // Check length
            if (code.length() > 6) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate("Mã dòng tài sản không được vượt quá 6 ký tự")
                        .addPropertyNode("code")
                        .addConstraintViolation();
                valid = false;
            } // Check special characters
            if (!code.matches("^[a-zA-Z0-9_/]+$")) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate(
                        "Mã dòng tài sản chỉ được chứa chữ cái, số, dấu gạch dưới (_) và dấu gạch chéo (/)")
                        .addPropertyNode("code")
                        .addConstraintViolation();
                valid = false;
            }

            // Check if code exists
            if (assetLineService.existsByCode(code)) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate("Mã dòng tài sản đã tồn tại")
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
                context.buildConstraintViolationWithTemplate("Tên dòng tài sản không được vượt quá 50 ký tự")
                        .addPropertyNode("name")
                        .addConstraintViolation();
                valid = false;
            }
            // Check if name exists
            if (assetLineService.existsByName(name)) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate("Tên dòng tài sản đã tồn tại")
                        .addPropertyNode("name")
                        .addConstraintViolation();
                valid = false;
            }
        }

        return valid;
    }
}