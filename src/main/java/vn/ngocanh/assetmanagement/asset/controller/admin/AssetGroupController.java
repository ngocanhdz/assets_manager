package vn.ngocanh.assetmanagement.asset.controller.admin;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import vn.ngocanh.assetmanagement.asset.domain.AssetGroup;
import vn.ngocanh.assetmanagement.asset.domain.DTO.AssetGroupDTO;
import vn.ngocanh.assetmanagement.asset.service.AssetGroupService;
import vn.ngocanh.assetmanagement.asset.service.UploadService;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class AssetGroupController {

    private final UploadService uploadService;
    @Autowired
    private AssetGroupService assetGroupService;

    AssetGroupController(UploadService uploadService) {
        this.uploadService = uploadService;
    }

    @GetMapping("/admin/asset-group/create")
    public String getCreateAssetGroupPage(Model model) {
        model.addAttribute("newAssetGroup", new AssetGroupDTO());
        return "admin/assetgroup/create";
    }

    @PostMapping("/admin/asset-group/create")
    public String postNew(@ModelAttribute("newAssetGroup") @Valid AssetGroupDTO assetGroupDTO,
            BindingResult newAssetGroupBindingResult) {
        if (newAssetGroupBindingResult.hasErrors()) {
            return "admin/assetgroup/create";
        }
        AssetGroup assetGroup = this.assetGroupService.MappedDTOAssetGroup(assetGroupDTO);
        assetGroup.setState(true);
        this.assetGroupService.handleSaveAssetGroup(assetGroup);
        return "redirect:/admin/asset-group";
    }

    @GetMapping("/admin/asset-group")
    public String getAssetGroupTable(Model model) {
        model.addAttribute("assetGroups", this.assetGroupService.getAllAssetGroup());
        return "admin/assetgroup/show";
    }

    @PostMapping("/admin/asset-group/import")
    public String importGroupExcel(@RequestParam("file") MultipartFile file) {
        // TODO: process POST request
        this.uploadService.importAssetGroupsFromExcel(file);
        return "redirect:/admin/asset-group";
    }

    @GetMapping("/admin/asset-group/{id}")
    public String getDetailPage(@PathVariable long id, Model model) {
        AssetGroup assetGroup = this.assetGroupService.getGroupById(id);
        model.addAttribute("assetGroup", assetGroup);
        return "admin/assetgroup/detail";
    }

    @GetMapping("/admin/asset-group/delete/{id}")
    public String getDeleteGroup(@PathVariable long id, Model model) {
        model.addAttribute("oldAssetGroup", this.assetGroupService.getGroupById(id));
        return "admin/assetgroup/delete";
    }

    @PostMapping("/admin/asset-group/delete")
    public String postMethodName(@ModelAttribute("oldAssetGroup") AssetGroup oldAssetGroup) {
        // // TODO: process POST request
        // this.assetGroupService.handleDeleteAssetGroup(assetGroup.getId());
        AssetGroup assetGroup = this.assetGroupService.getGroupById(oldAssetGroup.getId());
        assetGroup.setState(false);
        this.assetGroupService.handleSaveAssetGroup(assetGroup);
        return "redirect:/admin/asset-group";
    }

    @GetMapping("/admin/asset-group/update/{id}")
    public String getUpdatePage(@PathVariable long id, Model model) {
        model.addAttribute("currentAssetGroup", this.assetGroupService.getGroupById(id));
        return "admin/assetgroup/update";
    }

    @PostMapping("/admin/asset-group/update")
    public String updateGroup(@ModelAttribute("currentAssetGroup") AssetGroup currentAssetGroup) {
        // TODO: process POST request
        AssetGroup assetGroup = this.assetGroupService.getGroupById(currentAssetGroup.getId());
        assetGroup.setNote(currentAssetGroup.getNote());
        assetGroup.setState(currentAssetGroup.getState());
        this.assetGroupService.handleSaveAssetGroup(assetGroup);
        return "redirect:/admin/asset-group";
    }

    @GetMapping("/admin/asset-group/export")
    public void exportUsers(HttpServletResponse response) throws IOException {
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=assetGroups.xlsx");

        this.uploadService.exportAssetGroupsToExcel(response.getOutputStream());
    }

}
