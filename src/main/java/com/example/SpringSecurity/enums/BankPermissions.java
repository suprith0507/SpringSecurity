package com.example.SpringSecurity.enums;

import java.util.List;

public final class BankPermissions {

    private BankPermissions(){}

    public static List<Permissions> getAuthorities(UserRoles role){

        return switch (role){

            case ADMIN -> List.of(

                    Permissions.CREATE_USER,
                    Permissions.INSERT_USER,
                    Permissions.UPDATE_USER,
                    Permissions.DELETE_USER,
                    Permissions.GRANT_LOAN


            );

            case USER -> List.of(

                    Permissions.CREATE_USER,
                    Permissions.INSERT_USER,
                    Permissions.UPDATE_USER
            );

            case DEVELOPER -> List.of(

                    Permissions.CREATE_USER,
                    Permissions.INSERT_USER,
                    Permissions.UPDATE_USER
            );
            case SUPPORT -> List.of(    Permissions.CREATE_USER,
                                        Permissions.INSERT_USER,
                                        Permissions.UPDATE_USER);
        };
    }
}

