/**
 * @autor igorogadyarov
 * created 07.05.2026
 */
package home_work_exception;

/**
 * Создать класс, в котором будет статический метод. Этот метод принимает на вход три
 * параметра: login, password, confirmPassword. Все поля имеют тип данных String. Длина
 * login должна быть меньше 20 символов и не должен содержать пробелы. Если login не
 * соответствует этим требованиям, необходимо выбросить WrongLoginException. Длина
 * password должна быть меньше 20 символов, не должен содержать пробелом и должен
 * teachmeskills.by
 * содержать хотя бы одну цифру. Также password и confirmPassword должны быть равны.
 * Если password не соответствует этим требованиям, необходимо выбросить
 * WrongPasswordException. WrongPasswordException и WrongLoginException -
 * пользовательские классы исключения с двумя конструкторами – один по умолчанию,
 * второй принимает сообщение исключения и передает его в конструктор класса Exception.
 * Метод возвращает true, если значения верны, false в противном случае.
 */
public class Account {
    public static boolean info(String login, String password, String confirmPassword) throws WrongLoginException, WrongPasswordException {
        if (login.length() >= 10 || login.contains(" ")) {
            throw new WrongLoginException("Логин больше 20 символов или есть пробелы");
        }
        if (password.length() >= 10 || password.contains(" ")) {
            throw new WrongPasswordException("Паспорт больше 20 символов или есть пробелы");
        }
        if (!password.equals(confirmPassword)) {
            throw new WrongPasswordException("Пароли не совпадают");
        }
        return true;
    }
}

