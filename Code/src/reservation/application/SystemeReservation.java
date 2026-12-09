package reservation.application;
import reservation.domaine.*;
import reservation.creation.*;
import reservation.administration.*;
import java.util.*;
import java.math.BigDecimal;
public final class SystemeReservation {
    private final Catalogue catalogue=new Catalogue();
    private final HistoriqueCommandes historique=new HistoriqueCommandes();
    public FabriqueTransport fabrique(String mode) {
        switch(mode.toLowerCase(Locale.ROOT)) {
            case "avion":return FabriqueAerienne.getInstance();
            case "train":return FabriqueFerroviaire.getInstance();
            case "bateau":return FabriqueMaritime.getInstance();
            default:throw new IllegalArgumentException("Mode inconnu");
        }
    }
    public void creer(Entite e) {
        historique.executer(new CreerEntite(catalogue,e));
    }
    public void modifier(Entite e) {
        historique.executer(new ModifierEntite(catalogue,e));
    }
    public void supprimer(String id) {
        historique.executer(new SupprimerEntite(catalogue,id));
    }
    public void affecterPrix(String id,String classe,BigDecimal montant) {
        historique.executer(new AffecterPrix(catalogue,id,classe,montant));
    }
    public void annuler() {
        historique.annulerDerniere();
    }
    public List<Entite> consulter() {
        return catalogue.consulter();
    }
    public Entite trouver(String id) {
        return catalogue.trouver(id);
    }
    public BigDecimal consulterPrix(String id,String classe) {
        return catalogue.consulterPrix(id,classe);
    }
}
