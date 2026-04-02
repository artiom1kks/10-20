import java.util.Scanner;


class LimitError extends Exception {
    public LimitError(String msg) { super(msg); }
}

class LoginError extends Exception {
    public LoginError(String msg) { super(msg); }
}

class PassError extends Exception {
    public PassError(String msg) { super(msg); }
}

class NotFoundError extends Exception {
    public NotFoundError(String msg) { super(msg); }
}

class AuthError extends Exception {
    public AuthError(String msg) { super(msg); }
}

public class MyAuthSystem {

    static String[] users = new String[15];
    static String[] passwords = new String[15];
    static int count = 0; //

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);


        while (true) {
            System.out.println("\n--- МЕНЮ СИСТЕМИ --");
            System.out.println("1. Реєстрація");
            System.out.println("2. Видалити юзера");
            System.out.println("3. Увійти ");
            System.out.println("4. Вийти з програми");
            System.out.print("Твій вибір: ");

            String cmd = in.nextLine();

            try {
                if (cmd.equals("1")) {
                    addUser(in);
                } else if (cmd.equals("2")) {
                    removeUser(in);
                } else if (cmd.equals("3")) {
                    doAction(in);
                } else if (cmd.equals("4")) {
                    System.out.println("пака!");
                    break;
                } else {
                    System.out.println("Помилка: Обери пункт від 1 до 4.");
                }
            } catch (Exception e) {

                System.out.println("Увага: " + e.getMessage());
            }
        }
    }


    static void addUser(Scanner sc) throws LimitError, LoginError, PassError {

        if (count >= 15) {
            throw new LimitError("Більше 15 користувачів додати не можна!");
        }

        System.out.print("Введіть логін: ");
        String l = sc.nextLine();


        if (l.length() < 5) throw new LoginError("Логін  короткий (мін. 5 символів)");
        if (l.contains(" ")) throw new LoginError("Логін не може мати пробілів!");

        System.out.print("Введіть пароль: ");
        String p = sc.nextLine();
        checkPass(p);

        //
        for (int i = 0; i < 15; i++) {
            if (users[i] == null) {
                users[i] = l;
                passwords[i] = p;
                count++;
                System.out.println("Успішно зареєстровано!");
                return;
            }
        }
    }


    static void checkPass(String p) throws PassError {
        if (p.length() < 10) throw new PassError("Пароль має бути мін. 10 символів");
        if (p.contains(" ")) throw new PassError("Пароль не може містити пробіли");


        String[] badWords = {"admin", "pass", "password", "qwerty", "ytrewq"};
        for (String s : badWords) {
            if (p.toLowerCase().contains(s)) throw new PassError("Пароль містить заборонене слово: " + s);
        }

        int digits = 0;
        boolean hasSpec = false;
        String specialSymbols = "!@#$%^&*()_+-=";


        for (int i = 0; i < p.length(); i++) {
            char c = p.charAt(i);


            if (Character.isDigit(c)) digits++;


            if (specialSymbols.indexOf(c) != -1) hasSpec = true;


            boolean isLat = (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z');
            boolean isDigit = (c >= '0' && c <= '9');
            boolean isSpec = specialSymbols.indexOf(c) != -1;

            if (!isLat && !isDigit && !isSpec) {
                throw new PassError("Можна тільки латиницю, цифри та симв");
            }
        }

        if (digits < 3) throw new PassError("Має бути хоча б 3 цифри");
        if (!hasSpec) throw new PassError("Має бути хоча б 1 спецсимвол");
    }

    // Видалення за іменем
    static void removeUser(Scanner sc) throws NotFoundError {
        System.out.print("Введіть ім'я для видалення: ");
        String name = sc.nextLine();

        for (int i = 0; i < 15; i++) {
            if (users[i] != null && users[i].equals(name)) {
                users[i] = null;
                passwords[i] = null;
                count--;
                System.out.println("Користувача " + name + " видалено.");
                return;
            }
        }

        throw new NotFoundError("Такого користувача не існує!");
    }


    static void doAction(Scanner sc) throws AuthError {
        System.out.print("Логін: ");
        String l = sc.nextLine();
        System.out.print("Пароль: ");
        String p = sc.nextLine();

        for (int i = 0; i < 15; i++) {

            if (users[i] != null && users[i].equals(l) && passwords[i].equals(p)) {
                System.out.println("Аутентифікація успішна! Дія виконана.");
                return;
            }
        }

        throw new AuthError("Невірне ім'я користувача або пароль!");
    }
}