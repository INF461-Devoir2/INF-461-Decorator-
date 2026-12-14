package inf461.decorator.modifie;
public final class DecorateurCurseurHorizontal extends DecorateurFenetre {
    public DecorateurCurseurHorizontal(Fenetre fenetre) { super(fenetre); }
    @Override public String dessiner() { return super.dessiner() + " | Défilement horizontal activé"; }
    @Override public String decrire() { return super.decrire() + " + curseur horizontal"; }
}
