package controller;

import model.TicTacToe;
import model.Player;
import view.InteractionUtilisateur;
import view.View;

public class TicTacToeControllerVisitor implements GameStateVisitor {

    private TicTacToe game;
    private Player player1;
    private Player player2;
    private InteractionUtilisateur interaction;

    private TicTacToeState state = TicTacToeState.START;
    private Player lastPlayer;
    private int[] lastMove;

    public TicTacToeControllerVisitor(TicTacToe game, Player player1, Player player2, InteractionUtilisateur interaction) {
        this.game = game;
        this.player1 = player1;
        this.player2 = player2;
        this.interaction = interaction;
    }

    public void play() {
        View.afficherMessage("=== Début du jeu Tic Tac Toe ===");
        while (state != TicTacToeState.GAME_OVER) {
            state.accept(this);
        }
    }

    private void displayBoard() {
        game.display();
    }

    private void playTurn(Player current) {
        int[] move = game.getMoveFromPlayer(current);
        game.setOwner(move[0], move[1], current);
        lastPlayer = current;
        lastMove = move;
        displayBoard();
    }

    // ---- Implémentation du Visitor ----
    @Override
    public void visitStart() {
        displayBoard();
        state = TicTacToeState.PLAYER1_TURN;
    }

    @Override
    public void visitPlayer1Turn() {
        playTurn(player1);
        if (game.isOver(lastMove[0], lastMove[1], player1)) {
            state = TicTacToeState.GAME_OVER;
        } else {
            state = TicTacToeState.PLAYER2_TURN;
        }
    }

    @Override
    public void visitPlayer2Turn() {
        playTurn(player2);
        if (game.isOver(lastMove[0], lastMove[1], player2)) {
            state = TicTacToeState.GAME_OVER;
        } else {
            state = TicTacToeState.PLAYER1_TURN;
        }
    }

    @Override
    public void visitGameOver() {
        if (lastPlayer != null && game.isOver(lastMove[0], lastMove[1], lastPlayer)) {
            View.afficherMessage("Fin du jeu ! Le joueur " + lastPlayer.getRepresentation() + " a gagné !");
        } else {
            View.afficherMessage("Fin du jeu ! Match nul !");
        }
    }
}
