package org.example.jwtauthapi.dao.entities;

import org.example.jwtauthapi.security.PermissionConstants;

import java.util.Arrays;
import java.util.List;

public enum Role {
    SUPER_ADMIN(Arrays.asList(
            PermissionConstants.PARKING_VIEW, PermissionConstants.PARKING_CREATE, PermissionConstants.PARKING_EDIT, PermissionConstants.PARKING_DELETE,
            PermissionConstants.BOOKING_VIEW_SELF, PermissionConstants.BOOKING_VIEW_ALL, PermissionConstants.BOOKING_CREATE, PermissionConstants.BOOKING_CANCEL, PermissionConstants.BOOKING_MANAGE,
            PermissionConstants.USER_VIEW_ALL, PermissionConstants.USER_VIEW_SELF, PermissionConstants.USER_MANAGE,
            PermissionConstants.PAYMENT_CREATE, PermissionConstants.PAYMENT_REFUND, PermissionConstants.PAYMENT_VIEW,
            PermissionConstants.ANALYTICS_VIEW
    )),
    MANAGER(Arrays.asList(
            PermissionConstants.PARKING_VIEW, PermissionConstants.PARKING_CREATE, PermissionConstants.PARKING_EDIT,
            PermissionConstants.BOOKING_VIEW_SELF, PermissionConstants.BOOKING_VIEW_ALL, PermissionConstants.BOOKING_CREATE, PermissionConstants.BOOKING_CANCEL, PermissionConstants.BOOKING_MANAGE,
            PermissionConstants.USER_VIEW_ALL, PermissionConstants.USER_VIEW_SELF,
            PermissionConstants.PAYMENT_CREATE, PermissionConstants.PAYMENT_REFUND, PermissionConstants.PAYMENT_VIEW,
            PermissionConstants.ANALYTICS_VIEW
    )),
    AGENT(Arrays.asList(
            PermissionConstants.PARKING_VIEW,
            PermissionConstants.BOOKING_VIEW_SELF, PermissionConstants.BOOKING_VIEW_ALL, PermissionConstants.BOOKING_CREATE, PermissionConstants.BOOKING_CANCEL,
            PermissionConstants.USER_VIEW_SELF,
            PermissionConstants.PAYMENT_VIEW
    )),
    CUSTOMER(Arrays.asList(
            PermissionConstants.PARKING_VIEW,
            PermissionConstants.BOOKING_VIEW_SELF, PermissionConstants.BOOKING_CREATE, PermissionConstants.BOOKING_CANCEL,
            PermissionConstants.USER_VIEW_SELF,
            PermissionConstants.PAYMENT_CREATE, PermissionConstants.PAYMENT_VIEW
    ));

    private final List<String> permissions;

    Role(List<String> permissions) {
        this.permissions = permissions;
    }

    public List<String> getPermissions() {
        return permissions;
    }
}
