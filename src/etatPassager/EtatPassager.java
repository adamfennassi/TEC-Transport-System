package etatPassager;

import java.util.Objects;

/**
 * Classe représentant l'état d'un passager dans un transport.
 * <p>
 * Il y a un état à l'extérieur du transport (dehors) et deux états
 * à l'intérieur (assis, debout).
 * Les instances de cette classe sont des objets immuables.
 * </p>
 * 
 * @author Adam Fennassi
 * @version 1.0
 */
public class EtatPassager implements IEtatPassager {
    
    /**
     * Énumération définissant les trois états possibles d'un passager.
     */
    public enum Etat {
        /** Passager assis à l'intérieur du transport. */
        ASSIS("assis"),
        
        /** Passager debout à l'intérieur du transport. */
        DEBOUT("debout"),
        
        /** Passager à l'extérieur du transport. */
        DEHORS("dehors");
        
        private final String libelle;
        
        Etat(String libelle) {
            this.libelle = libelle;
        }
        
        /**
         * Retourne le libellé de l'état.
         * 
         * @return le libellé
         */
        public String getLibelle() {
            return libelle;
        }
    }

    /** L'état actuel du passager. */
    private final Etat monEtat;

    /**
     * Construit une instance en précisant l'état du passager.
     *
     * @param e valeur de l'état (ne peut pas être null)
     * @throws NullPointerException si l'état est null
     */
    public EtatPassager(Etat e) {
        this.monEtat = Objects.requireNonNull(e, "L'état ne peut pas être null");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean estExterieur() {
        return monEtat == Etat.DEHORS;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean estAssis() {
        return monEtat == Etat.ASSIS;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean estDebout() {
        return monEtat == Etat.DEBOUT;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean estInterieur() {
        return monEtat == Etat.ASSIS || monEtat == Etat.DEBOUT;
    }
    
    /**
     * Retourne l'état actuel.
     * 
     * @return l'état
     */
    public Etat getEtat() {
        return monEtat;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String toString() {
        return monEtat.getLibelle();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        EtatPassager that = (EtatPassager) obj;
        return monEtat == that.monEtat;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int hashCode() {
        return Objects.hash(monEtat);
    }
}
