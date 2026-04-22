package pwc.tax.crs.cli.entity;

public class CrsAccountInfo implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    private java.lang.Long id;
    private java.lang.Integer type;
    private java.lang.String reportingId;
    private java.lang.String fiid;
    private java.lang.String reportingType;
    private java.lang.String messageRefId;
    private java.lang.String reportingPeriod;
    private java.lang.String messageTypeIndic;
    private java.lang.String accountNumber;
    private java.lang.String organisationNameEn;
    private java.lang.String organisationNameCn;
    private java.lang.String lastName;
    private java.lang.String firstName;
    private java.lang.String nameCn;
    private java.lang.String gender;
    private java.lang.String closedAccount;
    private java.lang.String dueDiligenceInd;
    private java.lang.String selfCertification;
    private java.lang.String accountHolderType;
    private java.lang.String openningFiName;
    private java.lang.String accountBalance;
    private java.lang.String balanceCurrCode;
    private java.lang.String dividend;
    private java.lang.String dividendCurrCode;
    private java.lang.String interest;
    private java.lang.String interestCurrCode;
    private java.lang.String proceeds;
    private java.lang.String proceedsCurrCode;
    private java.lang.String others;
    private java.lang.String othersCurrCode;
    private java.lang.String legalAddressType;
    private java.lang.String countryCode;
    private java.lang.String cityEn;
    private java.lang.String street;
    private java.lang.String buildingIdentifier;
    private java.lang.String suiteIdentifier;
    private java.lang.String floorIdentifier;
    private java.lang.String districtName;
    private java.lang.String pob;
    private java.lang.String postCode;
    private java.lang.String countrySubentity;
    private java.lang.String addressFreeEn;
    private java.lang.String province;
    private java.lang.String cityCn;
    private java.lang.String districtNameCn;
    private java.lang.String postCodeCn;
    private java.lang.String addressFreeCn;
    private java.lang.String phoneNo;
    private java.lang.String idType;
    private java.lang.String idNumber;
    private java.lang.String resCountryCode1;
    private java.lang.String tin1;
    private java.lang.String resCountryCode2;
    private java.lang.String tin2;
    private java.lang.String resCountryCode3;
    private java.lang.String tin3;
    private java.lang.String nationality;
    private java.lang.String birthDate;
    private java.lang.String birthCity;
    private java.lang.String birthCountryCode;
    private java.lang.String birthCountryName;
    private java.lang.String explanation;
    private java.util.Date createTime;
    private java.lang.Long createBy;
    private java.util.Date updateTime;
    private java.lang.Long updateBy;
    private java.lang.Integer isDelete;
    private java.lang.String xmlContent;
    private java.lang.Long fundId;
    private java.lang.Integer sn;
    private java.util.List<pwc.tax.crs.cli.dto.CrsControllingPersonInfoDto> controlPersons;

    public CrsAccountInfo() {
    }

    public CrsAccountInfo(pwc.tax.crs.cli.dto.CrsAccountInfoDto arg0) {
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

    public java.lang.String getReportingId() {
        return this.reportingId;
    }

    public void setReportingId(java.lang.String reportingId) {
        this.reportingId = reportingId;
    }

    public java.lang.String getFiid() {
        return this.fiid;
    }

    public void setFiid(java.lang.String fiid) {
        this.fiid = fiid;
    }

    public java.lang.String getReportingType() {
        return this.reportingType;
    }

    public void setReportingType(java.lang.String reportingType) {
        this.reportingType = reportingType;
    }

    public java.lang.String getMessageRefId() {
        return this.messageRefId;
    }

    public void setMessageRefId(java.lang.String messageRefId) {
        this.messageRefId = messageRefId;
    }

    public java.lang.String getReportingPeriod() {
        return this.reportingPeriod;
    }

    public void setReportingPeriod(java.lang.String reportingPeriod) {
        this.reportingPeriod = reportingPeriod;
    }

    public java.lang.String getMessageTypeIndic() {
        return this.messageTypeIndic;
    }

    public void setMessageTypeIndic(java.lang.String messageTypeIndic) {
        this.messageTypeIndic = messageTypeIndic;
    }

    public java.lang.String getAccountNumber() {
        return this.accountNumber;
    }

    public void setAccountNumber(java.lang.String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public java.lang.String getOrganisationNameEn() {
        return this.organisationNameEn;
    }

    public void setOrganisationNameEn(java.lang.String organisationNameEn) {
        this.organisationNameEn = organisationNameEn;
    }

    public java.lang.String getOrganisationNameCn() {
        return this.organisationNameCn;
    }

    public void setOrganisationNameCn(java.lang.String organisationNameCn) {
        this.organisationNameCn = organisationNameCn;
    }

    public java.lang.String getLastName() {
        return this.lastName;
    }

    public void setLastName(java.lang.String lastName) {
        this.lastName = lastName;
    }

    public java.lang.String getFirstName() {
        return this.firstName;
    }

    public void setFirstName(java.lang.String firstName) {
        this.firstName = firstName;
    }

    public java.lang.String getNameCn() {
        return this.nameCn;
    }

    public void setNameCn(java.lang.String nameCn) {
        this.nameCn = nameCn;
    }

    public java.lang.String getGender() {
        return this.gender;
    }

    public void setGender(java.lang.String gender) {
        this.gender = gender;
    }

    public java.lang.String getClosedAccount() {
        return this.closedAccount;
    }

    public void setClosedAccount(java.lang.String closedAccount) {
        this.closedAccount = closedAccount;
    }

    public java.lang.String getDueDiligenceInd() {
        return this.dueDiligenceInd;
    }

    public void setDueDiligenceInd(java.lang.String dueDiligenceInd) {
        this.dueDiligenceInd = dueDiligenceInd;
    }

    public java.lang.String getSelfCertification() {
        return this.selfCertification;
    }

    public void setSelfCertification(java.lang.String selfCertification) {
        this.selfCertification = selfCertification;
    }

    public java.lang.String getAccountHolderType() {
        return this.accountHolderType;
    }

    public void setAccountHolderType(java.lang.String accountHolderType) {
        this.accountHolderType = accountHolderType;
    }

    public java.lang.String getOpenningFiName() {
        return this.openningFiName;
    }

    public void setOpenningFiName(java.lang.String openningFiName) {
        this.openningFiName = openningFiName;
    }

    public java.lang.String getAccountBalance() {
        return this.accountBalance;
    }

    public void setAccountBalance(java.lang.String accountBalance) {
        this.accountBalance = accountBalance;
    }

    public java.lang.String getBalanceCurrCode() {
        return this.balanceCurrCode;
    }

    public void setBalanceCurrCode(java.lang.String balanceCurrCode) {
        this.balanceCurrCode = balanceCurrCode;
    }

    public java.lang.String getDividend() {
        return this.dividend;
    }

    public void setDividend(java.lang.String dividend) {
        this.dividend = dividend;
    }

    public java.lang.String getDividendCurrCode() {
        return this.dividendCurrCode;
    }

    public void setDividendCurrCode(java.lang.String dividendCurrCode) {
        this.dividendCurrCode = dividendCurrCode;
    }

    public java.lang.String getInterest() {
        return this.interest;
    }

    public void setInterest(java.lang.String interest) {
        this.interest = interest;
    }

    public java.lang.String getInterestCurrCode() {
        return this.interestCurrCode;
    }

    public void setInterestCurrCode(java.lang.String interestCurrCode) {
        this.interestCurrCode = interestCurrCode;
    }

    public java.lang.String getProceeds() {
        return this.proceeds;
    }

    public void setProceeds(java.lang.String proceeds) {
        this.proceeds = proceeds;
    }

    public java.lang.String getProceedsCurrCode() {
        return this.proceedsCurrCode;
    }

    public void setProceedsCurrCode(java.lang.String proceedsCurrCode) {
        this.proceedsCurrCode = proceedsCurrCode;
    }

    public java.lang.String getOthers() {
        return this.others;
    }

    public void setOthers(java.lang.String others) {
        this.others = others;
    }

    public java.lang.String getOthersCurrCode() {
        return this.othersCurrCode;
    }

    public void setOthersCurrCode(java.lang.String othersCurrCode) {
        this.othersCurrCode = othersCurrCode;
    }

    public java.lang.String getLegalAddressType() {
        return this.legalAddressType;
    }

    public void setLegalAddressType(java.lang.String legalAddressType) {
        this.legalAddressType = legalAddressType;
    }

    public java.lang.String getCountryCode() {
        return this.countryCode;
    }

    public void setCountryCode(java.lang.String countryCode) {
        this.countryCode = countryCode;
    }

    public java.lang.String getCityEn() {
        return this.cityEn;
    }

    public void setCityEn(java.lang.String cityEn) {
        this.cityEn = cityEn;
    }

    public java.lang.String getStreet() {
        return this.street;
    }

    public void setStreet(java.lang.String street) {
        this.street = street;
    }

    public java.lang.String getBuildingIdentifier() {
        return this.buildingIdentifier;
    }

    public void setBuildingIdentifier(java.lang.String buildingIdentifier) {
        this.buildingIdentifier = buildingIdentifier;
    }

    public java.lang.String getSuiteIdentifier() {
        return this.suiteIdentifier;
    }

    public void setSuiteIdentifier(java.lang.String suiteIdentifier) {
        this.suiteIdentifier = suiteIdentifier;
    }

    public java.lang.String getFloorIdentifier() {
        return this.floorIdentifier;
    }

    public void setFloorIdentifier(java.lang.String floorIdentifier) {
        this.floorIdentifier = floorIdentifier;
    }

    public java.lang.String getDistrictName() {
        return this.districtName;
    }

    public void setDistrictName(java.lang.String districtName) {
        this.districtName = districtName;
    }

    public java.lang.String getPob() {
        return this.pob;
    }

    public void setPob(java.lang.String pob) {
        this.pob = pob;
    }

    public java.lang.String getPostCode() {
        return this.postCode;
    }

    public void setPostCode(java.lang.String postCode) {
        this.postCode = postCode;
    }

    public java.lang.String getCountrySubentity() {
        return this.countrySubentity;
    }

    public void setCountrySubentity(java.lang.String countrySubentity) {
        this.countrySubentity = countrySubentity;
    }

    public java.lang.String getAddressFreeEn() {
        return this.addressFreeEn;
    }

    public void setAddressFreeEn(java.lang.String addressFreeEn) {
        this.addressFreeEn = addressFreeEn;
    }

    public java.lang.String getProvince() {
        return this.province;
    }

    public void setProvince(java.lang.String province) {
        this.province = province;
    }

    public java.lang.String getCityCn() {
        return this.cityCn;
    }

    public void setCityCn(java.lang.String cityCn) {
        this.cityCn = cityCn;
    }

    public java.lang.String getDistrictNameCn() {
        return this.districtNameCn;
    }

    public void setDistrictNameCn(java.lang.String districtNameCn) {
        this.districtNameCn = districtNameCn;
    }

    public java.lang.String getPostCodeCn() {
        return this.postCodeCn;
    }

    public void setPostCodeCn(java.lang.String postCodeCn) {
        this.postCodeCn = postCodeCn;
    }

    public java.lang.String getAddressFreeCn() {
        return this.addressFreeCn;
    }

    public void setAddressFreeCn(java.lang.String addressFreeCn) {
        this.addressFreeCn = addressFreeCn;
    }

    public java.lang.String getPhoneNo() {
        return this.phoneNo;
    }

    public void setPhoneNo(java.lang.String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public java.lang.String getIdType() {
        return this.idType;
    }

    public void setIdType(java.lang.String idType) {
        this.idType = idType;
    }

    public java.lang.String getIdNumber() {
        return this.idNumber;
    }

    public void setIdNumber(java.lang.String idNumber) {
        this.idNumber = idNumber;
    }

    public java.lang.String getResCountryCode1() {
        return this.resCountryCode1;
    }

    public void setResCountryCode1(java.lang.String resCountryCode1) {
        this.resCountryCode1 = resCountryCode1;
    }

    public java.lang.String getTin1() {
        return this.tin1;
    }

    public void setTin1(java.lang.String tin1) {
        this.tin1 = tin1;
    }

    public java.lang.String getResCountryCode2() {
        return this.resCountryCode2;
    }

    public void setResCountryCode2(java.lang.String resCountryCode2) {
        this.resCountryCode2 = resCountryCode2;
    }

    public java.lang.String getTin2() {
        return this.tin2;
    }

    public void setTin2(java.lang.String tin2) {
        this.tin2 = tin2;
    }

    public java.lang.String getResCountryCode3() {
        return this.resCountryCode3;
    }

    public void setResCountryCode3(java.lang.String resCountryCode3) {
        this.resCountryCode3 = resCountryCode3;
    }

    public java.lang.String getTin3() {
        return this.tin3;
    }

    public void setTin3(java.lang.String tin3) {
        this.tin3 = tin3;
    }

    public java.lang.String getNationality() {
        return this.nationality;
    }

    public void setNationality(java.lang.String nationality) {
        this.nationality = nationality;
    }

    public java.lang.String getBirthDate() {
        return this.birthDate;
    }

    public void setBirthDate(java.lang.String birthDate) {
        this.birthDate = birthDate;
    }

    public java.lang.String getBirthCity() {
        return this.birthCity;
    }

    public void setBirthCity(java.lang.String birthCity) {
        this.birthCity = birthCity;
    }

    public java.lang.String getBirthCountryCode() {
        return this.birthCountryCode;
    }

    public void setBirthCountryCode(java.lang.String birthCountryCode) {
        this.birthCountryCode = birthCountryCode;
    }

    public java.lang.String getBirthCountryName() {
        return this.birthCountryName;
    }

    public void setBirthCountryName(java.lang.String birthCountryName) {
        this.birthCountryName = birthCountryName;
    }

    public java.lang.String getExplanation() {
        return this.explanation;
    }

    public void setExplanation(java.lang.String explanation) {
        this.explanation = explanation;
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

    public java.lang.String getXmlContent() {
        return this.xmlContent;
    }

    public void setXmlContent(java.lang.String xmlContent) {
        this.xmlContent = xmlContent;
    }

    public java.lang.Long getFundId() {
        return this.fundId;
    }

    public void setFundId(java.lang.Long fundId) {
        this.fundId = fundId;
    }

    public java.lang.Integer getSn() {
        return this.sn;
    }

    public void setSn(java.lang.Integer sn) {
        this.sn = sn;
    }

    public java.util.List<pwc.tax.crs.cli.dto.CrsControllingPersonInfoDto> getControlPersons() {
        return this.controlPersons;
    }

    public void setControlPersons(java.util.List<pwc.tax.crs.cli.dto.CrsControllingPersonInfoDto> controlPersons) {
        this.controlPersons = controlPersons;
    }

}