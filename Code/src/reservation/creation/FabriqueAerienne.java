package reservation.creation;
import reservation.domaine.*;
import java.time.LocalDateTime;
import java.util.List;

public final class FabriqueAerienne extends FabriqueTransport {
    private static final FabriqueAerienne INSTANCE = new FabriqueAerienne();
    private FabriqueAerienne() {}
    public static FabriqueAerienne getInstance() { return INSTANCE; }
    public Aeroport creerPointDeService(String code, String nom) { return new Aeroport(code, nom); }
    public CompagnieAerienne creerTransporteur(String code, String nom) { return new CompagnieAerienne(code, nom); }
    public VoyageAerien creerVoyage(String id, Transporteur transporteur, List<PointDeService> escales,
                                   LocalDateTime depart, LocalDateTime arrivee) {
        if (!(transporteur instanceof CompagnieAerienne)) throw new IllegalArgumentException("Transporteur de famille incompatible");
        return new VoyageAerien(id, (CompagnieAerienne)transporteur, escales, depart, arrivee);
    }
}
