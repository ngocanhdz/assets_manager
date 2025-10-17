package vn.ngocanh.assetmanagement.asset.controller.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.validation.Valid;
import vn.ngocanh.assetmanagement.asset.domain.AssetCategory;
import vn.ngocanh.assetmanagement.asset.domain.AssetCategory;
import vn.ngocanh.assetmanagement.asset.domain.AssetCategory;
import vn.ngocanh.assetmanagement.asset.domain.AssetCategory;
import vn.ngocanh.assetmanagement.asset.domain.DTO.AssetCategoryDTO;
import vn.ngocanh.assetmanagement.asset.service.AssetCategoryService;
import vn.ngocanh.assetmanagement.asset.service.AssetGroupService;

@Controller
public class AssetCategoryController {

    private final AssetGroupService assetGroupService;
    @Autowired
    private AssetCategoryService assetCategoryService;

    AssetCategoryController(AssetGroupService assetGroupService) {
        this.assetGroupService = assetGroupService;
    }

    @GetMapping("/admin/asset-category/create")
    public String getCreateAssetCategoryPage(Model model) {
        model.addAttribute("newAssetCategory", new AssetCategoryDTO());
        model.addAttribute("assetGroups", this.assetGroupService.getAssetGroupByState(true));
        return "admin/assetcategory/create";
    }

    @PostMapping("/admin/asset-category/create")
    public String postNew(@ModelAttribute("newAssetCategory") @Valid AssetCategoryDTO assetCategoryDTO,
            BindingResult newAssetCategoryBindingResult,
            Model model) {
        if (newAssetCategoryBindingResult.hasErrors()) {
            model.addAttribute("assetGroups", this.assetGroupService.getAssetGroupByState(true));
            return "admin/assetcategory/create";
        }
        AssetCategory assetCategory = this.assetCategoryService.MappedDTOAssetCategory(assetCategoryDTO);
        assetCategory.setState(true);
        this.assetCategoryService.handleSaveAssetCategory(assetCategory);
        return "redirect:/admin/asset-category";
    }

    @GetMapping("/admin/asset-category")
    public String getAllCategory(Model model) {
        model.addAttribute("assetCategories", this.assetCategoryService.getAllCategory());
        return "admin/assetcategory/show";
    }

    @GetMapping("/admin/asset-category/{id}")
    public String getDetailPage(@PathVariable long id, Model model) {
        AssetCategory assetCategory = this.assetCategoryService.getCategoryById(id);
        model.addAttribute("assetCategory", assetCategory);
        return "admin/assetcategory/detail";
    }

    @GetMapping("/admin/asset-category/update/{id}")
    public String getUpdatePage(@PathVariable long id, Model model) {
        model.addAttribute("assetGroups", this.assetGroupService.getAssetGroupByState(true));
        model.addAttribute("currentAssetCategory", this.assetCategoryService.getCategoryById(id));
        return "admin/assetcategory/update";
    }

    @PostMapping("/admin/asset-category/update")
    public String updateCategory(@ModelAttribute("currentAssetCategory") AssetCategory currentAssetCategory) {
        // TODO: process POST request
        AssetCategory assetCategory = this.assetCategoryService.getCategoryById(currentAssetCategory.getId());
        assetCategory.setNote(currentAssetCategory.getNote());
        assetCategory.setState(currentAssetCategory.getState());
        assetCategory.setMangageType(currentAssetCategory.getMangageType());
        this.assetCategoryService.handleSaveAssetCategory(assetCategory);
        return "redirect:/admin/asset-category";
    }

    @GetMapping("/admin/asset-category/delete/{id}")
    public String getDeleteCategory(@PathVariable long id, Model model) {
        model.addAttribute("oldAssetCategory", this.assetCategoryService.getCategoryById(id));
        return "admin/assetcategory/delete";
    }

    @PostMapping("/admin/asset-category/delete")
    public String postMethodName(@ModelAttribute("oldAssetCategory") AssetCategory oldAssetCategory) {
        // // TODO: process POST request
        // this.assetCategoryService.handleDeleteAssetCategory(assetCategory.getId());
        AssetCategory assetCategory = this.assetCategoryService.getCategoryById(oldAssetCategory.getId());
        assetCategory.setState(false);
        this.assetCategoryService.handleSaveAssetCategory(assetCategory);
        return "redirect:/admin/asset-category";
    }
}
