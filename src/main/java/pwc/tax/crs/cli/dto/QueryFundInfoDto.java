package pwc.tax.crs.cli.dto;

public class QueryFundInfoDto {
    private java.lang.String nameCn;
    private pwc.tax.common.dto.PagingDto page;

    public QueryFundInfoDto() {
    }

    public java.lang.String getNameCn() {
        return this.nameCn;
    }

    public void setNameCn(java.lang.String nameCn) {
        this.nameCn = nameCn;
    }

    public pwc.tax.common.dto.PagingDto getPage() {
        return this.page;
    }

    public void setPage(pwc.tax.common.dto.PagingDto page) {
        this.page = page;
    }

}