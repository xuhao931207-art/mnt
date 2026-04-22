package pwc.tax.crs.cli.utils;

public class CRSXMLBuilderUtil {
    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(CRSXMLBuilderUtil.class);
    public static final java.lang.String STC = "stc";
    public static final java.lang.String CNCRS = "cncrs";
    public static final java.lang.String ISO = "iso";
    public static final java.lang.String STF = "stf";
    public static final java.lang.String RES = "res";
    public static javax.xml.parsers.DocumentBuilderFactory factory = javax.xml.parsers.DocumentBuilderFactory.newInstance();
    public static javax.xml.parsers.DocumentBuilder builder;

    static {
        try {
            builder = factory.newDocumentBuilder();
        } catch (javax.xml.parsers.ParserConfigurationException e) {
            throw new IllegalStateException(e);
        }
    }

    public static org.w3c.dom.Document getDocument() {
        return builder.newDocument();
    }

    public static org.w3c.dom.Element builderCNCRS(org.w3c.dom.Document document) {
        org.w3c.dom.Element root = document.createElement("CNCRS");
        document.appendChild(root);
        return root;
    }

    public static void builderMessageHeader(org.w3c.dom.Element parent, org.w3c.dom.Document document, pwc.tax.crs.cli.entity.CrsAccountInfo info) {
        org.w3c.dom.Element header = document.createElement("MessageHeader");
        appendText(document, header, "ReportingID", info.getReportingId());
        appendText(document, header, "FIID", info.getFiid());
        appendText(document, header, "ReportingType", info.getReportingType());
        appendText(document, header, "ReportingPeriod", info.getReportingPeriod());
        appendText(document, header, "MessageTypeIndic", info.getMessageTypeIndic());
        appendText(document, header, "MessageRefId", info.getMessageRefId());
        parent.appendChild(header);
    }

    public static void builderReportingGroup(org.w3c.dom.Element parent, org.w3c.dom.Document document, pwc.tax.crs.cli.entity.CrsAccountInfo accountInfo, pwc.tax.crs.cli.entity.CrsControllingPersonInfo controllingPersonInfo) {
        org.w3c.dom.Element group = document.createElement("ReportingGroup");
        group.appendChild(buildAccountReport(accountInfo, document));
        if (controllingPersonInfo != null) {
            builderControllingPerson(group, document, controllingPersonInfo);
        }
        parent.appendChild(group);
    }

    private static void builderAccountHolderIndividual(org.w3c.dom.Element parent, org.w3c.dom.Document document, pwc.tax.crs.cli.entity.CrsAccountInfo info) {
        org.w3c.dom.Element holder = document.createElement("AccountHolderIndividual");
        appendText(document, holder, "LastName", info.getLastName());
        appendText(document, holder, "FirstName", info.getFirstName());
        appendText(document, holder, "NameCn", info.getNameCn());
        parent.appendChild(holder);
    }

    public static void builderAccountHolderOrg(org.w3c.dom.Element parent, org.w3c.dom.Document document, pwc.tax.crs.cli.entity.CrsAccountInfo info) {
        org.w3c.dom.Element holder = document.createElement("AccountHolderOrg");
        appendText(document, holder, "OrganisationNameEn", info.getOrganisationNameEn());
        appendText(document, holder, "OrganisationNameCn", info.getOrganisationNameCn());
        parent.appendChild(holder);
    }

    public static void builderAddress(org.w3c.dom.Element parent, org.w3c.dom.Document document, pwc.tax.crs.cli.dto.CrsAddressDto address) {
        if (address == null) {
            return;
        }
        org.w3c.dom.Element node = document.createElement("Address");
        appendText(document, node, "CountryCode", address.getCountryCode());
        appendText(document, node, "CityEn", address.getCityEn());
        appendText(document, node, "Street", address.getStreet());
        appendText(document, node, "AddressFreeEn", address.getAddressFreeEn());
        appendText(document, node, "Province", address.getProvince());
        appendText(document, node, "CityCn", address.getCityCn());
        appendText(document, node, "AddressFreeCn", address.getAddressFreeCn());
        parent.appendChild(node);
    }

    public static java.lang.String buildPersonXml(java.util.List<pwc.tax.crs.cli.entity.CrsAccountInfo> accounts, pwc.tax.crs.cli.dto.CrsHeaderDto header) throws javax.xml.transform.TransformerException, java.io.IOException {
        org.w3c.dom.Document document = getDocument();
        org.w3c.dom.Element root = builderCNCRS(document);
        builderMessageHeaderV2(root, document, header);
        buildPersonReportingGroupV2(root, document, accounts);
        return toXml(document);
    }

    public static java.lang.String builderXml(pwc.tax.crs.cli.entity.CrsAccountInfo accountInfo, pwc.tax.crs.cli.entity.CrsControllingPersonInfo controllingPersonInfo) throws javax.xml.transform.TransformerException, java.io.IOException {
        org.w3c.dom.Document document = getDocument();
        org.w3c.dom.Element root = builderCNCRS(document);
        builderMessageHeader(root, document, accountInfo);
        builderReportingGroup(root, document, accountInfo, controllingPersonInfo);
        return toXml(document);
    }

    public static void builderControllingPerson(org.w3c.dom.Element parent, org.w3c.dom.Document document, pwc.tax.crs.cli.entity.CrsControllingPersonInfo person) {
        org.w3c.dom.Element node = document.createElement("ControllingPerson");
        appendText(document, node, "LastName", person.getLastName());
        appendText(document, node, "FirstName", person.getFirstName());
        appendText(document, node, "NameCn", person.getNameCn());
        appendText(document, node, "CountryCode", person.getCountryCode());
        parent.appendChild(node);
    }

    public static void builderBirthInfo(org.w3c.dom.Element parent, org.w3c.dom.Document document, pwc.tax.crs.cli.dto.CrsBirthdayDto birthday) {
        if (birthday == null) {
            return;
        }
        org.w3c.dom.Element node = document.createElement("BirthInfo");
        appendText(document, node, "BirthDate", birthday.getBirthDate());
        appendText(document, node, "BirthCity", birthday.getBirthCity());
        appendText(document, node, "BirthCountryCode", birthday.getBirthCountryCode());
        appendText(document, node, "BirthCountryName", birthday.getBirthCountryName());
        parent.appendChild(node);
    }

    public static void main(java.lang.String[] args) throws javax.xml.transform.TransformerException {
        log.info("Recovered CRSXMLBuilderUtil main placeholder");
    }

    public static java.lang.String formatSn(int sn, int length) {
        return java.lang.String.format("%0" + length + "d", sn);
    }

    public static java.lang.String roundToTwoDecimalPlaces(java.lang.String value) {
        if (value == null || value.trim().isEmpty()) {
            return value;
        }
        java.math.BigDecimal decimal = new java.math.BigDecimal(value);
        return decimal.setScale(2, java.math.RoundingMode.HALF_UP).toPlainString();
    }

    public static void builderMessageHeaderV2(org.w3c.dom.Element parent, org.w3c.dom.Document document, pwc.tax.crs.cli.dto.CrsHeaderDto header) {
        if (header == null) {
            return;
        }
        org.w3c.dom.Element node = document.createElement("MessageHeader");
        appendText(document, node, "ReportingID", header.getReportingId());
        appendText(document, node, "FIID", header.getFiid());
        appendText(document, node, "ReportingType", header.getReportingType());
        appendText(document, node, "ReportingPeriod", header.getReportingPeriod());
        appendText(document, node, "MessageTypeIndic", header.getMessageTypeIndic());
        appendText(document, node, "DueDiligenceInd", header.getDueDiligenceInd());
        appendText(document, node, "MessageRefId", header.getMessageRefId());
        parent.appendChild(node);
    }

    public static org.w3c.dom.Element buildAccountReport(pwc.tax.crs.cli.entity.CrsAccountInfo accountInfo, org.w3c.dom.Document document) {
        org.w3c.dom.Element report = document.createElement("AccountReport");
        appendText(document, report, "AccountNumber", accountInfo.getAccountNumber());
        appendText(document, report, "AccountBalance", accountInfo.getAccountBalance());
        appendText(document, report, "BalanceCurrCode", accountInfo.getBalanceCurrCode());
        appendText(document, report, "ClosedAccount", accountInfo.getClosedAccount());
        if (accountInfo.getOrganisationNameEn() != null || accountInfo.getOrganisationNameCn() != null) {
            builderAccountHolderOrg(report, document, accountInfo);
        } else {
            builderAccountHolderIndividual(report, document, accountInfo);
        }
        return report;
    }

    public static void buildPersonReportingGroupV2(org.w3c.dom.Element parent, org.w3c.dom.Document document, java.util.List<pwc.tax.crs.cli.entity.CrsAccountInfo> accounts) {
        if (accounts == null) {
            return;
        }
        for (pwc.tax.crs.cli.entity.CrsAccountInfo account : accounts) {
            org.w3c.dom.Element group = document.createElement("ReportingGroup");
            group.appendChild(buildAccountReport(account, document));
            parent.appendChild(group);
        }
    }

    private static void appendText(org.w3c.dom.Document document, org.w3c.dom.Element parent, java.lang.String name, java.lang.String value) {
        if (value == null || value.isEmpty()) {
            return;
        }
        org.w3c.dom.Element child = document.createElement(name);
        child.appendChild(document.createTextNode(value));
        parent.appendChild(child);
    }

    private static java.lang.String toXml(org.w3c.dom.Document document) throws javax.xml.transform.TransformerException {
        javax.xml.transform.Transformer transformer = javax.xml.transform.TransformerFactory.newInstance().newTransformer();
        transformer.setOutputProperty(javax.xml.transform.OutputKeys.ENCODING, "UTF-8");
        transformer.setOutputProperty(javax.xml.transform.OutputKeys.INDENT, "yes");
        java.io.StringWriter writer = new java.io.StringWriter();
        transformer.transform(new javax.xml.transform.dom.DOMSource(document), new javax.xml.transform.stream.StreamResult(writer));
        return writer.toString();
    }
}
