package pwc.tax.crs.cli.dto;

public class QueryAccountInfoDto {
    private java.lang.String accountNumber;
    private java.lang.String name;
    private java.lang.Long fundId;
    private java.lang.String period;
    private pwc.tax.common.dto.PagingDto page;

    public QueryAccountInfoDto() {
    }

    public java.lang.String getAccountNumber() {
        return this.accountNumber;
    }

    public void setAccountNumber(java.lang.String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public java.lang.String getName() {
        return this.name;
    }

    public void setName(java.lang.String name) {
        this.name = name;
    }

    public java.lang.Long getFundId() {
        return this.fundId;
    }

    public void setFundId(java.lang.Long fundId) {
        this.fundId = fundId;
    }

    public java.lang.String getPeriod() {
        return this.period;
    }

    public void setPeriod(java.lang.String period) {
        this.period = period;
    }

    public pwc.tax.common.dto.PagingDto getPage() {
        return this.page;
    }

    public void setPage(pwc.tax.common.dto.PagingDto page) {
        this.page = page;
    }

}