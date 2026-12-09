package reservation.creation;
import reservation.domaine.*;
import java.time.LocalDateTime;
import java.util.List;

public final class FabriqueFerroviaire extends FabriqueTransport {
    private static final FabriqueFerroviaire INSTANCE = new FabriqueFerroviaire();
    private FabriqueFerroviaire() {}
    public static FabriqueFerroviaire getInstance() { return INSTANCE; }
    public Gare creerPointDeService(String code, String nom) { return new Gare(code, nom); }
    public LigneTrain creerTransporteur(String code, String nom) { return new LigneTrain(code, nom); }
    public VoyageFerroviaire creerVoyage(String id, Transporteur transporteur, List<PointDeService> escales,
                                   LocalDateTime depart, LocalDateTime arrivee) {
        if (!(transporteur instanceof LigneTrain)) throw new IllegalArgumentException("Transporteur de famille incompatible");
        return new VoyageFerroviaire(id, (LigneTrain)transporteur, escales, depart, arrivee);
    }
}
