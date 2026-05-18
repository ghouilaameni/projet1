package pi_doo.sgbd.exception;

/**
 * Exception levée lorsqu'une erreur se produit lors de l'insertion d'une ligne.
 */
public class InsertionException extends LigneException {

    /**
     * @param message Le message d'erreur à afficher lorsque l'exception est levée.
     */
    public InsertionException(String message) {
        super(message);
    }
}