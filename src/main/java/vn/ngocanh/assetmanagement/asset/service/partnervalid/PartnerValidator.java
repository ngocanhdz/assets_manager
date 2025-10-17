package vn.ngocanh.assetmanagement.asset.service.partnervalid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import vn.ngocanh.assetmanagement.asset.domain.DTO.PartnerDTO;
import vn.ngocanh.assetmanagement.asset.service.PartnerService;

@Service
public class PartnerValidator implements ConstraintValidator<PartnerChecked, PartnerDTO> {
    @Autowired
    private PartnerService partnerService;

    public PartnerValidator() {
    }

    @Override
    public boolean isValid(PartnerDTO partner, ConstraintValidatorContext context) {
        // check valid for partner
        boolean valid = true;
        if (partner.getCode() == null || partner.getCode().trim().isEmpty()) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("Mã không được để trống")
                    .addPropertyNode("code")
                    .addConstraintViolation();
            valid = false;
        }

        // Check for valid characters (letters, numbers, underscores, and slashes only)
        if (!partner.getCode().matches("^[a-zA-Z0-9_/]+$")) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(
                    "Không chứa kí tự đặc biệt trong bảng mã ASCII , chỉ bao gồm chữ cái in hoa/in thường và các số, bao gồm dấu gạch dưới/dấu gạch xiên. Không có dấu, không dấu cách")
                    .addPropertyNode("code")
                    .addConstraintViolation();
            valid = false;
        }

        // Validate name
        if (partner.getName() == null || partner.getName().trim().isEmpty()) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("Tên không được để trống")
                    .addPropertyNode("name")
                    .addConstraintViolation();
            valid = false;
        }

        if (partner.getName().length() > 50) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("Max length: 50 kí tự")
                    .addPropertyNode("name")
                    .addConstraintViolation();
            valid = false;
        }
        if (this.partnerService.existsByName(partner.getName())) {
            context.buildConstraintViolationWithTemplate("Tên đối tác là duy nhất")
                    .addPropertyNode("name")
                    .addConstraintViolation()
                    .disableDefaultConstraintViolation();
            valid = false;
        }
        return valid;
    }
}
