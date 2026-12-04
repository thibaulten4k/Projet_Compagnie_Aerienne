import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AvionTest {
    private final ScenarioVol scenario = new ScenarioVol();
    private final Avion avion = new Avion("F-TEST", "A320", 1);
    private final LocalDateTime depart = ScenarioVol.DEPART;

    @Test
    void refuseLesCreneauxInvalides() {
        assertFalse(avion.verifierDisponibilite(null, depart));
        assertFalse(avion.verifierDisponibilite(depart, null));
        assertFalse(avion.verifierDisponibilite(depart, depart));
        assertFalse(avion.verifierDisponibilite(depart, depart.minusHours(1)));
    }

    @Test
    void refuseLeChevauchementEtAccepteLesCreneauxConsecutifs() {
        Vol vol = scenario.vol("AF201");
        assertTrue(avion.affecterVol(vol));
        assertTrue(avion.verifierDisponibilite(depart.minusHours(1), depart));
        assertTrue(avion.verifierDisponibilite(depart.plusHours(2), depart.plusHours(3)));
        assertFalse(avion.verifierDisponibilite(depart.plusHours(1), depart.plusHours(3)));

        Vol concurrent = scenario.vol("AF202");
        assertFalse(avion.affecterVol(concurrent));
        assertNull(concurrent.getAvion());
    }

    @Test
    void unVolAnnuleLibereLeCreneauEtNePeutPasEtreAffecte() {
        Vol vol = scenario.vol("AF201");
        assertTrue(avion.affecterVol(vol));
        vol.setEtat("Annule");

        assertFalse(new Avion("F-AUTRE", "A320", 1).affecterVol(vol));
        assertTrue(avion.affecterVol(scenario.vol("AF202")));
    }

    @Test
    void affectationUniqueEtBidirectionnelle() {
        Vol vol = scenario.vol("AF201");
        Avion autre = new Avion("F-AUTRE", "A320", 1);

        assertTrue(avion.affecterVol(vol));
        assertTrue(avion.affecterVol(vol));
        assertFalse(autre.affecterVol(vol));
        assertSame(avion, vol.getAvion());
        assertEquals(List.of(vol), avion.getVols());
        assertTrue(autre.getVols().isEmpty());
    }

    @Test
    void refuseUnAvionTropPetitPourLesPassagersDejaReserves() {
        Vol vol = scenario.vol("AF201");
        Passager alice = new Passager(1, "Alice", "Paris", "alice@example.test", "P1");
        Passager sam = new Passager(2, "Sam", "Nice", "sam@example.test", "P2");
        assertTrue(new Reservation(1, depart.toLocalDate(), "En attente", alice).ajouterVol(vol));
        assertTrue(new Reservation(2, depart.toLocalDate(), "En attente", sam).ajouterVol(vol));

        assertFalse(avion.affecterVol(vol));
        assertNull(vol.getAvion());
        assertTrue(avion.getVols().isEmpty());
        assertTrue(new Avion("F-AUTRE", "A320", 2).affecterVol(vol));
    }
}
