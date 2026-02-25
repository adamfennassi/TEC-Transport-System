package Faux;

import tec.Bus;
import tec.Passager;

/**
 * Faux passager pour les tests.
 * Permet de tracer les appels de méthodes et contrôler l'état.
 * 
 * @author Adam Fennassi
 * @version 1.0
 */
public class FauxPassager implements Passager {
    
    public static final byte DEHORS = 0;
    public static final byte ASSIS = 1;
    public static final byte DEBOUT = 2;
    
    public byte status = DEHORS;
    public String message = "???";
    public String nom = "FauxPassager";
    public int destination = 5;
    public int dernierArret = -1;
    
    public FauxPassager() {
    }
    
    public FauxPassager(String nom, int destination) {
        this.nom = nom;
        this.destination = destination;
    }

    @Override
    public String nom() {
        return nom;
    }

    @Override
    public boolean estDehors() {
        return status == DEHORS;
    }

    @Override
    public boolean estAssis() {
        return status == ASSIS;
    }

    @Override
    public boolean estDebout() {
        return status == DEBOUT;
    }

    @Override
    public void accepterSortie() {
        message = ":accepterSortie:";
        status = DEHORS;
    }

    @Override
    public void accepterPlaceAssise() {
        message = ":accepterPlaceAssise:";
        status = ASSIS;
    }

    @Override
    public void accepterPlaceDebout() {
        message = ":accepterPlaceDebout:";
        status = DEBOUT;
    }

    @Override
    public void nouvelArret(Bus bus, int numeroArret) {
        message = ":nouvelArret " + numeroArret + ":";
        dernierArret = numeroArret;
    }
    
    @Override
    public int getDestination() {
        return destination;
    }
    
    /**
     * Réinitialise le message tracé.
     */
    public void resetMessage() {
        message = "???";
    }
}
