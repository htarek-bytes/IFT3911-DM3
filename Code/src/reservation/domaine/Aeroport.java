package reservation.domaine;
public final class Aeroport extends PointDeService { public Aeroport(String code,String nom) { super(code,nom); if(!getCode().matches("[A-Z]{3}")) throw new IllegalArgumentException("Code invalide"); } }
