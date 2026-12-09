package reservation.creation;
import reservation.domaine.*;
import java.time.LocalDateTime;
import java.util.List;

public final class FabriqueMaritime extends FabriqueTransport {
    private static final FabriqueMaritime INSTANCE = new FabriqueMaritime();
    private FabriqueMaritime() {}
    public static FabriqueMaritime getInstance() { return INSTANCE; }
    public Port creerPointDeService(String code, String nom) { return new Port(code, nom); }
    public CompagnieCroisiere creerTransporteur(String code, String nom) { return new CompagnieCroisiere(code, nom); }
    public VoyageMaritime creerVoyage(String id, Transporteur transporteur, List<PointDeService> escales,
                                   LocalDateTime depart, LocalDateTime arrivee) {
        if (!(transporteur instanceof CompagnieCroisiere)) throw new IllegalArgumentException("Transporteur de famille incompatible");
        return new VoyageMaritime(id, (CompagnieCroisiere)transporteur, escales, depart, arrivee);
    }
}
