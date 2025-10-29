package controller;
// Le fichier est dans le package "controller", donc il fait partie de la logique de contrôle du jeu.

import model.TicTacToe;
import model.Player;
import view.InteractionUtilisateur;
import view.View;
// Ces importations permettent d'utiliser les classes du modèle (logique du jeu) et de la vue (affichage).

public class TicTacToeControllerVisitor implements GameStateVisitor {
// Cette classe gère la logique du jeu Tic Tac Toe.
// Elle implémente "GameStateVisitor" → cela veut dire qu’elle contient le code à exécuter pour chaque état du jeu.
// (START, PLAYER1_TURN, PLAYER2_TURN, GAME_OVER)

    // === ATTRIBUTS ===
    private TicTacToe game;             // Contient la logique du jeu (grille, vérification de victoire, etc.)
    private Player player1;             // Le joueur 1
    private Player player2;             // Le joueur 2
    private InteractionUtilisateur interaction; // Sert à gérer les entrées du joueur (ex : choix de case)

    private TicTacToeState state = TicTacToeState.START; // État actuel du jeu, commence par "START"
    private Player lastPlayer;          // Le dernier joueur qui a joué
    private int[] lastMove;             // Les coordonnées du dernier coup joué (ex : [ligne, colonne])

    // === CONSTRUCTEUR ===
    public TicTacToeControllerVisitor(TicTacToe game, Player player1, Player player2, InteractionUtilisateur interaction) {
        this.game = game;               // On stocke le jeu
        this.player1 = player1;         // On stocke le joueur 1
        this.player2 = player2;         // On stocke le joueur 2
        this.interaction = interaction; // On stocke la manière d’interagir avec le joueur
    }

    // === MÉTHODE PRINCIPALE ===
    public void play() {
        View.afficherMessage("=== Début du jeu Tic Tac Toe ===");
        // Affiche un message pour annoncer le début du jeu

        while (state != TicTacToeState.GAME_OVER) {
            // Tant que le jeu n’est pas fini...
            state.accept(this);
            // On appelle "accept" sur l’état actuel → cela fait venir le bon "visitX" (visitStart, visitPlayer1Turn, etc.)
        }
    }

    // === MÉTHODES INTERNES ===

    private void displayBoard() {
        game.display();
        // Demande à la classe du jeu d’afficher la grille actuelle
    }

    private void playTurn(Player current) {
        int[] move = game.getMoveFromPlayer(current);
        // Demande au joueur où il veut jouer (coordonnées)

        game.setOwner(move[0], move[1], current);
        // Place le symbole du joueur dans la grille à la position choisie

        lastPlayer = current;
        // On garde en mémoire le joueur qui vient de jouer

        lastMove = move;
        // On garde en mémoire la position du dernier coup

        displayBoard();
        // On affiche la grille mise à jour
    }

    // === IMPLÉMENTATION DU VISITOR ===

    @Override
    public void visitStart() {
        // Méthode appelée quand l’état est "START"
        displayBoard();                       // Affiche la grille vide
        state = TicTacToeState.PLAYER1_TURN;  // Puis passe au tour du joueur 1
    }

    @Override
    public void visitPlayer1Turn() {
        // Méthode appelée quand c’est le tour du joueur 1
        playTurn(player1); // Le joueur 1 joue

        if (game.isOver(lastMove[0], lastMove[1], player1)) {
            // Si le coup du joueur 1 termine la partie (victoire ou grille pleine)
            state = TicTacToeState.GAME_OVER; // Passe à l’état "fin du jeu"
        } else {
            state = TicTacToeState.PLAYER2_TURN; // Sinon, c’est au joueur 2
        }
    }

    @Override
    public void visitPlayer2Turn() {
        // Méthode appelée quand c’est le tour du joueur 2
        playTurn(player2); // Le joueur 2 joue

        if (game.isOver(lastMove[0], lastMove[1], player2)) {
            // Si le joueur 2 a gagné
            state = TicTacToeState.GAME_OVER;
        } else {
            state = TicTacToeState.PLAYER1_TURN; // Sinon, on repasse au joueur 1
        }
    }

    @Override
    public void visitGameOver() {
        // Méthode appelée quand l’état est "GAME_OVER"
        if (lastPlayer != null && game.isOver(lastMove[0], lastMove[1], lastPlayer)) {
            // Si le dernier joueur a gagné
            View.afficherMessage("Fin du jeu ! Le joueur " + lastPlayer.getRepresentation() + " a gagné !");
        } else {
            // Sinon, c’est un match nul
            View.afficherMessage("Fin du jeu ! Match nul !");
        }
    }
}
