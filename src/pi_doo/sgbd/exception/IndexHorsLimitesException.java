package pi_doo.sgbd.exception;

/**
 * Exception levée lorsqu'un index est utilisé en dehors des limites valides.
 */
public class IndexHorsLimitesException extends LigneException {
    /**
     * Constructeur de l'exception d'index hors limites
     * 
     * @param message Le message d'erreur à afficher lorsque l'exception est levée.
     */
    public IndexHorsLimitesException(String message) {
        super(message);
    }
}