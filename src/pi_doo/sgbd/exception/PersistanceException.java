package pi_doo.sgbd.exception;

/**
 * Exception levée lors d'une erreur de persistance (sauvegarde ou chargement).
 */
public class PersistanceException extends SGBDException {
    public PersistanceException(String message, Throwable cause) {
        super(message);
        initCause(cause);
    }
}
