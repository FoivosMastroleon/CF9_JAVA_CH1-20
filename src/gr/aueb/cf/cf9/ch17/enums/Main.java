package gr.aueb.cf.cf9.ch17.enums;

import gr.aueb.cf.cf9.ch11.User;

public class Main {

    public static void main(String[] args) {
        UserRole role = UserRole.ADMIN;

        String roleAdmin = role.name();
        System.out.println("role:" + roleAdmin+ ", ordinal: " + role.ordinal());

        UserRole roleUser = UserRole.valueOf(roleAdmin);


    }
}
