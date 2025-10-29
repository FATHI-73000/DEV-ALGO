package controller;
// Cette ligne indique dans quel "package" (ou dossier logique) se trouve le fichier.
// Cela sert à bien organiser le projet Java.
// Ici, ton fichier est rangé dans le dossier "controller".

public enum TicTacToeState {
// "public" : rend cette énumération accessible depuis d’autres fichiers.
// "enum" : signifie qu’on crée une énumération, c’est-à-dire une liste de valeurs fixes.
// "TicTacToeState" : nom de cette énumération. Elle représente les différents états possibles du jeu de Tic-Tac-Toe (morpion).

    START {
        @Override
        public void accept(GameStateVisitor visitor) { visitor.visitStart(); }
    },
    // START = état de départ du jeu.
    // "@Override" : on redéfinit ici la méthode "accept" définie plus bas.
    // "accept(GameStateVisitor visitor)" : méthode qui reçoit un "visitor" (un objet d'une autre classe).
    // "visitor.visitStart()" : indique au visiteur que le jeu est à l’état de départ (START).

    PLAYER1_TURN {
        @Override
        public void accept(GameStateVisitor visitor) { visitor.visitPlayer1Turn(); }
    },
    // PLAYER1_TURN = c’est le tour du joueur 1.
    // Le visiteur est informé qu’on est dans cet état pour pouvoir effectuer l’action correspondante.

    PLAYER2_TURN {
        @Override
        public void accept(GameStateVisitor visitor) { visitor.visitPlayer2Turn(); }
    },
    // PLAYER2_TURN = c’est le tour du joueur 2.
    // Le visiteur saura qu’il doit exécuter le comportement associé au joueur 2.

    GAME_OVER {
        @Override
        public void accept(GameStateVisitor visitor) { visitor.visitGameOver(); }
    };
    // GAME_OVER = la partie est terminée (victoire ou match nul).
    // "visitor.visitGameOver()" : le visiteur exécute les actions liées à la fin du jeu.
    // Le point-virgule est important ici car la liste des états est terminée.

    public abstract void accept(GameStateVisitor visitor);
    // Cette ligne définit une méthode abstraite appelée "accept".
    // "abstract" : veut dire que cette méthode n’a pas de contenu ici,
    // mais que chaque état (START, PLAYER1_TURN, etc.) doit obligatoirement l’implémenter.
    // Elle sert à dire au "visitor" quoi faire selon l’état actuel du jeu.
}
