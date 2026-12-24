package com.expenseos.constants;

public final class RegexConstants {

    private RegexConstants() {
    }

    public static final String MOBILE_NUMBER =
            "^[6-9]\\d{9}$";

    public static final String PASSWORD =
            "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,20}$";

}
