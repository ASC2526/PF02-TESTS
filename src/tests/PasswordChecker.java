package tests;

public class PasswordChecker {

    public static final int PASSWORD_OK = 0;
    public static final int ERR_LENGTH = 1;
    public static final int ERR_DIGITS = 2;
    public static final int ERR_UPPERS = 3;
    public static final int ERR_LOWERS = 4;
    public static final int ERR_BLANK = 5;
    public static final int ERR_NO_MATCH = 6;

    public static final String ERR_INVALID_MAX_LENGTH = "Max length cannot be less than min length";
    public static final String ERR_INVALID_MIN_LENGTH = "Min length cannot be negative";

    private int maxLength = 12;
    private int minLength = 6;
    private boolean checkNums = true;
    private boolean checkLowLetters = true;
    private boolean checkUpperLetters = true;

    public PasswordChecker() {}

    public int getMinLength() {
        return minLength;
    }

    public void setMinLength(int minLength) {
        if (minLength < 0) {
            throw new IllegalArgumentException(ERR_INVALID_MIN_LENGTH);
        }
        this.minLength = minLength;
    }

    public int getMaxLength() {
        return maxLength;
    }

    public void setMaxLength(int maxLength) {
        if (maxLength < minLength) {
            throw new IllegalArgumentException(ERR_INVALID_MAX_LENGTH);
        }
        this.maxLength = maxLength;
    }

    public boolean getCheckNums() {
        return checkNums;
    }

    public void setCheckNums(boolean checkNums) {
        this.checkNums = checkNums;
    }

    public boolean getCheckUpperLetters() {
        return checkUpperLetters;
    }

    public void setCheckUpperLetters(boolean checkUpperLetters) {
        this.checkUpperLetters = checkUpperLetters;
    }

    public boolean getCheckLowLetters() {
        return checkLowLetters;
    }

    public void setCheckLowLetters(boolean checkLowLetters) {
        this.checkLowLetters = checkLowLetters;
    }

    public int check(String password, String repeatPassword) {
        if (password == null || password.isEmpty()) {
            return ERR_BLANK;
        }

        if (password.length() < minLength || password.length() > maxLength) {
            return ERR_LENGTH;
        }

        if (!password.equals(repeatPassword)) {
            return ERR_NO_MATCH;
        }

        if (checkNums && !password.matches(".*\\d.*")) {
            return ERR_DIGITS;
        }

        if (checkUpperLetters && !password.matches(".*[A-Z].*")) {
            return ERR_UPPERS;
        }

        if (checkLowLetters && !password.matches(".*[a-z].*")) {
            return ERR_LOWERS;
        }

        return PASSWORD_OK;
    }
}
