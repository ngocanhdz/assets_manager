package vn.ngocanh.assetmanagement.asset.service.assetCategoryvalid;

import org.springframework.stereotype.Service;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import vn.ngocanh.assetmanagement.asset.domain.DTO.AssetCategoryDTO;
import vn.ngocanh.assetmanagement.asset.service.AssetCategoryService;

@Service
public class AssetCategoryValidator implements ConstraintValidator<AssetCategoryChecked, AssetCategoryDTO> {
    private final AssetCategoryService assetCategoryService;

    public AssetCategoryValidator(AssetCategoryService assetCategoryService) {
        this.assetCategoryService = assetCategoryService;
    }

    @Override
    public boolean isValid(AssetCategoryDTO assetCategoryDTO, ConstraintValidatorContext context) {
        boolean valid = true;
        String code = assetCategoryDTO.getCode();
        String name = assetCategoryDTO.getName();

        // validate code
        if (code != null && !code.isEmpty()) {
            // Check length
            if (code.length() > 10) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate("Mã danh mục không được vượt quá 10 ký tự")
                        .addPropertyNode("code")
                        .addConstraintViolation();
                valid = false;
            } // Check special characters
            if (!code.matches("^[a-zA-Z0-9_/]+$")) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate(
                        "Mã danh mục chỉ được chứa chữ cái, số, dấu gạch dưới (_) và dấu gạch chéo (/)")
                        .addPropertyNode("code")
                        .addConstraintViolation();
                valid = false;
            }

            // Check if code exists
            if (assetCategoryService.existsByCode(code)) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate("Mã loại tài sản đã tồn tại")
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
                context.buildConstraintViolationWithTemplate("Tên danh mục không được vượt quá 50 ký tự")
                        .addPropertyNode("name")
                        .addConstraintViolation();
                valid = false;
            }
            // Check if name exists
            if (assetCategoryService.existsByName(name)) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate("Tên danh mục đã tồn tại")
                        .addPropertyNode("name")
                        .addConstraintViolation();
                valid = false;
            }
        }

        return valid;
    }
}
