import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

/**
 * SecureVault - Password Security Toolkit
 * Features: password strength analysis, secure password generation,
 * SHA-256 hashing and a common-password check.
 * Author: Sri Chethana K
 */
public class SecureVault {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PasswordAnalyzer analyzer = new PasswordAnalyzer();
        PasswordGenerator generator = new PasswordGenerator();

        while (true) {
            System.out.println("\n===== SecureVault - Password Security Toolkit =====");
            System.out.println("1. Check password strength");
            System.out.println("2. Generate a strong password");
            System.out.println("3. Hash a password (SHA-256)");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1":
                    System.out.print("Enter password: ");
                    analyzer.analyze(sc.nextLine()).print();
                    break;
                case "2":
                    System.out.print("Enter length (8-64): ");
                    try {
                        int len = Integer.parseInt(sc.nextLine().trim());
                        System.out.println("Generated password: " + generator.generate(len));
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid number.");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case "3":
                    System.out.print("Enter password: ");
                    System.out.println("SHA-256 hash: " + HashUtil.sha256(sc.nextLine()));
                    break;
                case "4":
                    System.out.println("Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
}

/** Stores the result of a password analysis. */
class StrengthResult {
    private final int score;
    private final String level;
    private final List<String> tips;

    StrengthResult(int score, String level, List<String> tips) {
        this.score = score;
        this.level = level;
        this.tips = tips;
    }

    void print() {
        System.out.println("Score : " + score + "/100");
        System.out.println("Level : " + level);
        if (tips.isEmpty()) {
            System.out.println("Great password!");
        } else {
            System.out.println("Suggestions:");
            for (String tip : tips) {
                System.out.println(" - " + tip);
            }
        }
    }
}

/** Analyses how strong a password is. */
class PasswordAnalyzer {
    private static final Set<String> COMMON = Set.of(
            "password", "123456", "12345678", "qwerty", "abc123",
            "password123", "admin", "welcome", "iloveyou", "111111");

    StrengthResult analyze(String pwd) {
        List<String> tips = new ArrayList<>();
        int score = 0;

        if (COMMON.contains(pwd.toLowerCase())) {
            tips.add("This is a very common password. Never use it.");
            return new StrengthResult(0, "VERY WEAK", tips);
        }

        if (pwd.length() >= 12) score += 30;
        else if (pwd.length() >= 8) score += 15;
        else tips.add("Use at least 8 characters (12+ is better).");

        boolean upper = false, lower = false, digit = false, special = false;
        for (char c : pwd.toCharArray()) {
            if (Character.isUpperCase(c)) upper = true;
            else if (Character.isLowerCase(c)) lower = true;
            else if (Character.isDigit(c)) digit = true;
            else special = true;
        }

        if (upper) score += 15; else tips.add("Add an uppercase letter.");
        if (lower) score += 15; else tips.add("Add a lowercase letter.");
        if (digit) score += 20; else tips.add("Add a number.");
        if (special) score += 20; else tips.add("Add a special character like @, # or !.");

        String level;
        if (score >= 80) level = "STRONG";
        else if (score >= 50) level = "MEDIUM";
        else level = "WEAK";

        return new StrengthResult(score, level, tips);
    }
}

/** Generates random passwords using a cryptographically secure generator. */
class PasswordGenerator {
    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";
    private static final String DIGITS = "0123456789";
    private static final String SPECIAL = "!@#$%^&*()-_=+";
    private static final String ALL = UPPER + LOWER + DIGITS + SPECIAL;

    private final SecureRandom random = new SecureRandom();

    String generate(int length) {
        if (length < 8 || length > 64) {
            throw new IllegalArgumentException("Length must be between 8 and 64.");
        }
        StringBuilder sb = new StringBuilder();
        // Guarantee at least one character from each group
        sb.append(pick(UPPER)).append(pick(LOWER)).append(pick(DIGITS)).append(pick(SPECIAL));
        while (sb.length() < length) {
            sb.append(pick(ALL));
        }
        return shuffle(sb.toString());
    }

    private char pick(String chars) {
        return chars.charAt(random.nextInt(chars.length()));
    }

    private String shuffle(String s) {
        char[] arr = s.toCharArray();
        for (int i = arr.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            char tmp = arr[i];
            arr[i] = arr[j];
            arr[j] = tmp;
        }
        return new String(arr);
    }
}

/** Hashing helper using SHA-256. */
class HashUtil {
    static String sha256(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(input.getBytes(StandardCharsets.UTF_8));
            StringBuilder hex = new StringBuilder();
            for (byte b : hash) {
                hex.append(String.format("%02x", b));
            }
            return hex.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-256 not available", e);
        }
    }
}
