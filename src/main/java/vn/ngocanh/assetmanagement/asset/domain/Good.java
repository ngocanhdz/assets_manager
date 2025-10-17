package vn.ngocanh.assetmanagement.asset.domain;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotEmpty;

@Entity
public class Good {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(unique = true)
    private String code;
    @Column(unique = true)
    @NotEmpty(message = "Tên hàng hóa/ dịch vụ không được để trống")
    private String name;
    private Boolean type;
    @Column(name = "`group`")
    private String group;
    @ManyToOne
    @JoinColumn(name = "asset_category_id")
    private AssetCategory assetCategory;
    @ManyToOne
    @JoinColumn(name = "assetLine_id")
    private AssetLine assetLine;
    @ManyToOne
    @JoinColumn(name = "unit_id")
    private Unit unit;
    @OneToMany(mappedBy = "good")
    private List<GoodPartner> goodPartner;
    private Boolean state;
    private String note;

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

    public String getGroup() {
        return group;
    }

    public void setGroup(String group) {
        this.group = group;
    }

    public AssetCategory getAssetCategory() {
        return assetCategory;
    }

    public void setAssetCategory(AssetCategory assetCategory) {
        this.assetCategory = assetCategory;
    }

    public AssetLine getAssetLine() {
        return assetLine;
    }

    public void setAssetLine(AssetLine assetLine) {
        this.assetLine = assetLine;
    }

    public Unit getUnit() {
        return unit;
    }

    public void setUnit(Unit unit) {
        this.unit = unit;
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

    public Boolean getType() {
        return type;
    }

    public void setType(Boolean type) {
        this.type = type;
    }

    public List<GoodPartner> getGoodPartner() {
        return goodPartner;
    }

    public void setGoodPartner(List<GoodPartner> goodPartner) {
        this.goodPartner = goodPartner;
    }

}
