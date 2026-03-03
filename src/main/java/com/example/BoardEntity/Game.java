package com.example.BoardEntity;

import com.example.enums.GameStatus;
import com.example.models.Player;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Game {
    private final Board board;
    private final Queue<Player> players;
    private final Dice dice;
    private GameStatus gameStatus;
    private Player winner;

    public Game(Builder builder) {
        this.board = builder.board;
        this.players = new LinkedList<>(builder.players);
        this.dice = builder.dice;
        this.gameStatus = GameStatus.NOT_STARTED;
    }

    public void play(){
        if(players.size()<2){
            System.out.println("Cannot start game, need atleast 2 players to start the game");
        }
        this.gameStatus = GameStatus.RUNNING;
        System.out.println("Game Started");
        while (this.gameStatus == GameStatus.RUNNING){
            Player currentPlayer = players.poll();
            Taketurn(currentPlayer);
            if(this.gameStatus == GameStatus.RUNNING){
                players.add(currentPlayer);
            }
        }
        System.out.println("Game Finished");
        if(winner != null){
            System.out.println("Game winner is : " + winner.getName());
        }
    }
    public void Taketurn(Player player){
        int roll = dice.roll();
        System.out.println(player.getName() + "'s turn - dice rolled is " + roll);
        int currentPosition = player.getPosition();
        int nextPosition = currentPosition + roll;
        if(nextPosition > board.getSize()){
            System.out.println("Oops, " + player.getName() + " needs to land on " + board.getSize() + ", so turn is skipped");
        }
        if(nextPosition == board.getSize()){
            player.setPosition(nextPosition);
            this.winner = player;
            this.gameStatus = GameStatus.FINISHED;
            System.out.println("Hurrah! " + player.getName()+ " reached final square and won!");
            return;
        }
        int finalPosition = board.getFinalPosition(nextPosition);
        if (finalPosition > nextPosition){
            System.out.println(player.getName() + " found a ladder and climbed from " + nextPosition + " to " + finalPosition);
        } else if(finalPosition < nextPosition){
            System.out.println("Ooh no ! " + player.getName() + " was bitten by a snake and dropped from " + nextPosition + " to " + finalPosition);
        } else{
            System.out.println(player.getName() + " moved from " + currentPosition + " to " + nextPosition);
        }
        player.setPosition(finalPosition);
        if(roll == 6){
            System.out.println(player.getName() + "rolled a six, so will get another chance to roll");
            Taketurn(player);
        }
    }
    public static class Builder{
        private Board board;
        private Queue<Player>  players;
        private Dice dice;

        public Builder setBoard(int size, List<boardEntity> entities){
            this.board = new Board(size, entities);
            return this;
        }
        public Builder setPlayers(List<String> playerNames){
            this.players = new LinkedList<>();
            for(String playerName : playerNames){
                players.add(new Player(playerName));
            }
            return this;
        }
        public Builder setDice(int minValue, int maxValue){
            this.dice = new Dice(minValue, maxValue);
            return this;
        }
        public Game build(){
            if(board == null || players == null || dice == null){
                throw  new IllegalArgumentException("Board, players and dice must be set to start a game");
            }
            return new Game(this);
        }
    }
}
