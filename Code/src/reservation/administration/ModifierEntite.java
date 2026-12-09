package reservation.administration;
import reservation.domaine.*; import java.math.BigDecimal;
public final class ModifierEntite extends CommandeCatalogue { private final Entite entite;
 public ModifierEntite(Catalogue catalogue,Entite entite){super(catalogue);this.entite=entite;}
 protected void appliquer(){catalogue.modifier(entite);}
}
