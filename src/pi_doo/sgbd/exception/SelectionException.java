package pi_doo.sgbd.exception;

/**
 * Exception levée lorsqu'une erreur se produit lors de l'exécution d'une requête de sélection (SELECT).
 * Par exemple, lorsque la table référencée n'existe pas, ou lorsque les conditions de sélection sont invalides.
 */
public class SelectionException extends SGBDException {
    /**
     * Constructeur de l'exception de sélection
     * 
     * @param message Le message d'erreur à afficher lorsque l'exception est levée.
     */
    public SelectionException(String message) {
        super(message);
    }
}