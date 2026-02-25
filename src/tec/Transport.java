package tec;

/**
 * Interface définissant le type manipulé par le programme principal.
 * <p>
 * Un Transport voyage d'arrêt en arrêt et prévient ses passagers de chaque nouvel arrêt.
 * </p>
 * 
 * @author Adam Fennassi
 * @version 1.0
 */
public interface Transport {

    /**
     * Indique au transport de simuler l'arrêt suivant.
     * Tous les passagers sont notifiés du nouvel arrêt.
     *
     * @throws UsagerInvalideException si l'état d'un usager est incohérent
     */
    void allerArretSuivant() throws UsagerInvalideException;
    
    /**
     * Retourne le numéro de l'arrêt actuel.
     * 
     * @return le numéro de l'arrêt courant
     */
    int getArretActuel();
}
