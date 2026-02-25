package Faux;

import tec.Bus;
import tec.Passager;
import tec.Transport;
import tec.UsagerInvalideException;

/**
 * Faux bus vide pour les tests.
 * Toujours des places disponibles.
 * 
 * @author Adam Fennassi
 * @version 1.0
 */
public class FauxBusVide implements Bus, Transport {
    
    public String message = "???";
    public int arretActuel = 0;

    @Override
    public boolean aPlaceAssise() {
        return true;
    }

    @Override
    public boolean aPlaceDebout() {
        return true;
    }

    @Override
    public void demanderPlaceAssise(Passager p) {
        message = ":demanderPlaceAssise:";
        p.accepterPlaceAssise();
    }

    @Override
    public void demanderPlaceDebout(Passager p) {
        message = ":demanderPlaceDebout:";
        p.accepterPlaceDebout();
    }

    @Override
    public void demanderChangerEnDebout(Passager p) {
        message = ":demanderChangerEnDebout:";
        p.accepterPlaceDebout();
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
        return 0;
    }
    
    @Override
    public int getPlacesAssisesLibres() {
        return 10;
    }
    
    @Override
    public int getPlacesDeboutLibres() {
        return 10;
    }
    
    public void resetMessage() {
        message = "???";
    }
}
