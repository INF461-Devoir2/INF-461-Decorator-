package inf461.decorator.cours;
public final class Main {
    public static void main(String[] args) {
        Fenetre verticale = new DecorateurCurseurVertical(new FenetreSimple("Texte long à lire"));
        Fenetre horizontale = new DecorateurCurseurHorizontal(new FenetreSimple("Texte long à lire"));
        Fenetre mixte = new DecorateurCurseurHorizontal(new DecorateurCurseurVertical(new FenetreSimple("Document")));
        System.out.println(verticale.dessiner());
        System.out.println(horizontale.dessiner());
        System.out.println(mixte.decrire());
    }
}
