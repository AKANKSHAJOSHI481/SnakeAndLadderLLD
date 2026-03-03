package com.example.BoardEntity;

public class Snake extends boardEntity{
    public Snake(Integer start, Integer end) {
        super(start, end);
        if(start <= end){
            throw new IllegalArgumentException("Snake head position should be higher than its tail");
        }
    }
}
