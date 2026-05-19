package pi_doo.sgbd.exception;

/**
 * Exception levée lorsqu'une table référencée n'existe pas dans la base de données.
 * Par exemple, lors de l'exécution d'une requête qui fait référence à une table inexistante.
 */
public class TableInexistanteException extends ModelException {
    /**
     * Constructeur de l'exception de table inexistante
     * 
     * @param message Le message d'erreur à afficher lorsque l'exception est levée.
     */
    public TableInexistanteException(String message) {
        super(message);
    }
}