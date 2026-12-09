package reservation.domaine;
public final class CompagnieAerienne extends Transporteur { public CompagnieAerienne(String code,String nom) { super(code,nom); if(!getCode().matches("[A-Z]{2}")) throw new IllegalArgumentException("Code invalide"); } }
