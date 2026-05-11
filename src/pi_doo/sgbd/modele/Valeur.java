package pi_doo.sgbd.modele;

public class Valeur {
    private TypeColonne type;
    private Object valeur;

    public Valeur(TypeColonne type, Object valeur) {
        this.type = type;
        this.valeur = valeur;
    }

    public Object getValeur() {
        return this.valeur;
    }
    
    public int getInt() {
        return (int) this.valeur;
    }

    public String getString() {
        return (String) this.valeur;
    }

    public TypeColonne getType() {
        return this.type;
    }
}