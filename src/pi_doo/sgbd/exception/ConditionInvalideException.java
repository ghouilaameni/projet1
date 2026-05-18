package pi_doo.sgbd.exception;

/**
 * Exception levée lorsqu'une condition est invalide.
 */
public class ConditionInvalideException extends SGBDException {

    /**
     * @param message Le message d'erreur à afficher lorsque l'exception est levée.
     */
    public ConditionInvalideException(String message) {
        super(message);
    }
}