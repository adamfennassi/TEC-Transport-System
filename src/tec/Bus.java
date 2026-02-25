package tec;

/**
 * Interface définissant les interactions avec les passagers.
 * <p>
 * Un bus a un nombre déterminé de places assises et de places debouts.
 * Les places ne sont pas repérables individuellement.
 * </p>
 * <p>
 * À chaque arrêt, un bus permet aux passagers soit de sortir,
 * soit de changer de place (d'assise en debout, ou l'inverse).
 * </p>
 * 
 * @author Adam Fennassi
 * @version 1.0
 */
public interface Bus {

    /**
     * Vérifie s'il existe des places assises disponibles.
     * 
     * @return true s'il existe des places assises
     */
    boolean aPlaceAssise();

    /**
     * Vérifie s'il existe des places debouts disponibles.
     * 
     * @return true s'il existe des places debouts
     */
    boolean aPlaceDebout();

    /**
     * Le passager entre dans ce bus en demandant une place assise.
     * L'état du passager doit être "dehors".
     * 
     * @param p le passager demandant une place assise
     * @throws IllegalStateException si le passager est déjà assis
     */
    void demanderPlaceAssise(Passager p);

    /**
     * Le passager entre dans ce bus en demandant une place debout.
     * L'état du passager doit être "dehors".
     * 
     * @param p le passager demandant une place debout
     */
    void demanderPlaceDebout(Passager p);

    /**
     * Change un passager d'une place assise vers une place debout.
     * 
     * @param p le passager avec un état assis
     */
    void demanderChangerEnDebout(Passager p);

    /**
     * Change un passager d'une place debout vers une place assise.
     * 
     * @param p le passager avec un état debout
     */
    void demanderChangerEnAssis(Passager p);

    /**
     * Fait sortir un passager du bus.
     * 
     * @param p le passager avec un état soit assis soit debout
     */
    void demanderSortie(Passager p);
    
    /**
     * Retourne le nombre de passagers actuellement dans le bus.
     * 
     * @return le nombre total de passagers (assis + debout)
     */
    int getNombrePassagers();
    
    /**
     * Retourne le nombre de places assises restantes.
     * 
     * @return le nombre de places assises libres
     */
    int getPlacesAssisesLibres();
    
    /**
     * Retourne le nombre de places debout restantes.
     * 
     * @return le nombre de places debout libres
     */
    int getPlacesDeboutLibres();
}
