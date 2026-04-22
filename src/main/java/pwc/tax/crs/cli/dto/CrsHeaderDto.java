package pwc.tax.crs.cli.dto;

public class CrsHeaderDto {
    private java.lang.String reportingId;
    private java.lang.String fiid;
    private java.lang.String reportingType;
    private java.lang.String reportingPeriod;
    private java.lang.String messageTypeIndic;
    private java.lang.String dueDiligenceInd;
    private java.lang.String messageRefId;

    public CrsHeaderDto(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4, java.lang.String arg5, java.lang.String arg6) {
        this.reportingId = arg0;
        this.fiid = arg1;
        this.reportingType = arg2;
        this.reportingPeriod = arg3;
        this.messageTypeIndic = arg4;
        this.dueDiligenceInd = arg5;
        this.messageRefId = arg6;
    }

    public CrsHeaderDto() {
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

    public java.lang.String getDueDiligenceInd() {
        return this.dueDiligenceInd;
    }

    public void setDueDiligenceInd(java.lang.String dueDiligenceInd) {
        this.dueDiligenceInd = dueDiligenceInd;
    }

    public java.lang.String getMessageRefId() {
        return this.messageRefId;
    }

    public void setMessageRefId(java.lang.String messageRefId) {
        this.messageRefId = messageRefId;
    }

}