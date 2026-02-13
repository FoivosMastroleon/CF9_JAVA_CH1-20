package gr.aueb.cf.cf9.ch18.bankapp.validation;

import gr.aueb.cf.cf9.ch18.bankapp.dto.AccountDepositDTO;
import gr.aueb.cf.cf9.ch18.bankapp.dto.AccountInsertDTO;
import gr.aueb.cf.cf9.ch18.bankapp.dto.AccountWithdrawalDTO;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class Validator {

    private Validator() {

    }

    public static Map<String, String> validateInsertDTO(AccountInsertDTO insertDTO) {
        Map<String, String> errors = new HashMap<>();

        if (insertDTO.iban() == null || !insertDTO.iban().trim().matches("GR\\d{3,25}")) {
            errors.put("iban", "Το iban πρέπει να αποτελείται απο 3-25 ψηφία. ");
        }

        if (insertDTO.balance() == null || insertDTO.balance().compareTo(BigDecimal.ZERO) < 0) {
            errors.put("balance", "Το υπόλοιπο δεν μπορεί να είναι αρνητικό. ") ;
        }
         return errors;
    }


    public static Map<String, String> validateDepositDTO(AccountDepositDTO depositDTO) {
        Map<String, String> errors = new HashMap<>();
        if (depositDTO.iban() == null || !depositDTO.iban().trim().matches("GR\\d{3,25}")) {
            errors.put("iban", "Το iban πρέπει να αποτελείται απο 3-25 ψηφία. ");

        }

        if (depositDTO.amount() == null || depositDTO.amount().compareTo(BigDecimal.ZERO) < 0) {
            errors.put("amount", "Το ποσό πρέπει να είναι μεγαλύτερο του μηδενός. ");
            return errors;

        }
        return errors;
    }

    public static Map<String, String> validateWithdrawalDTO(AccountWithdrawalDTO withdrawalDTO) {
        Map<String, String> errors = new HashMap<>();

        if (withdrawalDTO.iban() == null || !withdrawalDTO.iban().trim().matches("GR\\d{3,25}")) {
            errors.put("iban", "Το iban πρέπει να αποτελείται απο 3-25 ψηφία. ");

        }

        if (withdrawalDTO.amount() == null || withdrawalDTO.amount().compareTo(BigDecimal.ZERO) < 0) {
            errors.put("amount", "Το ποσό πρέπει να είναι μεγαλύτερο του μηδενός. ");
            return errors;
        }
        return  errors;
    }


    public static Map<String, String> validateIban(String iban){

        Map<String, String> errors = new HashMap<>();

        if (iban == null || !iban.trim().matches("GR\\d{3,25}")) {
            errors.put("iban", "IBAN must start with GR and must have 3-25 digits.");
        }

        return errors;
    }
}
