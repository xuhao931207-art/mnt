package pwc.tax.crs.cli.utils;

import java.io.IOException;
import java.io.InputStream;
import java.time.Year;
import java.util.ArrayList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pwc.tax.crs.cli.dto.CRSMainDto;
import pwc.tax.crs.cli.dto.CrsResult;
import pwc.tax.crs.cli.dto.CrsTemplate;
import pwc.tax.crs.cli.enums.CrsAccountType;

/**
 * CRS XML 构建入口（当前为占位实现）。
 */
public class CRSUtil {
    private static final Logger log = LoggerFactory.getLogger(CRSUtil.class);

    private static CRSMainDto extractAndBuildXml(InputStream inputStream, String type) {
        return new CRSMainDto();
    }

    public static CrsResult buildXml(InputStream inputStream, CrsAccountType type, int serialNumber) throws IOException {
        log.warn("CRSUtil.buildXml was recovered as a compilable placeholder. "
            + "See decompile-reference/CRSUtil.javap.txt for bytecode detail.");

        String messageRefId = "RE" + Year.now() + CRSXMLBuilderUtil.formatSn(serialNumber, 8);
        CrsResult result = new CrsResult();
        result.setType(type == null ? null : type.name());
        result.setMessageRefId(messageRefId);
        result.setAccounts(new ArrayList<>());
        result.setXml("<!-- Placeholder recovered source. Original Excel parsing logic needs manual completion. -->\n<CNCRS/>");
        return result;
    }

    private static CrsTemplate readFromTemplate(InputStream inputStream, String type, int serialNumber) throws IOException {
        return new CrsTemplate();
    }
}
