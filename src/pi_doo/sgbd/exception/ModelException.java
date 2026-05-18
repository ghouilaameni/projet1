package pi_doo.sgbd.exception;

/**
 * Exception de base pour les erreurs liées au modèle de données dans le SGBD.
 * Toutes les exceptions spécifiques au modèle devraient hériter de cette classe.
 */
public class ModelException extends SGBDException {
    /**
     * Constructeur de l'exception de modèle
     * 
     * @param message Le message d'erreur à afficher lorsque l'exception est levée.
     */
    public ModelException(String message) {
        super(message);
    }
}