package controller;

import model.TicTacToe;
import model.Player;
import view.InteractionUtilisateur;
import view.View;

public class TicTacToeController {

    private TicTacToe game;
    private Player player1;
    private Player player2;
    private InteractionUtilisateur interaction;

    private Player lastPlayer;   // Pour savoir qui a joué le dernier coup
    private int[] lastMove;      // Pour garder les coordonnées du dernier coup

    private GameState state = GameState.START;

    private enum GameState {
        START,
        PLAYER1_TURN,
        PLAYER2_TURN,
        GAME_OVER
    }

    public TicTacToeController(TicTacToe game, Player player1, Player player2, InteractionUtilisateur interaction) {
        this.game = game;
        this.player1 = player1;
        this.player2 = player2;
        this.interaction = interaction;
    }

    // Retourne le joueur courant selon l'état
    private Player getCurrentPlayer() {
        switch (state) {
            case PLAYER1_TURN: return player1;
            case PLAYER2_TURN: return player2;
            default: return null;
        }
    }

    // Affiche le plateau
    private void displayBoard() {
        game.display();
    }

    // Joue un tour pour le joueur courant
    private void playTurn(Player current) {
        int[] move = game.getMoveFromPlayer(current); // Récupère le coup
        game.setOwner(move[0], move[1], current);     // Applique le coup
        lastPlayer = current;                          // Mémorise le joueur
        lastMove = move;                               // Mémorise le coup
        displayBoard();
    }

    // Boucle principale avec machine à états
    public void play() {
        View.afficherMessage("=== Début du jeu Tic Tac Toe ===");

        while (state != GameState.GAME_OVER) {
            switch(state) {
                case START:
                    displayBoard();
                    state = GameState.PLAYER1_TURN;
                    break;

                case PLAYER1_TURN:
                    playTurn(player1);
                    state = game.isOver(lastMove[0], lastMove[1], player1) ? GameState.GAME_OVER : GameState.PLAYER2_TURN;
                    break;

                case PLAYER2_TURN:
                    playTurn(player2);
                    state = game.isOver(lastMove[0], lastMove[1], player2) ? GameState.GAME_OVER : GameState.PLAYER1_TURN;
                    break;

                case GAME_OVER:
                    if (lastPlayer != null && game.isOver(lastMove[0], lastMove[1], lastPlayer)) {
                        View.afficherMessage("Fin du jeu ! Le joueur " + lastPlayer.getRepresentation() + " a gagné !");
                    } else {
                        View.afficherMessage("Fin du jeu ! Match nul !");
                    }
                    return; // Fin de la partie
            }
        }
    }
}
