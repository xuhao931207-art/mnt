package pwc.tax.crs.cli.utils;

public class ValidateParamHelper {
    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(ValidateParamHelper.class);
    private static java.lang.String[] countryCode = new java.lang.String[0];
    private static java.lang.String[] idType = new java.lang.String[0];

    public static void validateParam(pwc.tax.crs.cli.dto.AddAccountInfoDto dto) {
        if (dto == null || dto.getCrsAccountInfoDto() == null) {
            throw new pwc.tax.common.exceptions.BusinessException("crsAccountInfoDto must not be null");
        }
        pwc.tax.crs.cli.dto.CrsAccountInfoDto account = dto.getCrsAccountInfoDto();
        requireNotBlank(account.getReportingId(), "reportingId must not be blank");
        if (account.getReportingId().length() > 50) {
            throw new pwc.tax.common.exceptions.BusinessException("reportingId length must be <= 50");
        }
        requireNotBlank(account.getFiid(), "fiid must not be blank");
        if (account.getFiid().length() != 14) {
            throw new pwc.tax.common.exceptions.BusinessException("fiid length must be 14");
        }
        requireNotBlank(account.getReportingType(), "reportingType must not be blank");
        requireNotBlank(account.getReportingPeriod(), "reportingPeriod must not be blank");
        requireNotBlank(account.getMessageTypeIndic(), "messageTypeIndic must not be blank");
        requireNotBlank(account.getAccountNumber(), "accountNumber must not be blank");
        requireNotBlank(account.getClosedAccount(), "closedAccount must not be blank");
        requireNotBlank(account.getSelfCertification(), "selfCertification must not be blank");
        requireNotBlank(account.getAccountHolderType(), "accountHolderType must not be blank");
        log.debug("validateParam recovered in simplified form");
    }

    private static void requireNotBlank(java.lang.String value, java.lang.String message) {
        if (value == null || value.trim().isEmpty()) {
            throw new pwc.tax.common.exceptions.BusinessException(message);
        }
    }
}
