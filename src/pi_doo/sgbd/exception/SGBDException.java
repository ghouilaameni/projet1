package pi_doo.sgbd.exception;

/**
 * Exception de base pour les erreurs liées au SGBD.
 * Toutes les exceptions spécifiques au SGBD devraient hériter de cette classe.
 */
public class SGBDException extends RuntimeException {
    
    /**
     * @param message Le message d'erreur à afficher lorsque l'exception est levée.
     */
    public SGBDException(String message) {
        super(message);
    }
}