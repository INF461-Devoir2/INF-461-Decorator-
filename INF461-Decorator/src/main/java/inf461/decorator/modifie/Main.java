package inf461.decorator.modifie;
public final class Main {
    public static void main(String[] args) {
        Fenetre fenetre = new FenetreSimple("Rapport INF461 : texte dépassant la zone visible");
        fenetre = new DecorateurCurseurVertical(fenetre);
        fenetre = new DecorateurCurseurHorizontal(fenetre);
        fenetre = new DecorateurAugmenterLuminosite(fenetre, 20);
        fenetre = new DecorateurDiminuerLuminosite(fenetre, 10);
        System.out.println(fenetre.dessiner());
        System.out.println(fenetre.decrire());
    }
}
