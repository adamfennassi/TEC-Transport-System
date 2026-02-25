package tec;

/**
 * Exception levée pour indiquer qu'un usager n'a pas pu être pris en compte
 * par un transport.
 * <p>
 * Soit le transport ne contient pas cet usager, soit l'état de l'usager
 * (assis/debout/dehors) est incohérent avec sa demande au transport.
 * </p>
 * 
 * @author Adam Fennassi
 * @version 1.0
 */
public class UsagerInvalideException extends Exception {
    
    private static final long serialVersionUID = 1L;
    
    /** L'usager concerné par l'exception. */
    public final Usager quelUsager;
    
    /** Le transport concerné par l'exception. */
    public final Transport quelTransport;

    /**
     * Construit l'exception avec le message d'erreur fourni.
     * 
     * @param message le message d'erreur
     */
    public UsagerInvalideException(String message) {
        this(message, null, null);
    }

    /**
     * Construit l'exception avec le message d'erreur, l'usager et le transport en cause.
     * 
     * @param message le message d'erreur
     * @param u l'usager concerné
     * @param t le transport concerné
     */
    public UsagerInvalideException(String message, Usager u, Transport t) {
        super(message);
        this.quelTransport = t;
        this.quelUsager = u;
    }
    
    /**
     * Retourne une description détaillée de l'exception.
     * 
     * @return la description de l'exception
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("UsagerInvalideException: ").append(getMessage());
        if (quelUsager != null) {
            sb.append(" [Usager: ").append(quelUsager.nom()).append("]");
        }
        return sb.toString();
    }
}
