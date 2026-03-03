package com.example.BoardEntity;

public abstract class boardEntity {
    private int start;
    private int end;

    public boardEntity(int start, int end) {
        this.start = start;
        this.end = end;
    }
    int getStart(){
        return this.start;
    }
    int getEnd(){
        return this.end;
    }
}
