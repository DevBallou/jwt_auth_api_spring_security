package org.example.jwtauthapi.security;

public class PermissionConstants {
    // Parking permissions
    public static final String PARKING_VIEW = "PARKING_VIEW";
    public static final String PARKING_CREATE = "PARKING_CREATE";
    public static final String PARKING_EDIT = "PARKING_EDIT";
    public static final String PARKING_DELETE = "PARKING_DELETE";

    // Booking permissions
    public static final String BOOKING_VIEW_SELF = "BOOKING_VIEW_SELF";
    public static final String BOOKING_VIEW_ALL = "BOOKING_VIEW_ALL";
    public static final String BOOKING_CREATE = "BOOKING_CREATE";
    public static final String BOOKING_CANCEL = "BOOKING_CANCEL";
    public static final String BOOKING_MANAGE = "BOOKING_MANAGE";

    // User permissions
    public static final String USER_VIEW_ALL = "USER_VIEW_ALL";
    public static final String USER_VIEW_SELF = "USER_VIEW_SELF";
    public static final String USER_MANAGE = "USER_MANAGE";
    public static final String USER_CREATE = "USER_CREATE";

    // Payment permissions
    public static final String PAYMENT_CREATE = "PAYMENT_CREATE";
    public static final String PAYMENT_REFUND = "PAYMENT_REFUND";
    public static final String PAYMENT_VIEW = "PAYMENT_VIEW";

    // Analytics permissions
    public static final String ANALYTICS_VIEW = "ANALYTICS_VIEW";
}
