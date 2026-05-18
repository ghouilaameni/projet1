package pi_doo.sgbd.exception;

/**
 * Exception de base pour les erreurs liées au SGBD.
 * Toutes les exceptions spécifiques au SGBD devraient hériter de cette classe.
 */
public class SGBDException extends RuntimeException {
    /**
     * Constructeur de l'exception de SGBD
     * 
     * @param message Le message d'erreur à afficher lorsque l'exception est levée.
     */
    public SGBDException(String message) {
        super(message);
    }

    /**
     * Constructeur de l'exception de SGBD avec une cause
     * 
     * @param message Le message d'erreur à afficher lorsque l'exception est levée.
     * @param cause L'exception d'origine qui a causé l'erreur de SGBD.
     */
    public SGBDException(String message, Throwable cause) {
        super(message, cause);
    }
}