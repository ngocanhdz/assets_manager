package vn.ngocanh.assetmanagement.asset.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.List;

import jakarta.persistence.Column;

@Entity
public class Partner {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String code;

    @Column(length = 50, unique = true)
    private String name;
    private Boolean state;
    @Column(columnDefinition = "MEDIUMTEXT")
    private String note;
    @OneToMany(mappedBy = "partner")
    private List<GoodPartner> goodPartner;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Boolean getState() {
        return state;
    }

    public void setState(Boolean state) {
        this.state = state;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public List<GoodPartner> getGoodPartner() {
        return goodPartner;
    }

    public void setGoodPartner(List<GoodPartner> goodPartner) {
        this.goodPartner = goodPartner;
    }

}
