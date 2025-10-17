package vn.ngocanh.assetmanagement.asset.controller.admin;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.validation.Valid;
import vn.ngocanh.assetmanagement.asset.domain.AssetCategory;
import vn.ngocanh.assetmanagement.asset.domain.Good;
import vn.ngocanh.assetmanagement.asset.domain.DTO.AssetCategoryDTO;
import vn.ngocanh.assetmanagement.asset.domain.DTO.GoodDTO;
import vn.ngocanh.assetmanagement.asset.service.AssetCategoryService;
import vn.ngocanh.assetmanagement.asset.service.AssetLineService;
import vn.ngocanh.assetmanagement.asset.service.GoodService;
import vn.ngocanh.assetmanagement.asset.service.PartnerService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
public class GoodController {

    private final PartnerService partnerService;

    private final GoodService goodService;

    private final AssetLineService assetLineService;

    private final AssetCategoryService assetCategoryService;

    GoodController(AssetCategoryService assetCategoryService, AssetLineService assetLineService,
            GoodService goodService, PartnerService partnerService) {
        this.assetCategoryService = assetCategoryService;
        this.assetLineService = assetLineService;
        this.goodService = goodService;
        this.partnerService = partnerService;
    }

    @GetMapping("/admin/good/create")
    public String getCreatePage(Model model) {
        model.addAttribute("newGood", new GoodDTO());
        model.addAttribute("assetCategories", this.assetCategoryService.getTrueStateCategories(true));
        model.addAttribute("assetLines", this.assetLineService.getTrueStateAssetLines(true));
        model.addAttribute("units", this.goodService.getAllUnits());
        model.addAttribute("partners", this.partnerService.getAllTrueStPartners(true));
        return "admin/good/create";
    }

    @PostMapping("/admin/good/create")
    public String postGood(@ModelAttribute("newGood") @Valid GoodDTO goodDTO,
            BindingResult newGoodBindingResult,
            Model model) {
        if (newGoodBindingResult.hasErrors()) {
            model.addAttribute("assetCategories", this.assetCategoryService.getTrueStateCategories(true));
            model.addAttribute("assetLines", this.assetLineService.getTrueStateAssetLines(true));
            model.addAttribute("units", this.goodService.getAllUnits());
            model.addAttribute("partners", this.partnerService.getAllTrueStPartners(true));
            return "admin/good/create";
        }
        Good good = this.goodService.MappedDTOGood(goodDTO);
        good.setState(true);
        this.goodService.handleSaveGood(good);
        return "redirect:/admin/good";
    }

    @GetMapping("/admin/good")
    public String getGoodTable(Model model) {
        model.addAttribute("goods", this.goodService.getAllGoods());
        return "admin/good/show";
    }

    @GetMapping("/admin/good/{id}")
    public String getGoodDetail(@PathVariable long id, Model model) {
        Good good = this.goodService.getGoodById(id);
        model.addAttribute("good", good);
        model.addAttribute("goodPartners", good.getGoodPartner());
        return "admin/good/detail";
    }

    @GetMapping("/admin/good/update/{id}")
    public String getUpdatePage(@PathVariable long id, Model model) {
        model.addAttribute("assetCategories", this.assetCategoryService.getTrueStateCategories(true));
        model.addAttribute("assetLines", this.assetLineService.getTrueStateAssetLines(true));
        model.addAttribute("units", this.goodService.getAllUnits());
        model.addAttribute("partners", this.partnerService.getAllTrueStPartners(true));
        model.addAttribute("currentGood", this.goodService.getGoodById(id));
        return "admin/good/update";
    }

    @PostMapping("/admin/good/update")
    public String updateGood(@ModelAttribute("currentGood") Good currentGood) {
        // TODO: process POST request
        Good good = this.goodService.getGoodById(currentGood.getId());
        good.setState(currentGood.getState());
        good.setNote(currentGood.getNote());
        good.setType(currentGood.getType());
        good.setGroup(currentGood.getGroup());
        this.goodService.handleSaveGood(good);
        return "redirect:/admin/good";
    }

    @GetMapping("/admin/good/delete/{id}")
    public String deleteGood(@PathVariable long id) {
        // TODO: process POST request
        Good good = this.goodService.getGoodById(id);
        good.setState(false);
        this.goodService.handleSaveGood(good);
        return "redirect:/admin/good";
    }

}
