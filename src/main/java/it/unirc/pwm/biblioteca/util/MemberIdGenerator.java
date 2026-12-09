package it.unirc.pwm.biblioteca.util;

import java.security.SecureRandom;

public final class MemberIdGenerator {
    private static final String ALPHABET = "ABCDEFGHJKMNPQRSTUVWXYZ23456789"; // 31 simboli
    private static final SecureRandom RNG = new SecureRandom();

    public static String generate() {
        StringBuilder raw = new StringBuilder();
        for (int i = 0; i < 12; i++) {
            raw.append(ALPHABET.charAt(RNG.nextInt(ALPHABET.length())));
        }
        String body = raw.toString();
        String full = body + checkChar(body);
        return "BIB-" + full.substring(0, 4) + "-" + full.substring(4, 8)
                + "-" + full.substring(8, 12) + "-" + full.substring(12);
    }

    // somma pesata degli indici modulo 31
    private static char checkChar(String s) {
        int sum = 0;
        for (int i = 0; i < s.length(); i++) {
            sum += (i + 1) * ALPHABET.indexOf(s.charAt(i));
        }
        return ALPHABET.charAt(sum % ALPHABET.length());
    }

    public static boolean isValid(String id) {
        if (id == null || !id.matches("BIB(-[A-Z2-9]{4}){3}-[A-Z2-9]")) return false;
        String full = id.substring(4).replace("-", "");
        return checkChar(full.substring(0, 12)) == full.charAt(12);
    }
}