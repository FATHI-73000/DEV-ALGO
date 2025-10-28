package controller;

import model.Game;
import model.Player;
import view.InteractionUtilisateur;
import view.View;

/**
 * Contrôleur générique abstrait pour gérer une partie de jeu avec machine à états.
 */
public abstract class GameController {

    protected Game game;
    protected Player player1, player2;
    protected InteractionUtilisateur interaction;

    protected enum GameState {
        START,
        PLAYER1_TURN,
        PLAYER2_TURN,
        GAME_OVER
    }

    protected GameState state;

    public GameController(Game game, Player player1, Player player2,
                          InteractionUtilisateur interaction) {
        this.game = game;
        this.player1 = player1;
        this.player2 = player2;
        this.interaction = interaction;
        this.state = GameState.START;
    }

    public void play() {
        while (state != GameState.GAME_OVER) {
            switch (state) {
                case START:
                    displayBoard();
                    state = GameState.PLAYER1_TURN;
                    break;

                case PLAYER1_TURN:
                    playTurn(player1);
                    state = game.isOver() ? GameState.GAME_OVER : GameState.PLAYER2_TURN;
                    break;

                case PLAYER2_TURN:
                    playTurn(player2);
                    state = game.isOver() ? GameState.GAME_OVER : GameState.PLAYER1_TURN;
                    break;

                case GAME_OVER:
                    View.afficherFinPartie(determineWinner());
                    break;
            }
        }
    }

    private void playTurn(Player currentPlayer) {
        int[] move;
        int rows = getRows();
        int cols = getCols();

        if (currentPlayer instanceof player.HumanPlayer) {
            move = interaction.demanderCoup(currentPlayer, rows, cols);
            ((player.HumanPlayer) currentPlayer).setLastMove(move[0], move[1]);
        } else {
            move = currentPlayer.getMoveFromPlayer();
        }

        applyMove(currentPlayer, move);
        displayBoard();
    }

    protected abstract int getRows();
    protected abstract int getCols();
    protected abstract Player getCurrentPlayer();
    protected abstract void displayBoard();
    protected abstract String determineWinner();
    protected abstract void applyMove(Player player, int[] move);
}
