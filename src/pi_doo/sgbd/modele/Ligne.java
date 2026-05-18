package pi_doo.sgbd.modele;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import pi_doo.sgbd.exception.IndexHorsLimitesException;

/**
 * Représente une ligne d'une table, contenant une liste de valeurs correspondant aux colonnes du schéma
 */
public class Ligne implements Serializable {
    private static final long serialVersionUID = 1L;
    private List<Valeur> valeurs;

    /**
     * Crée une ligne à partir d'une liste de valeurs
     * 
     * @param valeurs la liste des valeurs de la ligne
     */
    public Ligne(List<Valeur> valeurs) {
        this.valeurs = valeurs;
    }
    
    /**
     * Retourne la valeur à l'index donné dans la ligne
     * 
     * @param index l'index de la valeur à retourner
     * @return la valeur à l'index donné
     * @throws IndexHorsLimitesException si l'index est en dehors des limites de la liste de valeurs
     */
    public Valeur getValeur(int index) {
        if (index < 0 || index > this.valeurs.size()-1){
            throw new IndexHorsLimitesException(String.format("Indice %d invalide pour une ligne de taille %d", index, this.valeurs.size()));
        }
        return this.valeurs.get(index);
    }

    /**
     * Retourne une liste non modifiable des valeurs de la ligne
     * 
     * @return la liste des valeurs
     */
    public List<Valeur> getValeurs() {
        return Collections.unmodifiableList(new ArrayList<>(this.valeurs));
    }

    /**
     * Affiche les détails de la ligne, y compris les valeurs de chaque colonne
     */
    public void afficher() {
        StringBuilder sb = new StringBuilder();
        sb.append("Ligne: ");
        for (Valeur v : this.valeurs) {
            sb.append(v.getValeur()).append(" ");
        }
        System.out.println(sb.toString());
    }

    /**
     * Vérifie si deux lignes sont égales
     * 
     * @param o l'objet à comparer
     * @return true si les lignes sont égales, false sinon
     */
    @Override
    public boolean equals(Object o) {
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        } else {
            Ligne l = (Ligne) o;
            return this.valeurs.equals(l.valeurs);
        }
    }

    /**
     * Retourne le code de hachage de la ligne
     * 
     * @return le code de hachage
     */
    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.valeurs);
    }

    /**
     * Retourne une représentation textuelle de la ligne
     * 
     * @return la chaîne de caractères représentant la ligne
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Ligne: ");
        for (Valeur v : this.valeurs) {
            sb.append(v.getValeur()).append(" ");
        }
        return sb.toString();
    }
}