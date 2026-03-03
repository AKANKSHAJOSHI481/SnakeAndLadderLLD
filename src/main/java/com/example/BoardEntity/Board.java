package com.example.BoardEntity;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Board {
    private final int size;
    private final Map<Integer, Integer> snakeAndLadders;

    public Board(int size, List<boardEntity> entities) {
        this.size = size;
        this.snakeAndLadders = new HashMap<>();
        for(boardEntity entity : entities){
            snakeAndLadders.put(entity.getStart(), entity.getEnd());
        }
    }
    public int getSize(){
        return this.size;
    }
    public int getFinalPosition(Integer position){
        return snakeAndLadders.getOrDefault(position, position);
    }
}
