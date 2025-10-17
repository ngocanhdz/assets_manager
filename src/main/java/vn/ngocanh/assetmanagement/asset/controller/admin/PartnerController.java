package vn.ngocanh.assetmanagement.asset.controller.admin;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

import jakarta.validation.Valid;
import vn.ngocanh.assetmanagement.asset.domain.Partner;
import vn.ngocanh.assetmanagement.asset.domain.DTO.PartnerDTO;
import vn.ngocanh.assetmanagement.asset.service.PartnerService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
public class PartnerController {

    private final PartnerService partnerService;

    PartnerController(PartnerService partnerService) {
        this.partnerService = partnerService;
    }

    @GetMapping("/admin/partner/create")
    public String getCreatePartnerPage(Model model) {
        model.addAttribute("newPartner", new PartnerDTO());
        return "admin/partner/create";
    }

    @PostMapping("/admin/partner/create")
    public String postNewPartner(@Valid @ModelAttribute("newPartner") PartnerDTO partnerDTO,
            BindingResult newPartnerBindingResult) {
        // TODO: process POST request
        if (newPartnerBindingResult.hasErrors()) {
            return "/admin/partner/create";
        }
        partnerDTO.setState(true);
        Partner partner = this.partnerService.MappedDTOPartner(partnerDTO);
        this.partnerService.handleSavePartner(partner);
        return "redirect:/admin/partner";
    }

    @GetMapping("/admin/partner")
    public String getPartnerTable(Model model) {
        model.addAttribute("partners", this.partnerService.getAllPartner());
        return "admin/partner/show";
    }

    @GetMapping("/admin/partner/update/{id}")
    public String getUpdatePage(@PathVariable long id, Model model) {
        model.addAttribute("currentPartner", this.partnerService.getPartnerById(id));
        return "admin/partner/update";
    }

    @GetMapping("/admin/partner/{id}")
    public String getDetailPartner(@PathVariable long id, Model model) {
        model.addAttribute("partner", this.partnerService.getPartnerById(id));
        return "admin/partner/detail";
    }

    @PostMapping("/admin/partner/update")
    public String postPartnerPage(@ModelAttribute("currentPartner") Partner currentPartner) {
        // TODO: process POST request
        Partner partner = this.partnerService.getPartnerById(currentPartner.getId());
        partner.setName(currentPartner.getName());
        partner.setState(currentPartner.getState());
        partner.setNote(currentPartner.getNote());
        this.partnerService.handleSavePartner(partner);
        return "redirect:/admin/partner";
    }

    @GetMapping("/admin/partner/delete/{id}")
    public String getDeletePage(@PathVariable long id, Model model) {
        model.addAttribute("oldPartner", this.partnerService.getPartnerById(id));

        return "admin/partner/delete";
    }

    @PostMapping("/admin/partner/delete")
    public String deletePartner(@ModelAttribute("oldPartner") Partner oldPartner) {
        // TODO: process POST request
        Partner partner = this.partnerService.getPartnerById(oldPartner.getId());
        partner.setState(false);
        this.partnerService.handleSavePartner(partner);
        return "redirect:/admin/partner";
    }

}
