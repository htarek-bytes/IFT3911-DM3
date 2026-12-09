package reservation.administration;
import reservation.domaine.*; import java.math.BigDecimal;
public final class AffecterPrix extends CommandeCatalogue { private final String id,classe; private final BigDecimal montant;
 public AffecterPrix(Catalogue catalogue,String id,String classe,BigDecimal montant){super(catalogue);this.id=id;this.classe=classe;this.montant=montant;}
 protected void appliquer(){catalogue.affecterPrix(id,classe,montant);}
}
