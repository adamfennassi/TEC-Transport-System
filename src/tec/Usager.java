package tec;

/**
 * Interface définissant le type manipulé par le programme principal.
 * <p>
 * Suivant son caractère, l'usager choisit à la montée une place assise,
 * debout ou reste dehors.
 * Le transport est chargé d'autoriser cette demande.
 * </p>
 * 
 * @author Adam Fennassi
 * @version 1.0
 */
public interface Usager {
    
    /**
     * Fournit le nom de l'usager.
     * 
     * @return le nom de l'usager
     */
    String nom();

    /**
     * Fournit à l'usager le transport auquel il peut accéder.
     * Cette méthode réalise le caractère du passager à la montée.
     *
     * @param t le transport dans lequel désire monter l'usager
     * @throws UsagerInvalideException si l'état de l'usager est incohérent
     */
    void monterDans(Transport t) throws UsagerInvalideException;
}
