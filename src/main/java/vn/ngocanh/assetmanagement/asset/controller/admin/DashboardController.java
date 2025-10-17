package vn.ngocanh.assetmanagement.asset.controller.admin;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import vn.ngocanh.assetmanagement.asset.service.AssetCategoryService;
import vn.ngocanh.assetmanagement.asset.service.AssetLineService;
import vn.ngocanh.assetmanagement.asset.service.GoodService;
import vn.ngocanh.assetmanagement.asset.service.PartnerService;
import vn.ngocanh.assetmanagement.asset.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import vn.ngocanh.assetmanagement.asset.domain.AssetCategory;
import vn.ngocanh.assetmanagement.asset.domain.AssetLine;
import vn.ngocanh.assetmanagement.asset.domain.Good;
import vn.ngocanh.assetmanagement.asset.domain.Role;
import vn.ngocanh.assetmanagement.asset.domain.User;
import org.springframework.web.bind.annotation.RequestParam;

@Controller

public class DashboardController {
    @Autowired
    private UserService userService;
    @Autowired
    private PartnerService partnerService;
    @Autowired
    private AssetCategoryService assetCategoryService;
    @Autowired
    private AssetLineService assetLineService;
    @Autowired
    private GoodService goodService;

    @GetMapping("/login")
    public String getLoginPage(Model model) {
        return "admin/auth/login";
    }

    @GetMapping("/admin/dashboard")
    public String getDashBoardPage(Model model) {
        List<Good> goods = this.goodService.getAllGoods();
        model.addAttribute("goods", goods.size());
        model.addAttribute("assetCategories", this.assetCategoryService.getAllCategory().size());
        model.addAttribute("assetLines", this.assetLineService.getAllAssetLine().size());
        model.addAttribute("partners", this.partnerService.getAllPartner().size());

        // Thêm dữ liệu cho biểu đồ tài sản theo loại
        List<AssetCategory> categories = this.assetCategoryService.getAllCategory();
        StringBuilder categoryNames = new StringBuilder("[");
        StringBuilder categoryData = new StringBuilder("[");

        for (int i = 0; i < categories.size(); i++) {
            AssetCategory category = categories.get(i);
            // Đếm số goods có assetCategory này
            long goodCount = goods.stream()
                    .filter(good -> good.getAssetCategory() != null &&
                            good.getAssetCategory().getId() == category.getId())
                    .count();

            categoryNames.append("'").append(category.getName()).append("'");
            categoryData.append(goodCount);

            if (i < categories.size() - 1) {
                categoryNames.append(",");
                categoryData.append(",");
            }
        }
        categoryNames.append("]");
        categoryData.append("]");

        model.addAttribute("categoryNames", categoryNames.toString());
        model.addAttribute("categoryData", categoryData.toString());

        // Thêm dữ liệu cho biểu đồ tài sản theo dòng
        List<AssetLine> lines = this.assetLineService.getAllAssetLine();
        StringBuilder lineNames = new StringBuilder("[");
        StringBuilder lineData = new StringBuilder("[");

        for (int i = 0; i < lines.size(); i++) {
            AssetLine line = lines.get(i);
            // Đếm số goods có assetLine này
            long goodCount = goods.stream()
                    .filter(good -> good.getAssetLine() != null &&
                            good.getAssetLine().getId() == line.getId())
                    .count();

            lineNames.append("'").append(line.getName()).append("'");
            lineData.append(goodCount);

            if (i < lines.size() - 1) {
                lineNames.append(",");
                lineData.append(",");
            }
        }
        lineNames.append("]");
        lineData.append("]");

        model.addAttribute("lineNames", lineNames.toString());
        model.addAttribute("lineData", lineData.toString());

        return "admin/dashboard/show";
    }

    @GetMapping("/access-deny")
    public String getDenyPage() {
        return "admin/auth/deny";
    }

    @GetMapping("/admin/account")
    public String getAccountPage(Model model, HttpServletRequest request) {
        HttpSession session = request.getSession();
        User user = this.userService.getUserById((long) session.getAttribute("id"));
        model.addAttribute("currentUser", user);
        return "admin/user/update";
    }

}
