package pi_doo.sgbd.exception;

/**
 * Exception de base pour les erreurs liées aux tables dans le SGBD.
 * Toutes les exceptions spécifiques aux tables devraient hériter de cette classe.
 */
public class TableException extends ModelException {
    /**
     * Constructeur de l'exception de table
     * 
     * @param message Le message d'erreur à afficher lorsque l'exception est levée.
     */
    public TableException(String message) {
        super(message);
    }
}