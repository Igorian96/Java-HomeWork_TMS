/**
 * @autor igorogadyarov
 * created 07.05.2026
 */
package home_work_exception;

public class MainAccount {
    public static void main(String[] args) {
        checkRegistration("user123","1234","1234");
        checkRegistration("user 123","1234","1234");
        checkRegistration("user123","12345","1234");

    }
    public static void checkRegistration(String login, String password, String confirmPassword) {
        try {
            if (Account.info(login, password, confirmPassword)) {
                System.out.println("Пользователь " + login + " зарегестрирован");
            }
        } catch (WrongLoginException e) {
            System.out.println("ошибка, логин " + login + e);
        } catch (WrongPasswordException e) {
            System.out.println("ошибка, логин " + login + e);
        } catch (Exception e) {
            System.out.println("Ошибка в системе " + e.getMessage());
        }
    }

}
