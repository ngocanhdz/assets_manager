package vn.ngocanh.assetmanagement.asset.service;

import java.util.List;

import org.springframework.stereotype.Service;

import vn.ngocanh.assetmanagement.asset.domain.Partner;
import vn.ngocanh.assetmanagement.asset.domain.DTO.PartnerDTO;
import vn.ngocanh.assetmanagement.asset.repository.PartnerRepository;

@Service
public class PartnerService {
    private final PartnerRepository partnerRepository;

    public PartnerService(PartnerRepository partnerRepository) {
        this.partnerRepository = partnerRepository;
    }

    // check partner's name already exists for validate partner
    public Boolean existsByName(String name) {
        return this.partnerRepository.existsByName(name);
    }

    public List<Partner> getAllPartner() {
        return this.partnerRepository.findAll();
    }

    public Partner handleSavePartner(Partner partner) {
        return this.partnerRepository.save(partner);
    }

    public Partner MappedDTOPartner(PartnerDTO partnerDTO) {
        Partner partner = new Partner();
        partner.setCode(partnerDTO.getCode());
        partner.setName(partnerDTO.getName());
        partner.setNote(partnerDTO.getNote());
        partner.setState(partnerDTO.getState());
        return partner;
    }

    public Partner getPartnerById(long id) {
        return this.partnerRepository.findOneById(id);
    }

    public void handleDeleteUser(long id) {
        this.partnerRepository.deleteById(id);
    }

    // for list
    public List<Partner> getAllTrueStPartners(Boolean state) {
        return this.partnerRepository.findByState(state);
    }

    // for create good
    public Partner getPartnerByName(String name) {
        return this.partnerRepository.findOneByName(name);
    }
}
