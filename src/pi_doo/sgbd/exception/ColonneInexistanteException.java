package pi_doo.sgbd.exception;

/**
 * Exception levée lorsqu'une colonne référencée n'existe pas dans la table.
 */
public class ColonneInexistanteException extends ModelException {
    /**
     * Constructeur de l'exception de colonne inexistante
     * 
     * @param message Le message d'erreur à afficher lorsque l'exception est levée.
     */
    public ColonneInexistanteException(String message) {
        super(message);
    }
}
