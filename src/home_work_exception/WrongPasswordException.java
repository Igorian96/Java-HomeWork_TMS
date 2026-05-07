/**
 * @autor igorogadyarov
 * created 07.05.2026
 */
package home_work_exception;

public class WrongPasswordException extends Exception{
    public WrongPasswordException(String message) {
        super(message);
    }
}
