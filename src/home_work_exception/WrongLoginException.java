/**
 * @autor igorogadyarov
 * created 07.05.2026
 */
package home_work_exception;

public class WrongLoginException extends Exception {
    public WrongLoginException(String message) {
        super(message);
    }
}
