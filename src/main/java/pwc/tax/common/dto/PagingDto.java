package pwc.tax.common.dto;

public class PagingDto implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    private java.lang.Integer pageNum = 1;
    private java.lang.Integer pageSize = 10;
    private java.lang.Long total;

    public PagingDto() {
    }

    public java.lang.Integer getPageNum() { return pageNum; }
    public void setPageNum(java.lang.Integer pageNum) { this.pageNum = pageNum; }
    public java.lang.Integer getPageSize() { return pageSize; }
    public void setPageSize(java.lang.Integer pageSize) { this.pageSize = pageSize; }
    public java.lang.Long getTotal() { return total; }
    public void setTotal(java.lang.Long total) { this.total = total; }
}
