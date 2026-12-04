import java.time.LocalDateTime;

final class ScenarioVol {
    static final LocalDateTime DEPART = LocalDateTime.of(2030, 6, 12, 10, 0);

    final Aeroport origine = new Aeroport("CDG", "Paris", "Départ");
    final Aeroport destination = new Aeroport("NCE", "Nice", "Arrivée");

    Vol vol(String numero, LocalDateTime depart, LocalDateTime arrivee) {
        return new Vol(numero, origine, destination, depart, arrivee, "Planifie");
    }

    Vol vol(String numero) {
        return vol(numero, DEPART, DEPART.plusHours(2));
    }
}
