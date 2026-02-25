package tec;

/**
 * Interface définissant les interactions d'un passager avec le bus.
 * <p>
 * Un passager possède un nom et trois états possibles : dehors, assis, debout.
 * Dans un bus, un passager est forcément soit assis, soit debout.
 * </p>
 * <p>
 * Les méthodes accepterPlaceAssise(), accepterPlaceDebout(), accepterSortie()
 * changent l'état d'un passager.
 * </p>
 * 
 * @author Adam Fennassi
 * @version 1.0
 */
public interface Passager {
    
    /**
     * Fournit le nom du passager.
     * 
     * @return le nom du passager
     */
    String nom();

    /**
     * Vérifie si le passager est hors du bus.
     * 
     * @return true si le passager est dehors
     */
    boolean estDehors();

    /**
     * Vérifie si le passager est assis dans le bus.
     * 
     * @return true si le passager est assis
     */
    boolean estAssis();

    /**
     * Vérifie si le passager est debout dans le bus.
     * 
     * @return true si le passager est debout
     */
    boolean estDebout();

    /**
     * Change l'état du passager en "hors du bus".
     * Cette méthode est appelée par un objet Bus.
     */
    void accepterSortie();

    /**
     * Change l'état du passager en "assis".
     * Le passager est dans le bus.
     * Cette méthode est appelée par un objet Bus.
     */
    void accepterPlaceAssise();

    /**
     * Change l'état du passager en "debout".
     * Le passager est dans le bus.
     * Cette méthode est appelée par un objet Bus.
     */
    void accepterPlaceDebout();

    /**
     * Indique au passager qu'il est arrivé à un nouvel arrêt.
     * Cette méthode fixe le comportement (changer de place ou sortir).
     *
     * @param bus le bus dans lequel se trouve le passager
     * @param numeroArret numéro de l'arrêt
     */
    void nouvelArret(Bus bus, int numeroArret);
    
    /**
     * Retourne la destination du passager.
     * 
     * @return le numéro d'arrêt de destination
     */
    int getDestination();
}
