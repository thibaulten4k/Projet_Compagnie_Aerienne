import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ReservationTest {
    private final ScenarioVol scenario = new ScenarioVol();
    private final Passager alice = new Passager(1, "Alice", "Paris", "alice@example.test", "P1");
    private final Passager sam = new Passager(2, "Sam", "Nice", "sam@example.test", "P2");

    @AfterEach
    void nettoyerRegistre() {
        Reservation.supprimerReservation(301);
    }

    @Test
    void unPassagerPeutRegrouperDeuxVolsDansUneReservation() {
        Vol aller = scenario.vol("AF301");
        Vol retour = scenario.vol("AF302");

        Reservation reservation = alice.reserverVol(301, aller);
        assertNotNull(reservation);
        assertSame(reservation, alice.reserverVol(301, retour));
        assertSame(reservation, Reservation.chercherReservation(301));
        assertSame(reservation, alice.obtenirReservations(301));
        assertSame(alice, reservation.getPassager());
        assertEquals("En attente", reservation.getStatut());
        assertEquals(List.of(reservation), alice.getReservations());
        assertEquals(List.of(aller, retour), reservation.getVolsReserves());
        assertEquals(List.of(reservation), aller.getReservations());
        assertEquals(List.of(reservation), retour.getReservations());
        assertNull(sam.reserverVol(301, aller));
        assertTrue(sam.getReservations().isEmpty());
    }

    @Test
    void refuserUnVolAbsentOuAnnuleNeCreePasDeReservation() {
        Vol vol = scenario.vol("AF301");
        vol.setEtat("Annule");

        assertNull(alice.reserverVol(301, null));
        assertNull(alice.reserverVol(301, vol));
        assertNull(Reservation.chercherReservation(301));
        assertTrue(alice.getReservations().isEmpty());
    }

    @Test
    void confirmerNecessiteUnVolEtUneReservationActive() {
        Reservation reservation = reservation(301, alice);
        reservation.confirmerReservation();
        assertEquals("En attente", reservation.getStatut());

        assertTrue(reservation.ajouterVol(scenario.vol("AF301")));
        reservation.confirmerReservation();
        assertEquals("Confirmee", reservation.getStatut());

        reservation.annulerReservation();
        reservation.confirmerReservation();
        assertEquals("Annulee", reservation.getStatut());
        assertFalse(reservation.ajouterVol(scenario.vol("AF302")));
    }

    @Test
    void unVolCompletRefuseUnNouveauPassagerPuisUneAnnulationLibereLaPlace() {
        Vol vol = scenario.vol("AF301");
        assertTrue(new Avion("F-TEST", "A320", 1).affecterVol(vol));
        Reservation premiere = alice.reserverVol(301, vol);
        assertNotNull(premiere);
        Reservation seconde = reservation(302, sam);

        assertFalse(seconde.ajouterVol(vol));
        assertTrue(seconde.getVolsReserves().isEmpty());
        assertEquals(List.of(premiere), vol.getReservations());
        assertEquals(List.of(alice), vol.listingPassager());

        alice.annulerReservation(301);

        assertEquals("Annulee", premiere.getStatut());
        assertNull(alice.reserverVol(301, vol));
        assertTrue(seconde.ajouterVol(vol));
        assertEquals(List.of(sam), vol.listingPassager());
    }

    @Test
    void plusieursReservationsDuMemePassagerNeConsommentQuUnePlace() {
        Vol vol = scenario.vol("AF301");
        assertTrue(new Avion("F-TEST", "A320", 1).affecterVol(vol));
        Reservation premiere = reservation(301, alice);
        Reservation seconde = reservation(302, alice);

        assertTrue(premiere.ajouterVol(vol));
        assertTrue(premiere.ajouterVol(vol));
        assertTrue(seconde.ajouterVol(vol));

        assertEquals(List.of(vol), premiere.getVolsReserves());
        assertEquals(List.of(premiere, seconde), vol.getReservations());
        assertEquals(List.of(alice), vol.listingPassager());
    }

    private Reservation reservation(int numero, Passager passager) {
        return new Reservation(numero, LocalDate.of(2030, 6, 1), "En attente", passager);
    }
}
