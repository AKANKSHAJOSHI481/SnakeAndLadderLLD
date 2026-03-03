package com.example;

import com.example.BoardEntity.Game;
import com.example.BoardEntity.Ladder;
import com.example.BoardEntity.Snake;
import com.example.BoardEntity.boardEntity;
import com.example.models.Player;

import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        List<boardEntity> entities = List.of(new Snake(17, 7), new Snake(54, 34), new Snake(62, 19), new Snake(98, 79), new Ladder(3, 38), new Ladder(24, 33), new Ladder(42, 93), new Ladder(72, 84));
        List<String> players = Arrays.asList("Alice", "Bob", "Charlie");
        Game game = new Game.Builder().setBoard(100, entities).setPlayers(players).setDice(1,6).build();
        game.play();
    }
}