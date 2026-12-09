package reservation.administration;
import reservation.domaine.*;
import java.util.*;
import java.math.BigDecimal;
public final class Catalogue {
    static final class Etat {
        final Map<String,Entite> entites;
        final Map<String,Map<String,BigDecimal>> prix;
        Etat(Map<String,Entite> e,Map<String,Map<String,BigDecimal>> p) {
            entites=Collections.unmodifiableMap(new LinkedHashMap<>(e));
            prix=Collections.unmodifiableMap(new LinkedHashMap<>(p));
        }
    }
    private Etat etat=new Etat(Collections.emptyMap(),Collections.emptyMap());
    Etat instantane() {
        return etat;
    }
    void restaurer(Etat attendu,Etat ancien) {
        if(etat!=attendu)throw new IllegalStateException("Catalogue modifie hors historique");
        etat=ancien;
    }
    public List<Entite> consulter() {
        return Collections.unmodifiableList(new ArrayList<>(etat.entites.values()));
    }
    public Entite trouver(String id) {
        Entite e=etat.entites.get(id);
        if(e==null)throw new IllegalArgumentException("Entite inconnue: "+id);
        return e;
    }
    public BigDecimal consulterPrix(String id,String classe) {
        trouver(id);
        return etat.prix.getOrDefault(id,Collections.emptyMap()).get(classe);
    }
    private void verifierReferences(Entite e) {
        if(e instanceof Voyage) {
            Voyage v=(Voyage)e;
            List<Entite> references=new ArrayList<>(v.getEscales());
            references.add(v.getTransporteur());
            for(Entite r:references)if(etat.entites.get(r.getId())!=r)throw new IllegalArgumentException("Reference absente ou obsolete: "+r.getId());
        }
    }
    public void creer(Entite e) {
        Objects.requireNonNull(e);
        if(etat.entites.containsKey(e.getId()))throw new IllegalArgumentException("Identifiant deja utilise");
        verifierReferences(e);
        Map<String,Entite> m=new LinkedHashMap<>(etat.entites);
        m.put(e.getId(),e);
        etat=new Etat(m,etat.prix);
    }
    private void verifierNonReference(String id) {
        for(Entite e:etat.entites.values())if(e instanceof Voyage) {
            Voyage v=(Voyage)e;
            if(v.getTransporteur().getId().equals(id)||v.getEscales().stream().anyMatch(p->p.getId().equals(id)))throw new IllegalStateException("Entite utilisee par un voyage");
        }
    }
    public void modifier(Entite e) {
        Entite old=trouver(e.getId());
        if(old.getClass()!=e.getClass())throw new IllegalArgumentException("Type incompatible");
        verifierReferences(e);
        Map<String,Entite> m=new LinkedHashMap<>(etat.entites);
        m.put(e.getId(),e);
        if(e instanceof PointDeService || e instanceof Transporteur) {
            for(Entite element:etat.entites.values()) if(element instanceof Voyage) {
                Voyage v=(Voyage)element;
                Transporteur t=v.getTransporteur();
                boolean change=false;
                if(t.getId().equals(e.getId())) {
                    t=(Transporteur)e;
                    change=true;
                }
                List<PointDeService> escales=new ArrayList<>();
                for(PointDeService p:v.getEscales()) {
                    if(p.getId().equals(e.getId())) {
                        escales.add((PointDeService)e);
                        change=true;
                    }
                    else escales.add(p);
                }
                if(change)m.put(v.getId(),v.avecReferences(t,escales));
            }
        }
        etat=new Etat(m,etat.prix);
    }
    public void supprimer(String id) {
        trouver(id);
        verifierNonReference(id);
        Map<String,Entite> m=new LinkedHashMap<>(etat.entites);
        m.remove(id);
        Map<String,Map<String,BigDecimal>> p=new LinkedHashMap<>(etat.prix);
        p.remove(id);
        etat=new Etat(m,p);
    }
    public void affecterPrix(String id,String classe,BigDecimal montant) {
        if(!(trouver(id) instanceof Voyage)||classe==null||classe.trim().isEmpty()||montant==null||montant.signum()<0)throw new IllegalArgumentException("Tarif invalide");
        Map<String,Map<String,BigDecimal>> p=new LinkedHashMap<>(etat.prix);
        Map<String,BigDecimal> t=new LinkedHashMap<>(p.getOrDefault(id,Collections.emptyMap()));
        t.put(classe,montant);
        p.put(id,Collections.unmodifiableMap(t));
        etat=new Etat(etat.entites,p);
    }
}
