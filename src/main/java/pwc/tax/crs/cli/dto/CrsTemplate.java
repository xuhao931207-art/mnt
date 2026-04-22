package pwc.tax.crs.cli.dto;

public class CrsTemplate {
    private pwc.tax.crs.cli.dto.CrsHeaderDto header;
    private java.util.List<pwc.tax.crs.cli.dto.CrsAccountInfoDto> accountInfoList;
    private java.util.List<pwc.tax.crs.cli.dto.CrsControllingPersonInfoDto> controllingPersonList;

    public CrsTemplate(pwc.tax.crs.cli.dto.CrsHeaderDto arg0, java.util.List<pwc.tax.crs.cli.dto.CrsAccountInfoDto> arg1, java.util.List<pwc.tax.crs.cli.dto.CrsControllingPersonInfoDto> arg2) {
        this.header = arg0;
        this.accountInfoList = arg1;
        this.controllingPersonList = arg2;
    }

    public CrsTemplate() {
    }

    public static CrsTemplateBuilder builder() {
        return new CrsTemplateBuilder();
    }

    public static class CrsTemplateBuilder {
        private pwc.tax.crs.cli.dto.CrsHeaderDto header;
        private java.util.List<pwc.tax.crs.cli.dto.CrsAccountInfoDto> accountInfoList;
        private java.util.List<pwc.tax.crs.cli.dto.CrsControllingPersonInfoDto> controllingPersonList;

        public CrsTemplateBuilder header(pwc.tax.crs.cli.dto.CrsHeaderDto header) {
            this.header = header;
            return this;
        }

        public CrsTemplateBuilder accountInfoList(java.util.List<pwc.tax.crs.cli.dto.CrsAccountInfoDto> accountInfoList) {
            this.accountInfoList = accountInfoList;
            return this;
        }

        public CrsTemplateBuilder controllingPersonList(java.util.List<pwc.tax.crs.cli.dto.CrsControllingPersonInfoDto> controllingPersonList) {
            this.controllingPersonList = controllingPersonList;
            return this;
        }

        public CrsTemplate build() {
            CrsTemplate instance = new CrsTemplate();
            instance.header = this.header;
            instance.accountInfoList = this.accountInfoList;
            instance.controllingPersonList = this.controllingPersonList;
            return instance;
        }
    }

    public pwc.tax.crs.cli.dto.CrsHeaderDto getHeader() {
        return this.header;
    }

    public void setHeader(pwc.tax.crs.cli.dto.CrsHeaderDto header) {
        this.header = header;
    }

    public java.util.List<pwc.tax.crs.cli.dto.CrsAccountInfoDto> getAccountInfoList() {
        return this.accountInfoList;
    }

    public void setAccountInfoList(java.util.List<pwc.tax.crs.cli.dto.CrsAccountInfoDto> accountInfoList) {
        this.accountInfoList = accountInfoList;
    }

    public java.util.List<pwc.tax.crs.cli.dto.CrsControllingPersonInfoDto> getControllingPersonList() {
        return this.controllingPersonList;
    }

    public void setControllingPersonList(java.util.List<pwc.tax.crs.cli.dto.CrsControllingPersonInfoDto> controllingPersonList) {
        this.controllingPersonList = controllingPersonList;
    }

}