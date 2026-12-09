package reservation.creation;
import reservation.domaine.*;
import java.time.LocalDateTime;
import java.util.List;

public abstract class FabriqueTransport {
    public abstract PointDeService creerPointDeService(String code, String nom);
    public abstract Transporteur creerTransporteur(String code, String nom);
    public abstract Voyage creerVoyage(String id, Transporteur transporteur, List<PointDeService> escales,
                                      LocalDateTime depart, LocalDateTime arrivee);
}
