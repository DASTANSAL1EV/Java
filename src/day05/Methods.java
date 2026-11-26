package day05;

public class Methods {

    public static void main(String[] args) {
        String username = " Dastan ";
        username = username.trim();
        String password = "Java123";
        register(username, password);
    }
    static void register(String username, String password) {
        if (username.isEmpty()) {
            System.out.println("Enter your name");
            return;
        }
        if (password.length() < 6) {
            System.out.println("Пароль слишком короткий!");
            return;
        }
        System.out.println("Регистрация успешна!");
        System.out.println("User: " + username);
    }
}

//Что здесь используется?
//- String — хранение имени и пароля.
//- trim() — удаление пробелов.
//- isEmpty() — проверка пустоты.
//- length() — проверка длины пароля.
//- register() — собственный метод.
//- Параметры — имя и пароль.
//- return — прекращение выполнения метода.