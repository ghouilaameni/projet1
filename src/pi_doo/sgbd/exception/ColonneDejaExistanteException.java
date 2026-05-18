package pi_doo.sgbd.exception ;

/**
 * Exception levée lorsqu'une colonne est déjà existante dans la table.
 */
public class ColonneDejaExistanteException extends TableException {
    /**
     * Constructeur de l'exception de colonne déjà existante
     * 
     * @param message Le message d'erreur à afficher lorsque l'exception est levée.
     */
    public ColonneDejaExistanteException(String message) {
        super(message);
    }
}