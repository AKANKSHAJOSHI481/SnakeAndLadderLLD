package com.example.BoardEntity;

public class Ladder extends boardEntity{
    public Ladder(Integer start, Integer end) {
        super(start, end);
        if(end <= start) {
            throw new IllegalArgumentException("Ladder end should be greater than start");
        }
    }
}
