package com.vito.akunkeuangan.service.akunkeuangan;

import com.vito.akunkeuangan.model.akunkeuangan.AkunKeuangan;
import com.vito.akunkeuangan.util.RandomUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import java.math.BigInteger;
import java.security.Principal;

@Component
public class AccountIdentifierGenerator {
    public static final BigInteger ACCOUNT_MODULO_FACTOR_AS_BIGINT = new BigInteger("97");
    private static final BigInteger _97 = BigInteger.valueOf(97L);
    private static final BigInteger _98 = BigInteger.valueOf(98L);
    private static final int IBAN_RADIX = 36;

    public AccountIdentifierGenerator() {
    }

    public String createAccountNumber(AkunKeuangan akunKeuangan) {
//        StakeholderCommonPO operator = securitiesAccount.getOperator();
//        if (operator == null) {
//            throw new RuntimeException("securities.account.missing.operator");
//        } else if (operator.getCode() == null) {
//            throw new RuntimeException("securities.account.missing.operator.code");
//        } else if (securitiesAccount.getAccountComposite().getExt().getIdnClientCode() == null) {
//            throw new RuntimeException("securities.account.missing.client.code");
//        } else {
            StringBuilder accountId = new StringBuilder();
//            String clientCode = this.resolveClientCode(securitiesAccount);
//            this.idnClientCodeValidator.verifyClientCodeFormat(clientCode);
//            accountId.append(principal.getName().toUpperCase());
            accountId.append("AKN01");
            accountId.append(RandomUtil.generate6CharRandomUppercase());
//            accountId.append(this.accountTypeNumberCache.getAccountTypeNumberAsStringFor(securitiesAccount.getSecuritiesAccountType().getIdentAccountType()));
            accountId.append(getAccountTypeNumberAsString(akunKeuangan.getAccountType()));
            accountId.append(this.generateCheckDigit(accountId.toString()));
            return accountId.toString();
//        }
    }

    public static String getAccountTypeNumberAsString(long accountTypeNumber) {
        return StringUtils.leftPad(String.valueOf(accountTypeNumber), 3, "0");
    }

    public String generateCheckDigit(String accountNumberWithoutCheckDigit) {
        StringBuilder codeIBAN = new StringBuilder();

        for(int i = 0; i < accountNumberWithoutCheckDigit.length(); ++i) {
            codeIBAN.append(Character.digit(accountNumberWithoutCheckDigit.charAt(i), 36));
        }

        BigInteger bigInt = new BigInteger(codeIBAN.toString());
        long modulo = bigInt.mod(ACCOUNT_MODULO_FACTOR_AS_BIGINT).longValue();
        return StringUtils.leftPad("" + modulo, 2, '0');
    }
}
