package UTS;

import java.util.regex.Pattern;

public class Validation {
    private String fieldName;
    private Object value;
    private String errorMessage;
    
    private Validation(Object value, String fieldName) {
        this.value = value;
        this.fieldName = fieldName;
    }
    
    public static Validation make(Object value, String fieldName) {
        return new Validation(value, fieldName);
    }
    
    public Validation rules(String... rules) {
        for (String rule : rules) {
            if (errorMessage != null) break; // Stop jika sudah ada error
            
            String[] parts = rule.split(":", 2);
            String ruleName = parts[0];
            String ruleParam = parts.length > 1 ? parts[1] : null;
            
            switch (ruleName) {
                case "required" -> {
                    if (value == null || value.toString().trim().isEmpty()) {
                        errorMessage = fieldName + " wajib diisi";
                    }
                }
                case "email" -> {
                    if (value != null && !isValidEmail(value.toString())) {
                        errorMessage = fieldName + " harus berupa email yang valid";
                    }
                }
                case "min_digits" -> {
                    if (ruleParam != null && value != null) {
                        int minDigits = Integer.parseInt(ruleParam);
                        String strValue = value.toString().replaceAll("\\D", ""); // Ambil digit saja
                        if (strValue.length() < minDigits) {
                            errorMessage = fieldName + " minimal harus memiliki " + minDigits + " digit";
                        }
                    }
                }
                case "starts_with" -> {
                    if (ruleParam != null && value != null) {
                        if (!value.toString().startsWith(ruleParam)) {
                            errorMessage = fieldName + " harus dimulai dengan " + ruleParam;
                        }
                    }
                }
                case "between" -> {
                    if (ruleParam != null && value != null) {
                        String[] range = ruleParam.split(",");
                        if (range.length == 2) {
                            try {
                                double numValue = Double.parseDouble(value.toString());
                                double min = Double.parseDouble(range[0].trim());
                                double max = Double.parseDouble(range[1].trim());
                                if (numValue < min || numValue > max) {
                                    errorMessage = fieldName + " harus antara " + min + " dan " + max;
                                }
                            } catch (NumberFormatException e) {
                                errorMessage = fieldName + " harus berupa angka";
                            }
                        }
                    }
                }
                case "regex" -> {
                    if (ruleParam != null && value != null) {
                        if (!Pattern.matches(ruleParam, value.toString())) {
                            errorMessage = fieldName + " format tidak valid";
                        }
                    }
                }
            }
        }
        return this;
    }
    
    public void validateOrFail() {
        if (errorMessage != null) {
            throw new IllegalArgumentException(errorMessage);
        }
    }
    
    public boolean isValid() {
        return errorMessage == null;
    }
    
    public String getError() {
        return errorMessage;
    }
    
    private boolean isValidEmail(String email) {
        return Pattern.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$", email);
    }
}