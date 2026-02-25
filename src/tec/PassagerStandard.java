package tec;

import etatPassager.EtatPassager;
import java.util.Objects;

/**
 * Classe représentant un passager standard dans le système de transport.
 * <p>
 * Un passager standard a un nom, une destination (priorité), et un état
 * (dehors, assis, ou debout). Il descend automatiquement à son arrêt de destination.
 * </p>
 * 
 * @author Adam Fennassi
 * @version 1.0
 */
public class PassagerStandard implements Usager, Passager {

    /** Nom du passager. */
    private final String nom;

    /** Arrêt de destination du passager. */
    private final int destination;

    /** État actuel du passager (dehors, assis, debout). */
    private EtatPassager etat;
    
    /** Bus dans lequel le passager est monté (null si dehors). */
    private Bus busActuel;

    /**
     * Constructeur pour créer un passager standard.
     *
     * @param nom le nom du passager (ne peut pas être null ou vide)
     * @param destination l'arrêt de destination (doit être positif)
     * @throws IllegalArgumentException si le nom est vide ou la destination négative
     * @throws NullPointerException si le nom est null
     */
    public PassagerStandard(String nom, int destination) {
        Objects.requireNonNull(nom, "Le nom du passager ne peut pas être null");
        if (nom.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom du passager ne peut pas être vide");
        }
        if (destination < 0) {
            throw new IllegalArgumentException("La destination doit être positive ou nulle");
        }
        this.nom = nom;
        this.destination = destination;
        this.etat = new EtatPassager(EtatPassager.Etat.DEHORS);
        this.busActuel = null;
    }

    /**
     * Constructeur alternatif créant un passager avec un nom généré automatiquement.
     *
     * @param destination l'arrêt de destination
     */
    public PassagerStandard(int destination) {
        this("Passager_" + destination, destination);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String nom() {
        return nom;
    }
    
    /**
     * {@inheritDoc}
     */
    @Override
    public int getDestination() {
        return destination;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean estDehors() {
        return etat.estExterieur();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean estAssis() {
        return etat.estAssis();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean estDebout() {
        return etat.estDebout();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void accepterSortie() {
        etat = new EtatPassager(EtatPassager.Etat.DEHORS);
        busActuel = null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void accepterPlaceAssise() {
        etat = new EtatPassager(EtatPassager.Etat.ASSIS);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void accepterPlaceDebout() {
        etat = new EtatPassager(EtatPassager.Etat.DEBOUT);
    }

    /**
     * {@inheritDoc}
     * <p>
     * Le passager descend si le numéro d'arrêt correspond à sa destination.
     * </p>
     */
    @Override
    public void nouvelArret(Bus bus, int numeroArret) {
        if (bus == null) {
            throw new IllegalArgumentException("Le bus ne peut pas être null");
        }
        
        // Si on est arrivé à destination, on descend
        if (numeroArret >= destination) {
            bus.demanderSortie(this);
        } else if (estDebout() && bus.aPlaceAssise()) {
            // Sinon, si on est debout et qu'une place assise se libère, on s'assoit
            bus.demanderChangerEnAssis(this);
        }
    }

    /**
     * {@inheritDoc}
     * <p>
     * Le passager essaie d'abord de s'asseoir, sinon il reste debout.
     * Si le bus est plein, une exception est levée.
     * </p>
     */
    @Override
    public void monterDans(Transport t) throws UsagerInvalideException {
        if (t == null) {
            throw new UsagerInvalideException("Le transport ne peut pas être null", this, null);
        }
        
        if (!estDehors()) {
            throw new UsagerInvalideException("Le passager n'est pas dehors, il ne peut pas monter", this, t);
        }
        
        if (!(t instanceof Bus)) {
            throw new UsagerInvalideException("Transport non supporté", this, t);
        }
        
        Bus bus = (Bus) t;
        
        if (bus.aPlaceAssise()) {
            bus.demanderPlaceAssise(this);
            busActuel = bus;
        } else if (bus.aPlaceDebout()) {
            bus.demanderPlaceDebout(this);
            busActuel = bus;
        } else {
            throw new UsagerInvalideException("Pas de place disponible dans le bus", this, t);
        }
    }

    /**
     * Retourne le bus dans lequel le passager se trouve actuellement.
     * 
     * @return le bus actuel ou null si le passager est dehors
     */
    public Bus getBusActuel() {
        return busActuel;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String toString() {
        return nom + " " + etat;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        PassagerStandard that = (PassagerStandard) obj;
        return destination == that.destination && Objects.equals(nom, that.nom);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int hashCode() {
        return Objects.hash(nom, destination);
    }
}
