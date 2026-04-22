package pwc.tax.crs.cli.dto;

public class CrsFundPossessorInfoDto implements java.io.Serializable {
    private java.lang.Long id;
    private java.lang.Integer type;
    private java.lang.String name;
    private java.lang.Integer taxResidencyType;
    private java.lang.Integer isNonresidentIndividual;
    private java.lang.Integer orgType;
    private java.lang.Integer investmentOrgType;
    private java.lang.Integer isImplementCrs;
    private java.lang.Integer nonfinancialInstitutionType;
    private java.lang.Integer controllingPersonTaxResidencyType;
    private java.lang.Integer isChinaTaxResidency;
    private java.lang.Integer isPassiveNonfinancialInstitutions;
    private java.lang.Integer isControllingPersonNonresident;
    private java.lang.String controllingPerson;
    private java.lang.Integer isIdentityDocument;
    private java.lang.Integer isExistIssue;
    private java.lang.Integer declareType;
    private java.lang.Integer nondeclareType;
    private java.lang.String email;
    private java.lang.String file;
    private java.lang.String period;
    private java.lang.Long fundId;
    private java.util.Date createTime;
    private java.lang.Long createBy;
    private java.util.Date updateTime;
    private java.lang.Long updateBy;
    private java.lang.Integer isDelete;

    public CrsFundPossessorInfoDto() {
    }

    public CrsFundPossessorInfoDto(pwc.tax.crs.cli.entity.CrsFundPossessorInfo arg0) {
        cn.hutool.core.bean.BeanUtil.copyProperties(arg0, this);
    }

    public java.lang.Long getId() {
        return this.id;
    }

    public void setId(java.lang.Long id) {
        this.id = id;
    }

    public java.lang.Integer getType() {
        return this.type;
    }

    public void setType(java.lang.Integer type) {
        this.type = type;
    }

    public java.lang.String getName() {
        return this.name;
    }

    public void setName(java.lang.String name) {
        this.name = name;
    }

    public java.lang.Integer getTaxResidencyType() {
        return this.taxResidencyType;
    }

    public void setTaxResidencyType(java.lang.Integer taxResidencyType) {
        this.taxResidencyType = taxResidencyType;
    }

    public java.lang.Integer getIsNonresidentIndividual() {
        return this.isNonresidentIndividual;
    }

    public void setIsNonresidentIndividual(java.lang.Integer isNonresidentIndividual) {
        this.isNonresidentIndividual = isNonresidentIndividual;
    }

    public java.lang.Integer getOrgType() {
        return this.orgType;
    }

    public void setOrgType(java.lang.Integer orgType) {
        this.orgType = orgType;
    }

    public java.lang.Integer getInvestmentOrgType() {
        return this.investmentOrgType;
    }

    public void setInvestmentOrgType(java.lang.Integer investmentOrgType) {
        this.investmentOrgType = investmentOrgType;
    }

    public java.lang.Integer getIsImplementCrs() {
        return this.isImplementCrs;
    }

    public void setIsImplementCrs(java.lang.Integer isImplementCrs) {
        this.isImplementCrs = isImplementCrs;
    }

    public java.lang.Integer getNonfinancialInstitutionType() {
        return this.nonfinancialInstitutionType;
    }

    public void setNonfinancialInstitutionType(java.lang.Integer nonfinancialInstitutionType) {
        this.nonfinancialInstitutionType = nonfinancialInstitutionType;
    }

    public java.lang.Integer getControllingPersonTaxResidencyType() {
        return this.controllingPersonTaxResidencyType;
    }

    public void setControllingPersonTaxResidencyType(java.lang.Integer controllingPersonTaxResidencyType) {
        this.controllingPersonTaxResidencyType = controllingPersonTaxResidencyType;
    }

    public java.lang.Integer getIsChinaTaxResidency() {
        return this.isChinaTaxResidency;
    }

    public void setIsChinaTaxResidency(java.lang.Integer isChinaTaxResidency) {
        this.isChinaTaxResidency = isChinaTaxResidency;
    }

    public java.lang.Integer getIsPassiveNonfinancialInstitutions() {
        return this.isPassiveNonfinancialInstitutions;
    }

    public void setIsPassiveNonfinancialInstitutions(java.lang.Integer isPassiveNonfinancialInstitutions) {
        this.isPassiveNonfinancialInstitutions = isPassiveNonfinancialInstitutions;
    }

    public java.lang.Integer getIsControllingPersonNonresident() {
        return this.isControllingPersonNonresident;
    }

    public void setIsControllingPersonNonresident(java.lang.Integer isControllingPersonNonresident) {
        this.isControllingPersonNonresident = isControllingPersonNonresident;
    }

    public java.lang.String getControllingPerson() {
        return this.controllingPerson;
    }

    public void setControllingPerson(java.lang.String controllingPerson) {
        this.controllingPerson = controllingPerson;
    }

    public java.lang.Integer getIsIdentityDocument() {
        return this.isIdentityDocument;
    }

    public void setIsIdentityDocument(java.lang.Integer isIdentityDocument) {
        this.isIdentityDocument = isIdentityDocument;
    }

    public java.lang.Integer getIsExistIssue() {
        return this.isExistIssue;
    }

    public void setIsExistIssue(java.lang.Integer isExistIssue) {
        this.isExistIssue = isExistIssue;
    }

    public java.lang.Integer getDeclareType() {
        return this.declareType;
    }

    public void setDeclareType(java.lang.Integer declareType) {
        this.declareType = declareType;
    }

    public java.lang.Integer getNondeclareType() {
        return this.nondeclareType;
    }

    public void setNondeclareType(java.lang.Integer nondeclareType) {
        this.nondeclareType = nondeclareType;
    }

    public java.lang.String getEmail() {
        return this.email;
    }

    public void setEmail(java.lang.String email) {
        this.email = email;
    }

    public java.lang.String getFile() {
        return this.file;
    }

    public void setFile(java.lang.String file) {
        this.file = file;
    }

    public java.lang.String getPeriod() {
        return this.period;
    }

    public void setPeriod(java.lang.String period) {
        this.period = period;
    }

    public java.lang.Long getFundId() {
        return this.fundId;
    }

    public void setFundId(java.lang.Long fundId) {
        this.fundId = fundId;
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