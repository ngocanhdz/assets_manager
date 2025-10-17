package vn.ngocanh.assetmanagement.asset.controller.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;
import vn.ngocanh.assetmanagement.asset.domain.AssetLine;
import vn.ngocanh.assetmanagement.asset.domain.AssetLine;
import vn.ngocanh.assetmanagement.asset.domain.DTO.AssetLineDTO;
import vn.ngocanh.assetmanagement.asset.service.AssetLineService;
import vn.ngocanh.assetmanagement.asset.service.UploadService;

@Controller
public class AssetLineController {
    @Autowired
    private AssetLineService assetLineService;

    @GetMapping("/admin/asset-line/create")
    public String getCreateAssetLinePage(Model model) {
        model.addAttribute("newAssetLine", new AssetLineDTO());
        return "admin/assetline/create";
    }

    @PostMapping("/admin/asset-line/create")
    public String postNew(@ModelAttribute("newAssetLine") @Valid AssetLineDTO assetLineDTO,
            BindingResult newAssetLineBindingResult) {
        if (newAssetLineBindingResult.hasErrors()) {
            return "admin/assetline/create";
        }
        AssetLine assetLine = this.assetLineService.MappedDTOAssetLine(assetLineDTO);
        assetLine.setState(true);
        this.assetLineService.handleSaveAssetLine(assetLine);
        return "redirect:/admin/asset-line";
    }

    @GetMapping("/admin/asset-line")
    public String getAssetLineTable(Model model) {
        model.addAttribute("assetLines", this.assetLineService.getAllAssetLine());
        return "admin/assetline/show";
    }

    @GetMapping("/admin/asset-line/{id}")
    public String getDetailPage(@PathVariable long id, Model model) {
        AssetLine assetLine = this.assetLineService.getLineById(id);
        model.addAttribute("assetLine", assetLine);
        return "admin/assetline/detail";
    }

    @GetMapping("/admin/asset-line/delete/{id}")
    public String getDeleteLine(@PathVariable long id, Model model) {
        model.addAttribute("oldAssetLine", this.assetLineService.getLineById(id));
        return "admin/assetline/delete";
    }

    @PostMapping("/admin/asset-line/delete")
    public String postMethodName(@ModelAttribute("oldAssetLine") AssetLine oldAssetLine) {
        // // TODO: process POST request
        // this.assetLineService.handleDeleteAssetLine(assetLine.getId());
        AssetLine assetLine = this.assetLineService.getLineById(oldAssetLine.getId());
        assetLine.setState(false);
        this.assetLineService.handleSaveAssetLine(assetLine);
        return "redirect:/admin/asset-line";
    }

    @GetMapping("/admin/asset-line/update/{id}")
    public String getUpdatePage(@PathVariable long id, Model model) {
        model.addAttribute("currentAssetLine", this.assetLineService.getLineById(id));
        return "admin/assetline/update";
    }

    @PostMapping("/admin/asset-line/update")
    public String updateLine(@ModelAttribute("currentAssetLine") AssetLine currentAssetLine) {
        // TODO: process POST request
        AssetLine assetLine = this.assetLineService.getLineById(currentAssetLine.getId());
        assetLine.setNote(currentAssetLine.getNote());
        assetLine.setState(currentAssetLine.getState());
        this.assetLineService.handleSaveAssetLine(assetLine);
        return "redirect:/admin/asset-line";
    }
}
