package pwc.tax.crs.cli.enums;

public enum CrsAccountType {
    PERSON("excel/person.xml"),
    ORG_NO_PERSON("excel/orgNoPerson.xml"),
    ORG("excel/org.xml");

    private final java.lang.String template;

    CrsAccountType(java.lang.String template) {
        this.template = template;
    }

    public java.lang.String getTemplate() {
        return template;
    }
}
