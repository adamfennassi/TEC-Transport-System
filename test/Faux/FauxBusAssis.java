package Faux;

import tec.Bus;
import tec.Passager;
import tec.Transport;
import tec.UsagerInvalideException;

/**
 * Faux bus avec uniquement des places assises.
 * 
 * @author Adam Fennassi
 * @version 1.0
 */
public class FauxBusAssis implements Bus, Transport {
    
    public String message = "???";
    public int arretActuel = 0;

    @Override
    public boolean aPlaceAssise() {
        return true;
    }

    @Override
    public boolean aPlaceDebout() {
        return false;
    }

    @Override
    public void demanderPlaceAssise(Passager p) {
        message = ":demanderPlaceAssise:";
        p.accepterPlaceAssise();
    }

    @Override
    public void demanderPlaceDebout(Passager p) {
        message = ":demanderPlaceDebout:";
        // Pas d'acceptation car pas de place
    }

    @Override
    public void demanderChangerEnDebout(Passager p) {
        message = ":demanderChangerEnDebout:";
        // Pas de place debout
    }

    @Override
    public void demanderChangerEnAssis(Passager p) {
        message = ":demanderChangerEnAssis:";
        p.accepterPlaceAssise();
    }

    @Override
    public void demanderSortie(Passager p) {
        message = ":demanderSortie:";
        p.accepterSortie();
    }

    @Override
    public void allerArretSuivant() throws UsagerInvalideException {
        arretActuel++;
    }
    
    @Override
    public int getArretActuel() {
        return arretActuel;
    }
    
    @Override
    public int getNombrePassagers() {
        return 1;
    }
    
    @Override
    public int getPlacesAssisesLibres() {
        return 5;
    }
    
    @Override
    public int getPlacesDeboutLibres() {
        return 0;
    }
}
