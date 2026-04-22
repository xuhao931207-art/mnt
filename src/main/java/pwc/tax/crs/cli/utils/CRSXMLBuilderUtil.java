package pwc.tax.crs.cli.utils;

import java.io.IOException;
import java.io.StringWriter;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import pwc.tax.crs.cli.dto.CrsAddressDto;
import pwc.tax.crs.cli.dto.CrsBirthdayDto;
import pwc.tax.crs.cli.dto.CrsHeaderDto;
import pwc.tax.crs.cli.entity.CrsAccountInfo;
import pwc.tax.crs.cli.entity.CrsControllingPersonInfo;

/**
 * CRS XML 报文组装工具。
 */
public class CRSXMLBuilderUtil {
    private static final Logger log = LoggerFactory.getLogger(CRSXMLBuilderUtil.class);

    public static final String STC = "stc";
    public static final String CNCRS = "cncrs";
    public static final String ISO = "iso";
    public static final String STF = "stf";
    public static final String RES = "res";

    private static final DocumentBuilderFactory DOCUMENT_BUILDER_FACTORY = DocumentBuilderFactory.newInstance();
    private static final DocumentBuilder DOCUMENT_BUILDER;

    static {
        try {
            DOCUMENT_BUILDER = DOCUMENT_BUILDER_FACTORY.newDocumentBuilder();
        } catch (ParserConfigurationException exception) {
            throw new IllegalStateException(exception);
        }
    }

    public static Document getDocument() {
        return DOCUMENT_BUILDER.newDocument();
    }

    public static Element buildCncrsRoot(Document document) {
        Element root = document.createElement("CNCRS");
        document.appendChild(root);
        return root;
    }

    public static void buildMessageHeader(Element parent, Document document, CrsAccountInfo accountInfo) {
        Element header = document.createElement("MessageHeader");
        appendText(document, header, "ReportingID", accountInfo.getReportingId());
        appendText(document, header, "FIID", accountInfo.getFiid());
        appendText(document, header, "ReportingType", accountInfo.getReportingType());
        appendText(document, header, "ReportingPeriod", accountInfo.getReportingPeriod());
        appendText(document, header, "MessageTypeIndic", accountInfo.getMessageTypeIndic());
        appendText(document, header, "MessageRefId", accountInfo.getMessageRefId());
        parent.appendChild(header);
    }

    public static void buildReportingGroup(Element parent, Document document, CrsAccountInfo accountInfo,
                                           CrsControllingPersonInfo controllingPersonInfo) {
        Element reportingGroup = document.createElement("ReportingGroup");
        reportingGroup.appendChild(buildAccountReport(accountInfo, document));
        if (controllingPersonInfo != null) {
            buildControllingPerson(reportingGroup, document, controllingPersonInfo);
        }
        parent.appendChild(reportingGroup);
    }

    private static void buildAccountHolderIndividual(Element parent, Document document, CrsAccountInfo accountInfo) {
        Element accountHolder = document.createElement("AccountHolderIndividual");
        appendText(document, accountHolder, "LastName", accountInfo.getLastName());
        appendText(document, accountHolder, "FirstName", accountInfo.getFirstName());
        appendText(document, accountHolder, "NameCn", accountInfo.getNameCn());
        parent.appendChild(accountHolder);
    }

    public static void buildAccountHolderOrg(Element parent, Document document, CrsAccountInfo accountInfo) {
        Element accountHolder = document.createElement("AccountHolderOrg");
        appendText(document, accountHolder, "OrganisationNameEn", accountInfo.getOrganisationNameEn());
        appendText(document, accountHolder, "OrganisationNameCn", accountInfo.getOrganisationNameCn());
        parent.appendChild(accountHolder);
    }

    public static void buildAddress(Element parent, Document document, CrsAddressDto address) {
        if (address == null) {
            return;
        }

        Element addressNode = document.createElement("Address");
        appendText(document, addressNode, "CountryCode", address.getCountryCode());
        appendText(document, addressNode, "CityEn", address.getCityEn());
        appendText(document, addressNode, "Street", address.getStreet());
        appendText(document, addressNode, "AddressFreeEn", address.getAddressFreeEn());
        appendText(document, addressNode, "Province", address.getProvince());
        appendText(document, addressNode, "CityCn", address.getCityCn());
        appendText(document, addressNode, "AddressFreeCn", address.getAddressFreeCn());
        parent.appendChild(addressNode);
    }

    public static String buildPersonXml(List<CrsAccountInfo> accounts, CrsHeaderDto header)
        throws TransformerException, IOException {
        Document document = getDocument();
        Element root = buildCncrsRoot(document);
        buildMessageHeaderV2(root, document, header);
        buildPersonReportingGroupV2(root, document, accounts);
        return toXml(document);
    }

    public static String buildXml(CrsAccountInfo accountInfo, CrsControllingPersonInfo controllingPersonInfo)
        throws TransformerException, IOException {
        Document document = getDocument();
        Element root = buildCncrsRoot(document);
        buildMessageHeader(root, document, accountInfo);
        buildReportingGroup(root, document, accountInfo, controllingPersonInfo);
        return toXml(document);
    }

    public static void buildControllingPerson(Element parent, Document document, CrsControllingPersonInfo personInfo) {
        Element controllingPersonNode = document.createElement("ControllingPerson");
        appendText(document, controllingPersonNode, "LastName", personInfo.getLastName());
        appendText(document, controllingPersonNode, "FirstName", personInfo.getFirstName());
        appendText(document, controllingPersonNode, "NameCn", personInfo.getNameCn());
        appendText(document, controllingPersonNode, "CountryCode", personInfo.getCountryCode());
        parent.appendChild(controllingPersonNode);
    }

    public static void buildBirthInfo(Element parent, Document document, CrsBirthdayDto birthday) {
        if (birthday == null) {
            return;
        }

        Element birthInfoNode = document.createElement("BirthInfo");
        appendText(document, birthInfoNode, "BirthDate", birthday.getBirthDate());
        appendText(document, birthInfoNode, "BirthCity", birthday.getBirthCity());
        appendText(document, birthInfoNode, "BirthCountryCode", birthday.getBirthCountryCode());
        appendText(document, birthInfoNode, "BirthCountryName", birthday.getBirthCountryName());
        parent.appendChild(birthInfoNode);
    }

    public static void main(String[] args) {
        log.info("Recovered CRSXMLBuilderUtil main placeholder");
    }

    public static String formatSn(int serialNumber, int length) {
        return String.format("%0" + length + "d", serialNumber);
    }

    public static String roundToTwoDecimalPlaces(String value) {
        if (value == null || value.trim().isEmpty()) {
            return value;
        }

        BigDecimal decimal = new BigDecimal(value);
        return decimal.setScale(2, RoundingMode.HALF_UP).toPlainString();
    }

    public static void buildMessageHeaderV2(Element parent, Document document, CrsHeaderDto header) {
        if (header == null) {
            return;
        }

        Element messageHeader = document.createElement("MessageHeader");
        appendText(document, messageHeader, "ReportingID", header.getReportingId());
        appendText(document, messageHeader, "FIID", header.getFiid());
        appendText(document, messageHeader, "ReportingType", header.getReportingType());
        appendText(document, messageHeader, "ReportingPeriod", header.getReportingPeriod());
        appendText(document, messageHeader, "MessageTypeIndic", header.getMessageTypeIndic());
        appendText(document, messageHeader, "DueDiligenceInd", header.getDueDiligenceInd());
        appendText(document, messageHeader, "MessageRefId", header.getMessageRefId());
        parent.appendChild(messageHeader);
    }

    public static Element buildAccountReport(CrsAccountInfo accountInfo, Document document) {
        Element accountReport = document.createElement("AccountReport");
        appendText(document, accountReport, "AccountNumber", accountInfo.getAccountNumber());
        appendText(document, accountReport, "AccountBalance", accountInfo.getAccountBalance());
        appendText(document, accountReport, "BalanceCurrCode", accountInfo.getBalanceCurrCode());
        appendText(document, accountReport, "ClosedAccount", accountInfo.getClosedAccount());

        if (accountInfo.getOrganisationNameEn() != null || accountInfo.getOrganisationNameCn() != null) {
            buildAccountHolderOrg(accountReport, document, accountInfo);
        } else {
            buildAccountHolderIndividual(accountReport, document, accountInfo);
        }
        return accountReport;
    }

    public static void buildPersonReportingGroupV2(Element parent, Document document, List<CrsAccountInfo> accounts) {
        if (accounts == null) {
            return;
        }

        for (CrsAccountInfo accountInfo : accounts) {
            Element reportingGroup = document.createElement("ReportingGroup");
            reportingGroup.appendChild(buildAccountReport(accountInfo, document));
            parent.appendChild(reportingGroup);
        }
    }

    private static void appendText(Document document, Element parent, String nodeName, String nodeValue) {
        if (nodeValue == null || nodeValue.isEmpty()) {
            return;
        }

        Element child = document.createElement(nodeName);
        child.appendChild(document.createTextNode(nodeValue));
        parent.appendChild(child);
    }

    private static String toXml(Document document) throws TransformerException {
        Transformer transformer = TransformerFactory.newInstance().newTransformer();
        transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");

        StringWriter writer = new StringWriter();
        transformer.transform(new DOMSource(document), new StreamResult(writer));
        return writer.toString();
    }
}
