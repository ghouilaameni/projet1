package pi_doo.sgbd.modele;

public class Valeur {
    private TypeColonne type;
    private Object valeur;

    public Valeur(TypeColonne type, Object valeur) {
        this.type = type;
        this.valeur = valeur;
    }

    public Object getValeur() {
        return valeur;
    }
    public int getInt() {
        return (int) valeur;
    }

    public String getString() {
        return (String) valeur;
    }

    public TypeColonne getType() {
        return type;
    }
}