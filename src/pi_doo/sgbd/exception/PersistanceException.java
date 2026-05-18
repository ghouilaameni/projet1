package pi_doo.sgbd.exception;

/**
 * Exception levée lors d'une erreur de persistance (sauvegarde ou chargement).
 */
public class PersistanceException extends SGBDException {
    /**
     * Constructeur de l'exception de persistance
     * 
     * @param message Le message d'erreur à afficher lorsque l'exception est levée.
     * @param cause L'exception d'origine qui a causé l'erreur de persistance.
     */
    public PersistanceException(String message, Throwable cause) {
        super(message, cause);
    }
}
