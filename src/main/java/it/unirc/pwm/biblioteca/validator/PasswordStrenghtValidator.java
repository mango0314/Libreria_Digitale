package it.unirc.pwm.biblioteca.validator;

import java.util.regex.Pattern;

import org.apache.struts2.validator.ValidationException;
import org.apache.struts2.validator.validators.FieldValidatorSupport;

public class PasswordStrenghtValidator extends FieldValidatorSupport {

    private static final int LUNGHEZZA_MINIMA = 8;

    private static final Pattern MAIUSCOLE = Pattern.compile("[A-Z]");
    private static final Pattern MINUSCOLE = Pattern.compile("[a-z]");
    private static final Pattern NUMERI    = Pattern.compile("[0-9]");
    private static final Pattern SPECIALI  = Pattern.compile("\\p{Punct}");

    @Override
    public void validate(Object object) throws ValidationException {
        String password = (String) getFieldValue(getFieldName(), object);

        if (password == null || password.isEmpty()) {
            return; // ci pensa requiredstring
        }

        boolean valida = password.length() >= LUNGHEZZA_MINIMA
                && MINUSCOLE.matcher(password).find()
                && MAIUSCOLE.matcher(password).find()
                && NUMERI.matcher(password).find()
                && SPECIALI.matcher(password).find();

        if (!valida) {
            addFieldError(getFieldName(), object);
        }
    }
}