package pwc.tax.crs.cli.dto;

public class CRSMainDto {
    private java.util.List<pwc.tax.crs.cli.dto.CrsAccountInfoDto> infoList;
    private java.util.List<pwc.tax.crs.cli.dto.CrsControllingPersonInfoDto> controllingPersonList;

    public CRSMainDto(java.util.List<pwc.tax.crs.cli.dto.CrsAccountInfoDto> arg0, java.util.List<pwc.tax.crs.cli.dto.CrsControllingPersonInfoDto> arg1) {
        this.infoList = arg0;
        this.controllingPersonList = arg1;
    }

    public CRSMainDto() {
    }

    public static CRSMainDtoBuilder builder() {
        return new CRSMainDtoBuilder();
    }

    public static class CRSMainDtoBuilder {
        private java.util.List<pwc.tax.crs.cli.dto.CrsAccountInfoDto> infoList;
        private java.util.List<pwc.tax.crs.cli.dto.CrsControllingPersonInfoDto> controllingPersonList;

        public CRSMainDtoBuilder infoList(java.util.List<pwc.tax.crs.cli.dto.CrsAccountInfoDto> infoList) {
            this.infoList = infoList;
            return this;
        }

        public CRSMainDtoBuilder controllingPersonList(java.util.List<pwc.tax.crs.cli.dto.CrsControllingPersonInfoDto> controllingPersonList) {
            this.controllingPersonList = controllingPersonList;
            return this;
        }

        public CRSMainDto build() {
            CRSMainDto instance = new CRSMainDto();
            instance.infoList = this.infoList;
            instance.controllingPersonList = this.controllingPersonList;
            return instance;
        }
    }

    public java.util.List<pwc.tax.crs.cli.dto.CrsAccountInfoDto> getInfoList() {
        return this.infoList;
    }

    public void setInfoList(java.util.List<pwc.tax.crs.cli.dto.CrsAccountInfoDto> infoList) {
        this.infoList = infoList;
    }

    public java.util.List<pwc.tax.crs.cli.dto.CrsControllingPersonInfoDto> getControllingPersonList() {
        return this.controllingPersonList;
    }

    public void setControllingPersonList(java.util.List<pwc.tax.crs.cli.dto.CrsControllingPersonInfoDto> controllingPersonList) {
        this.controllingPersonList = controllingPersonList;
    }

}