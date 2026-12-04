import java.time.LocalDate;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RegistresTest {
    private static final LocalDate EMBAUCHE = LocalDate.of(2020, 1, 15);

    @AfterEach
    void nettoyerRegistres() {
        Aeroport.supprimerAeroport("ORY");
        Avion.supprimerAvion("F-REG");
        Pilote.supprimerPilote(501);
        PersonnelCabine.supprimerPersonnel(502);
        Passager.supprimerPassager(503);
        Employe.supprimerEmploye(504);
    }

    @Test
    void gereUnAeroportSansTenirCompteDeLaCasse() {
        Aeroport aeroport = new Aeroport("ORY", "Orly", "Ancienne description");
        Aeroport.ajouterAeroport(aeroport);
        Aeroport.ajouterAeroport(new Aeroport("ory", "Autre ville", "Doublon"));
        Aeroport.modifierAeroport("ory", "Paris", "Nouvelle description");

        assertSame(aeroport, Aeroport.chercherAeroport("ory"));
        assertEquals(1, Aeroport.getAeroports().stream().filter(entree -> entree.getNom().equalsIgnoreCase("ORY")).count());
        assertEquals("Paris", aeroport.getVille());
        assertEquals("Nouvelle description", aeroport.getDescription());
        Aeroport.supprimerAeroport("ory");
        assertNull(Aeroport.chercherAeroport("ORY"));
    }

    @Test
    void gereUnAvionEtRefuseUneCapaciteInvalide() {
        Avion avion = new Avion("F-REG", "A320", 180);
        Avion.ajouterAvion(avion);
        Avion.ajouterAvion(new Avion("F-REG", "Doublon", 10));
        Avion.modifierAvion("F-REG", "A321", 0);

        assertSame(avion, Avion.chercherAvion("F-REG"));
        assertEquals("A320", avion.getModele());
        assertEquals(180, avion.getCapacite());
        Avion.modifierAvion("F-REG", "A321", 220);
        assertEquals("A321", avion.getModele());
        assertEquals(220, avion.getCapacite());
        Avion.supprimerAvion("F-REG");
        assertNull(Avion.chercherAvion("F-REG"));
    }

    @Test
    void synchroniseLesRegistresDuPersonnelEtRetrouveLesRoles() {
        Pilote pilote = new Pilote(501, "Lina", "Paris", "lina@example.test", 501, EMBAUCHE, "ATPL", 1500);
        PersonnelCabine cabine = new PersonnelCabine(502, "Sam", "Nice", "sam@example.test", 502, EMBAUCHE, "CCA");
        Employe employe = new Employe(504, "Kim", "Lyon", "kim@example.test", 504, EMBAUCHE);
        Pilote.ajouterPilote(pilote);
        PersonnelCabine.ajouterPersonnel(cabine);
        Employe.ajouterEmploye(employe);

        assertSame(pilote, Pilote.chercherPilote(501));
        assertSame(pilote, Employe.chercherEmploye(501));
        assertSame(pilote, Personne.chercherPersonne(501));
        assertSame(cabine, PersonnelCabine.chercherPersonnel(502));
        assertSame(cabine, Employe.chercherEmploye(502));
        assertSame(cabine, Personne.chercherPersonne(502));
        assertEquals("Pilote", Employe.obtenirRole(501));
        assertEquals("Personnel cabine", Employe.obtenirRole(502));
        assertEquals("Employe", Employe.obtenirRole(504));

        Pilote.supprimerPilote(501);
        PersonnelCabine.supprimerPersonnel(502);
        assertNull(Pilote.chercherPilote(501));
        assertNull(PersonnelCabine.chercherPersonnel(502));
        assertNull(Employe.chercherEmploye(501));
        assertNull(Employe.chercherEmploye(502));
        assertNull(Personne.chercherPersonne(501));
        assertNull(Personne.chercherPersonne(502));
        assertEquals("Employe introuvable", Employe.obtenirRole(501));
    }

    @Test
    void synchroniseLeRegistrePassagerEtRefuseUnIdentifiantDejaAttribue() {
        Passager passager = new Passager(503, "Alice", "Paris", "alice@example.test", "P1");
        Passager.ajouterPassager(passager);
        Employe.ajouterEmploye(new Employe(503, "Sam", "Nice", "sam@example.test", 504, EMBAUCHE));
        Passager.modifierPassager(503, "Alice Martin", "Lyon", "martin@example.test", "P2");

        assertSame(passager, Passager.chercherPassager(503));
        assertSame(passager, Personne.chercherPersonne(503));
        assertNull(Employe.chercherEmploye(504));
        assertEquals("Alice Martin", passager.getNom());
        assertEquals("Lyon", passager.getAdresse());
        assertEquals("martin@example.test", passager.getContact());
        assertEquals("P2", passager.getPasseport());

        Passager.supprimerPassager(503);
        assertNull(Passager.chercherPassager(503));
        assertNull(Personne.chercherPersonne(503));
    }
}
