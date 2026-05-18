package pi_doo.sgbd.exception;

/**
 * Exception levée lorsqu'une table est créée alors qu'une table du même nom existe déjà dans la base de données.
 * Par exemple, lors de l'exécution d'une commande CREATE TABLE avec un nom de table déjà utilisé.
 */
public class TableDejaExistanteException extends TableException {
    /**
     * Constructeur de l'exception de table déjà existante
     * 
     * @param message Le message d'erreur à afficher lorsque l'exception est levée.
     */
    public TableDejaExistanteException(String message) {
        super(message);
    }
}