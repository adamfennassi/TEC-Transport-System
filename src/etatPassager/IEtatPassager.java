package etatPassager;

/**
 * Interface définissant l'état d'un passager dans un transport.
 * <p>
 * Un passager peut être à l'extérieur (dehors) ou à l'intérieur (assis ou debout).
 * </p>
 * 
 * @author Adam Fennassi
 * @version 1.0
 */
public interface IEtatPassager {
    
    /**
     * Vérifie si le passager est assis.
     * 
     * @return true si le passager est assis
     */
    boolean estAssis();
    
    /**
     * Vérifie si le passager est debout.
     * 
     * @return true si le passager est debout
     */
    boolean estDebout();
    
    /**
     * Vérifie si le passager est à l'intérieur du transport.
     * 
     * @return true si le passager est à l'intérieur (assis ou debout)
     */
    boolean estInterieur();
    
    /**
     * Vérifie si le passager est à l'extérieur du transport.
     * 
     * @return true si le passager est dehors
     */
    boolean estExterieur();
}
