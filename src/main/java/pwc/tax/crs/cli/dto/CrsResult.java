package pwc.tax.crs.cli.dto;

public class CrsResult {
    private java.lang.String xml;
    private java.lang.String messageRefId;
    private java.lang.String type;
    private java.util.List<pwc.tax.crs.cli.dto.CrsAccountInfoDto> accounts;

    public CrsResult(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.util.List<pwc.tax.crs.cli.dto.CrsAccountInfoDto> arg3) {
        this.xml = arg0;
        this.messageRefId = arg1;
        this.type = arg2;
        this.accounts = arg3;
    }

    public CrsResult() {
    }

    public static CrsResultBuilder builder() {
        return new CrsResultBuilder();
    }

    public static class CrsResultBuilder {
        private java.lang.String xml;
        private java.lang.String messageRefId;
        private java.lang.String type;
        private java.util.List<pwc.tax.crs.cli.dto.CrsAccountInfoDto> accounts;

        public CrsResultBuilder xml(java.lang.String xml) {
            this.xml = xml;
            return this;
        }

        public CrsResultBuilder messageRefId(java.lang.String messageRefId) {
            this.messageRefId = messageRefId;
            return this;
        }

        public CrsResultBuilder type(java.lang.String type) {
            this.type = type;
            return this;
        }

        public CrsResultBuilder accounts(java.util.List<pwc.tax.crs.cli.dto.CrsAccountInfoDto> accounts) {
            this.accounts = accounts;
            return this;
        }

        public CrsResult build() {
            CrsResult instance = new CrsResult();
            instance.xml = this.xml;
            instance.messageRefId = this.messageRefId;
            instance.type = this.type;
            instance.accounts = this.accounts;
            return instance;
        }
    }

    public java.lang.String getXml() {
        return this.xml;
    }

    public void setXml(java.lang.String xml) {
        this.xml = xml;
    }

    public java.lang.String getMessageRefId() {
        return this.messageRefId;
    }

    public void setMessageRefId(java.lang.String messageRefId) {
        this.messageRefId = messageRefId;
    }

    public java.lang.String getType() {
        return this.type;
    }

    public void setType(java.lang.String type) {
        this.type = type;
    }

    public java.util.List<pwc.tax.crs.cli.dto.CrsAccountInfoDto> getAccounts() {
        return this.accounts;
    }

    public void setAccounts(java.util.List<pwc.tax.crs.cli.dto.CrsAccountInfoDto> accounts) {
        this.accounts = accounts;
    }

}