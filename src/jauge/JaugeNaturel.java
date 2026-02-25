package jauge;

/**
 * Implémentation de la jauge avec des entiers naturels.
 * <p>
 * La jauge utilise un intervalle défini par une vigie minimale et une vigie maximale.
 * Elle peut être dans trois états : bleu, vert ou rouge, en fonction de sa valeur.
 * </p>
 * 
 * @author Adam Fennassi
 * @version 1.0
 */
public class JaugeNaturel implements IJauge {
    
    /** Valeur actuelle de la jauge. */
    private long valeur;
    
    /** Valeur minimale de la vigie. */
    private final long min;
    
    /** Valeur maximale de la vigie. */
    private final long max;

    /**
     * Construit une instance de JaugeNaturel.
     *
     * @param vigieMin valeur minimale de l'intervalle
     * @param vigieMax valeur maximale de l'intervalle
     * @param depart valeur initiale de la jauge
     * @throws IllegalArgumentException si vigieMin > vigieMax ou si depart hors bornes
     */
    public JaugeNaturel(long vigieMin, long vigieMax, long depart) {
        if (vigieMin > vigieMax) {
            throw new IllegalArgumentException(
                "Le vigieMin (" + vigieMin + ") doit être inférieur ou égal à vigieMax (" + vigieMax + ")");
        }
        this.min = vigieMin;
        this.max = vigieMax;
        this.valeur = depart;
    }
    
    /**
     * Constructeur simplifié avec valeur de départ égale au minimum.
     * 
     * @param vigieMin valeur minimale
     * @param vigieMax valeur maximale
     */
    public JaugeNaturel(long vigieMin, long vigieMax) {
        this(vigieMin, vigieMax, vigieMin);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean estRouge() {
        return valeur >= max;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean estVert() {
        return valeur > min && valeur < max;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean estBleu() {
        return valeur <= min;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void incrementer() {
        valeur++;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void decrementer() {
        valeur--;
    }
    
    /**
     * {@inheritDoc}
     */
    @Override
    public long getValeur() {
        return valeur;
    }
    
    /**
     * Retourne la valeur minimale de la vigie.
     * 
     * @return la valeur minimum
     */
    public long getMin() {
        return min;
    }
    
    /**
     * Retourne la valeur maximale de la vigie.
     * 
     * @return la valeur maximum
     */
    public long getMax() {
        return max;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String toString() {
        String etat = estRouge() ? "ROUGE" : (estVert() ? "VERT" : "BLEU");
        return "<" + valeur + " [" + min + "," + max + "] " + etat + ">";
    }
}
