import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.params.provider.Arguments.arguments;

class VolTest {
    private final ScenarioVol scenario = new ScenarioVol();

    @AfterEach
    void nettoyerRegistre() {
        Vol.supprimerVol("AF101");
        Vol.supprimerVol("AF102");
        Vol.supprimerVol("AF103");
    }

    @Test
    void planifierUnVolLeLieAuxDeuxAeroportsEtRefuseUnNumeroDuplique() {
        Vol vol = scenario.vol("AF101");

        assertTrue(Vol.planifierVol(vol));
        assertFalse(Vol.planifierVol(scenario.vol("AF101")));
        assertSame(vol, Vol.obtenirVol("AF101"));
        assertEquals(List.of(vol), scenario.origine.getVols());
        assertEquals(List.of(vol), scenario.destination.getVols());
    }

    static Stream<Arguments> horairesInvalides() {
        return Stream.of(
                arguments(null, ScenarioVol.DEPART),
                arguments(ScenarioVol.DEPART, null),
                arguments(ScenarioVol.DEPART, ScenarioVol.DEPART),
                arguments(ScenarioVol.DEPART, ScenarioVol.DEPART.minusHours(1)));
    }

    @ParameterizedTest
    @MethodSource("horairesInvalides")
    void refuseLesHorairesInvalides(LocalDateTime depart, LocalDateTime arrivee) {
        assertFalse(Vol.planifierVol(scenario.vol("AF101", depart, arrivee)));
        assertNull(Vol.chercherVol("AF101"));
        assertTrue(scenario.origine.getVols().isEmpty());
    }

    @Test
    void refuseUneOrigineManquanteOuUneDestinationIdentique() {
        Vol vol = scenario.vol("AF101");
        vol.setOrigine(null);
        assertFalse(Vol.planifierVol(vol));

        vol.setOrigine(scenario.destination);
        assertFalse(Vol.planifierVol(vol));
        assertNull(Vol.chercherVol("AF101"));
    }

    @Test
    void planningFiltreParDateDeDepartEtExclutLesVolsAnnules() {
        Vol actif = scenario.vol("AF101");
        Vol annule = scenario.vol("AF102");
        Vol lendemain = scenario.vol("AF103", ScenarioVol.DEPART.plusDays(1),
                ScenarioVol.DEPART.plusDays(1).plusHours(2));
        assertTrue(Vol.planifierVol(actif));
        assertTrue(Vol.planifierVol(annule));
        assertTrue(Vol.planifierVol(lendemain));

        Vol.annulerVol("AF102");

        assertEquals(List.of(actif), Vol.obtenirPlanning(ScenarioVol.DEPART.toLocalDate()));
    }

    @Test
    void annulerUnVolAnnuleSesReservationsEtRetireSesPassagers() {
        Vol vol = scenario.vol("AF101");
        assertTrue(Vol.planifierVol(vol));
        Passager passager = new Passager(1, "Alice", "Paris", "alice@example.test", "P1");
        Reservation reservation = new Reservation(1, ScenarioVol.DEPART.toLocalDate(), "En attente", passager);
        assertTrue(reservation.ajouterVol(vol));
        reservation.confirmerReservation();

        Vol.annulerVol("AF101");

        assertEquals("Annule", vol.getEtat());
        assertEquals("Annulee", reservation.getStatut());
        assertTrue(vol.listingPassager().isEmpty());
    }
}
