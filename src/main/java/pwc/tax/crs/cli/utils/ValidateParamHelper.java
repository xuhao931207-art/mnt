package pwc.tax.crs.cli.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pwc.tax.common.exceptions.BusinessException;
import pwc.tax.crs.cli.dto.AddAccountInfoDto;
import pwc.tax.crs.cli.dto.CrsAccountInfoDto;

/**
 * 参数校验工具。
 */
public class ValidateParamHelper {
    private static final Logger log = LoggerFactory.getLogger(ValidateParamHelper.class);

    public static void validateParam(AddAccountInfoDto requestDto) {
        if (requestDto == null || requestDto.getCrsAccountInfoDto() == null) {
            throw new BusinessException("crsAccountInfoDto must not be null");
        }

        CrsAccountInfoDto accountInfo = requestDto.getCrsAccountInfoDto();
        requireNotBlank(accountInfo.getReportingId(), "reportingId must not be blank");
        if (accountInfo.getReportingId().length() > 50) {
            throw new BusinessException("reportingId length must be <= 50");
        }

        requireNotBlank(accountInfo.getFiid(), "fiid must not be blank");
        if (accountInfo.getFiid().length() != 14) {
            throw new BusinessException("fiid length must be 14");
        }

        requireNotBlank(accountInfo.getReportingType(), "reportingType must not be blank");
        requireNotBlank(accountInfo.getReportingPeriod(), "reportingPeriod must not be blank");
        requireNotBlank(accountInfo.getMessageTypeIndic(), "messageTypeIndic must not be blank");
        requireNotBlank(accountInfo.getAccountNumber(), "accountNumber must not be blank");
        requireNotBlank(accountInfo.getClosedAccount(), "closedAccount must not be blank");
        requireNotBlank(accountInfo.getSelfCertification(), "selfCertification must not be blank");
        requireNotBlank(accountInfo.getAccountHolderType(), "accountHolderType must not be blank");

        log.debug("validateParam recovered in simplified form");
    }

    private static void requireNotBlank(String value, String message) {
        if (value == null || value.trim().isEmpty()) {
            throw new BusinessException(message);
        }
    }
}
