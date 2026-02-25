package jauge;

/**
 * Interface définissant une jauge avec trois états possibles.
 * <p>
 * Une jauge peut être bleue (minimum), verte (intermédiaire) ou rouge (maximum).
 * Elle peut être incrémentée ou décrémentée.
 * </p>
 * 
 * @author Adam Fennassi
 * @version 1.0
 */
public interface IJauge {
    
    /**
     * Vérifie si la jauge est en état rouge (maximum atteint).
     * 
     * @return true si la valeur >= maximum
     */
    boolean estRouge();
    
    /**
     * Vérifie si la jauge est en état vert (valeur intermédiaire).
     * 
     * @return true si minimum < valeur < maximum
     */
    boolean estVert();
    
    /**
     * Vérifie si la jauge est en état bleu (minimum atteint).
     * 
     * @return true si la valeur <= minimum
     */
    boolean estBleu();
    
    /**
     * Incrémente la valeur de la jauge d'une unité.
     */
    void incrementer();
    
    /**
     * Décrémente la valeur de la jauge d'une unité.
     */
    void decrementer();
    
    /**
     * Retourne la valeur actuelle de la jauge.
     * 
     * @return la valeur courante
     */
    long getValeur();
}
