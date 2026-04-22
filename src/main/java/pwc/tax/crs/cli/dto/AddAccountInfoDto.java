package pwc.tax.crs.cli.dto;

public class AddAccountInfoDto {
    private pwc.tax.crs.cli.dto.CrsAccountInfoDto crsAccountInfoDto;
    private pwc.tax.crs.cli.dto.CrsControllingPersonInfoDto crsControllingPersonInfoDto;

    public AddAccountInfoDto() {
    }

    public pwc.tax.crs.cli.dto.CrsAccountInfoDto getCrsAccountInfoDto() {
        return this.crsAccountInfoDto;
    }

    public void setCrsAccountInfoDto(pwc.tax.crs.cli.dto.CrsAccountInfoDto crsAccountInfoDto) {
        this.crsAccountInfoDto = crsAccountInfoDto;
    }

    public pwc.tax.crs.cli.dto.CrsControllingPersonInfoDto getCrsControllingPersonInfoDto() {
        return this.crsControllingPersonInfoDto;
    }

    public void setCrsControllingPersonInfoDto(pwc.tax.crs.cli.dto.CrsControllingPersonInfoDto crsControllingPersonInfoDto) {
        this.crsControllingPersonInfoDto = crsControllingPersonInfoDto;
    }

}