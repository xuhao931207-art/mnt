package pwc.tax.crs.cli.dto;

public class CrsFundInfoDto implements java.io.Serializable {
    private java.lang.String id;
    private java.lang.String nameCn;
    private java.lang.String nameEn;
    private java.lang.String fundCode;
    private java.lang.String tin;
    private java.lang.String addressFreeCn;
    private java.lang.String addressFreeEn;
    private java.util.Date registerDate;
    private java.util.Date createTime;
    private java.lang.Long createBy;
    private java.util.Date updateTime;
    private java.lang.Long updateBy;
    private java.lang.Integer isDelete;

    public CrsFundInfoDto() {
    }

    public CrsFundInfoDto(pwc.tax.crs.cli.entity.CrsFundInfo arg0) {
        cn.hutool.core.bean.BeanUtil.copyProperties(arg0, this);
    }

    public java.lang.String getId() {
        return this.id;
    }

    public void setId(java.lang.String id) {
        this.id = id;
    }

    public java.lang.String getNameCn() {
        return this.nameCn;
    }

    public void setNameCn(java.lang.String nameCn) {
        this.nameCn = nameCn;
    }

    public java.lang.String getNameEn() {
        return this.nameEn;
    }

    public void setNameEn(java.lang.String nameEn) {
        this.nameEn = nameEn;
    }

    public java.lang.String getFundCode() {
        return this.fundCode;
    }

    public void setFundCode(java.lang.String fundCode) {
        this.fundCode = fundCode;
    }

    public java.lang.String getTin() {
        return this.tin;
    }

    public void setTin(java.lang.String tin) {
        this.tin = tin;
    }

    public java.lang.String getAddressFreeCn() {
        return this.addressFreeCn;
    }

    public void setAddressFreeCn(java.lang.String addressFreeCn) {
        this.addressFreeCn = addressFreeCn;
    }

    public java.lang.String getAddressFreeEn() {
        return this.addressFreeEn;
    }

    public void setAddressFreeEn(java.lang.String addressFreeEn) {
        this.addressFreeEn = addressFreeEn;
    }

    public java.util.Date getRegisterDate() {
        return this.registerDate;
    }

    public void setRegisterDate(java.util.Date registerDate) {
        this.registerDate = registerDate;
    }

    public java.util.Date getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(java.util.Date createTime) {
        this.createTime = createTime;
    }

    public java.lang.Long getCreateBy() {
        return this.createBy;
    }

    public void setCreateBy(java.lang.Long createBy) {
        this.createBy = createBy;
    }

    public java.util.Date getUpdateTime() {
        return this.updateTime;
    }

    public void setUpdateTime(java.util.Date updateTime) {
        this.updateTime = updateTime;
    }

    public java.lang.Long getUpdateBy() {
        return this.updateBy;
    }

    public void setUpdateBy(java.lang.Long updateBy) {
        this.updateBy = updateBy;
    }

    public java.lang.Integer getIsDelete() {
        return this.isDelete;
    }

    public void setIsDelete(java.lang.Integer isDelete) {
        this.isDelete = isDelete;
    }

}