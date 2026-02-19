package dev.gabriel.biblioteca_castelo.utils;

public class IsbnValidator {
    public static boolean isValidISBN(String isbn) {
        if (isbn == null)
            return false;

        isbn = isbn.replace("-", "").replace(" ", "");

        if (isbn.length() == 10)
            return isValidISBN10(isbn);
        else if (isbn.length() == 13)
            return isValidISBN13(isbn);

        return false;
    }

    private static boolean isValidISBN10(String isbn) {
        int sum = 0;

        for (int i = 0; i < 9; i++) {
            char c = isbn.charAt(i);
            if (!Character.isDigit(c))
                return false;

            sum += (c - '0') * (10 - i);
        }

        char last = isbn.charAt(9);

        if (last == 'X')
            sum += 10;
        else if (Character.isDigit(last))
            sum += (last - '0');
        else
            return false;

        return sum % 11 == 0;
    }

    private static boolean isValidISBN13(String isbn) {
        int sum = 0;

        for (int i = 0; i < 13; i++) {
            char c = isbn.charAt(i);
            if (!Character.isDigit(c))
                return false;

            int digit = c - '0';

            // Peso alternado 1 e 3
            if (i % 2 == 0)
                sum += digit;
            else
                sum += digit * 3;
        }

        return sum % 10 == 0;
    }
}
