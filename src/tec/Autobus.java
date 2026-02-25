package tec;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Classe représentant un autobus dans le système de transport.
 * <p>
 * Un autobus gère des places assises et debout pour les passagers
 * et avance à chaque arrêt tout en permettant aux passagers de monter,
 * descendre, ou changer de position.
 * </p>
 * 
 * @author Adam Fennassi
 * @version 1.0
 */
public class Autobus implements Bus, Transport {

    /** Capacité maximale de places assises. */
    private final int capaciteAssise;
    
    /** Capacité maximale de places debout. */
    private final int capaciteDebout;

    /** Liste des passagers assis. */
    private final List<Passager> passagersAssis;
    
    /** Liste des passagers debout. */
    private final List<Passager> passagersDebout;

    /** Numéro de l'arrêt actuel. */
    private int arretActuel;

    /**
     * Constructeur pour initialiser l'autobus avec des capacités spécifiques.
     *
     * @param capaciteAssise nombre de places assises (doit être >= 0)
     * @param capaciteDebout nombre de places debout (doit être >= 0)
     * @throws IllegalArgumentException si les capacités sont négatives
     */
    public Autobus(int capaciteAssise, int capaciteDebout) {
        if (capaciteAssise < 0) {
            throw new IllegalArgumentException("La capacité assise ne peut pas être négative");
        }
        if (capaciteDebout < 0) {
            throw new IllegalArgumentException("La capacité debout ne peut pas être négative");
        }
        
        this.capaciteAssise = capaciteAssise;
        this.capaciteDebout = capaciteDebout;
        this.passagersAssis = new ArrayList<>();
        this.passagersDebout = new ArrayList<>();
        this.arretActuel = 0;
    }

    /**
     * Constructeur alternatif avec la même capacité pour assis et debout.
     *
     * @param nbPlace nombre de places pour chaque type
     */
    public Autobus(int nbPlace) {
        this(nbPlace, nbPlace);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean aPlaceAssise() {
        return passagersAssis.size() < capaciteAssise;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean aPlaceDebout() {
        return passagersDebout.size() < capaciteDebout;
    }
    
    /**
     * {@inheritDoc}
     */
    @Override
    public int getPlacesAssisesLibres() {
        return capaciteAssise - passagersAssis.size();
    }
    
    /**
     * {@inheritDoc}
     */
    @Override
    public int getPlacesDeboutLibres() {
        return capaciteDebout - passagersDebout.size();
    }
    
    /**
     * {@inheritDoc}
     */
    @Override
    public int getNombrePassagers() {
        return passagersAssis.size() + passagersDebout.size();
    }

    /**
     * {@inheritDoc}
     * 
     * @throws IllegalStateException si le passager est déjà assis
     * @throws NullPointerException si le passager est null
     */
    @Override
    public void demanderPlaceAssise(Passager p) {
        Objects.requireNonNull(p, "Le passager ne peut pas être null");
        
        if (p.estAssis()) {
            throw new IllegalStateException("Le passager est déjà assis");
        }
        
        if (passagersAssis.contains(p) || passagersDebout.contains(p)) {
            throw new IllegalStateException("Le passager est déjà dans le bus");
        }
        
        if (aPlaceAssise()) {
            passagersAssis.add(p);
            p.accepterPlaceAssise();
        }
    }

    /**
     * {@inheritDoc}
     * 
     * @throws NullPointerException si le passager est null
     */
    @Override
    public void demanderPlaceDebout(Passager p) {
        Objects.requireNonNull(p, "Le passager ne peut pas être null");
        
        if (p.estDebout()) {
            throw new IllegalStateException("Le passager est déjà debout");
        }
        
        if (passagersAssis.contains(p) || passagersDebout.contains(p)) {
            throw new IllegalStateException("Le passager est déjà dans le bus");
        }
        
        if (aPlaceDebout()) {
            passagersDebout.add(p);
            p.accepterPlaceDebout();
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void demanderChangerEnDebout(Passager p) {
        Objects.requireNonNull(p, "Le passager ne peut pas être null");
        
        if (aPlaceDebout() && passagersAssis.contains(p)) {
            passagersAssis.remove(p);
            passagersDebout.add(p);
            p.accepterPlaceDebout();
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void demanderChangerEnAssis(Passager p) {
        Objects.requireNonNull(p, "Le passager ne peut pas être null");
        
        if (aPlaceAssise() && passagersDebout.contains(p)) {
            passagersDebout.remove(p);
            passagersAssis.add(p);
            p.accepterPlaceAssise();
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void demanderSortie(Passager p) {
        Objects.requireNonNull(p, "Le passager ne peut pas être null");
        
        boolean wasInBus = passagersAssis.remove(p) || passagersDebout.remove(p);
        if (wasInBus) {
            p.accepterSortie();
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void allerArretSuivant() {
        arretActuel++;
        
        // Copie pour éviter ConcurrentModificationException
        List<Passager> tousLesPassagers = new ArrayList<>();
        tousLesPassagers.addAll(passagersAssis);
        tousLesPassagers.addAll(passagersDebout);

        for (Passager passager : tousLesPassagers) {
            passager.nouvelArret(this, arretActuel);
        }
    }
    
    /**
     * {@inheritDoc}
     */
    @Override
    public int getArretActuel() {
        return arretActuel;
    }
    
    /**
     * Retourne la capacité totale de places assises.
     * 
     * @return la capacité assise
     */
    public int getCapaciteAssise() {
        return capaciteAssise;
    }
    
    /**
     * Retourne la capacité totale de places debout.
     * 
     * @return la capacité debout
     */
    public int getCapaciteDebout() {
        return capaciteDebout;
    }
    
    /**
     * Retourne une copie non modifiable de la liste des passagers assis.
     * 
     * @return liste des passagers assis
     */
    public List<Passager> getPassagersAssis() {
        return Collections.unmodifiableList(new ArrayList<>(passagersAssis));
    }
    
    /**
     * Retourne une copie non modifiable de la liste des passagers debout.
     * 
     * @return liste des passagers debout
     */
    public List<Passager> getPassagersDebout() {
        return Collections.unmodifiableList(new ArrayList<>(passagersDebout));
    }
    
    /**
     * Retourne tous les passagers (assis et debout).
     * 
     * @return liste de tous les passagers
     */
    public List<Passager> getTousLesPassagers() {
        List<Passager> tous = new ArrayList<>();
        tous.addAll(passagersAssis);
        tous.addAll(passagersDebout);
        return Collections.unmodifiableList(tous);
    }
    
    /**
     * Vérifie si le bus est plein (plus aucune place disponible).
     * 
     * @return true si le bus est complet
     */
    public boolean estPlein() {
        return !aPlaceAssise() && !aPlaceDebout();
    }
    
    /**
     * Vérifie si le bus est vide (aucun passager).
     * 
     * @return true si le bus est vide
     */
    public boolean estVide() {
        return passagersAssis.isEmpty() && passagersDebout.isEmpty();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String toString() {
        return "[arret:" + arretActuel + 
               ", assis:" + passagersAssis.size() + "/" + capaciteAssise + 
               ", debout:" + passagersDebout.size() + "/" + capaciteDebout + "]";
    }
}
