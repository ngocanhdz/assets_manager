package vn.ngocanh.assetmanagement.asset.service.goodvalid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import vn.ngocanh.assetmanagement.asset.domain.DTO.GoodDTO;
import vn.ngocanh.assetmanagement.asset.service.GoodService;

@Service
public class GoodValidator implements ConstraintValidator<GoodChecked, GoodDTO> {

    @Autowired
    private GoodService goodService;

    @Override
    public boolean isValid(GoodDTO goodDTO, ConstraintValidatorContext context) {
        boolean valid = true;
        String code = goodDTO.getCode();
        String name = goodDTO.getName();

        // Validate code if not empty
        if (code != null && !code.isEmpty()) {
            // Check length
            if (code.length() > 10) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate("Mã hàng hóa/dịch vụ không được vượt quá 10 ký tự")
                        .addPropertyNode("code")
                        .addConstraintViolation();
                valid = false;
            }

            // Check code format (must contain both letters and numbers, no special chars,
            // no spaces, no diacritics)
            if (!code.matches("^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]+$")) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate(
                        "Mã hàng hóa/dịch vụ phải bao gồm chữ và số, không cho phép ký tự đặc biệt, dấu cách hoặc dấu")
                        .addPropertyNode("code")
                        .addConstraintViolation();
                valid = false;
            } // Check duplicate code
            if (goodService.existsByCode(code)) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate("Mã hàng hóa/dịch vụ đã tồn tại")
                        .addPropertyNode("code")
                        .addConstraintViolation();
                valid = false;
            }
        }

        // Validate name if not empty
        if (name != null && !name.isEmpty()) {
            // Check duplicate name
            if (goodService.existsByName(name)) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate("Tên hàng hóa/dịch vụ đã tồn tại")
                        .addPropertyNode("name")
                        .addConstraintViolation();
                valid = false;
            }
        }

        return valid;
    }
}
