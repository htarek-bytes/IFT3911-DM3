package reservation.domaine;
public abstract class PointDeService implements Entite {
 private final String code; private final String nom;
 protected PointDeService(String code,String nom) {
  if(code==null || code.trim().isEmpty() || nom==null || nom.trim().isEmpty()) throw new IllegalArgumentException("Code et nom requis");
  this.code=code.trim().toUpperCase(java.util.Locale.ROOT); this.nom=nom.trim();
 }
 public final String getId() { return getClass().getSimpleName()+":"+code; }
 public final String getCode() { return code; } public final String getNom() { return nom; }
}
