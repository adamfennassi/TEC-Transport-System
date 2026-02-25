package Faux;

import tec.Bus;
import tec.Passager;
import tec.Transport;
import tec.UsagerInvalideException;

/**
 * Faux bus plein pour les tests.
 * Aucune place disponible.
 * 
 * @author Adam Fennassi
 * @version 1.0
 */
public class FauxBusPlein implements Bus, Transport {
    
    public String message = "???";
    public int arretActuel = 0;

    @Override
    public boolean aPlaceAssise() {
        return false;
    }

    @Override
    public boolean aPlaceDebout() {
        return false;
    }

    @Override
    public void demanderPlaceAssise(Passager p) {
        message = ":demanderPlaceAssise:";
        // Pas d'acceptation - bus plein
    }

    @Override
    public void demanderPlaceDebout(Passager p) {
        message = ":demanderPlaceDebout:";
        // Pas d'acceptation - bus plein
    }

    @Override
    public void demanderChangerEnDebout(Passager p) {
        message = ":demanderChangerEnDebout:";
        // Pas possible - bus plein
    }

    @Override
    public void demanderChangerEnAssis(Passager p) {
        message = ":demanderChangerEnAssis:";
        // Pas possible - bus plein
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
        return 10;
    }
    
    @Override
    public int getPlacesAssisesLibres() {
        return 0;
    }
    
    @Override
    public int getPlacesDeboutLibres() {
        return 0;
    }
}
