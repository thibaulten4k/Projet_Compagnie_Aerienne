import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EquipageTest {
    private final ScenarioVol scenario = new ScenarioVol();
    private final LocalDate embauche = LocalDate.of(2020, 1, 15);
    private final Pilote pilote = new Pilote(1, "Lina", "Paris", "lina@example.test", 101, embauche, "ATPL", 1500);
    private final PersonnelCabine personnel = new PersonnelCabine(2, "Sam", "Nice", "sam@example.test", 102, embauche, "CCA");

    @Test
    void affecterUnPiloteRenseigneLesDeuxCotesEtRefuseSonRemplacement() {
        Vol vol = scenario.vol("AF401");
        Pilote autre = new Pilote(3, "Kim", "Lyon", "kim@example.test", 103, embauche, "ATPL", 2000);

        pilote.affecterVol(vol);
        pilote.affecterVol(vol);
        autre.affecterVol(vol);

        assertSame(pilote, vol.getPilote());
        assertSame(vol, pilote.obtenirVol("AF401"));
        assertEquals(List.of(vol), pilote.getVolsAffectes());
        assertTrue(autre.getVolsAffectes().isEmpty());
    }

    @Test
    void affecterUnPersonnelCabineRenseigneLesDeuxCotesSansDoublon() {
        Vol vol = scenario.vol("AF401");

        personnel.affecterVol(vol);
        personnel.affecterVol(vol);

        assertSame(vol, personnel.obtenirVol("AF401"));
        assertEquals(List.of(vol), personnel.getVolsAffectes());
        assertEquals(List.of(personnel), vol.getEquipage());
    }

    @Test
    void ignoreLesAffectationsSansVolOuSurUnVolAnnule() {
        Vol vol = scenario.vol("AF401");
        vol.setEtat("Annule");

        pilote.affecterVol(null);
        pilote.affecterVol(vol);
        personnel.affecterVol(null);
        personnel.affecterVol(vol);

        assertNull(vol.getPilote());
        assertTrue(vol.getEquipage().isEmpty());
        assertTrue(pilote.getVolsAffectes().isEmpty());
        assertTrue(personnel.getVolsAffectes().isEmpty());
    }
}
