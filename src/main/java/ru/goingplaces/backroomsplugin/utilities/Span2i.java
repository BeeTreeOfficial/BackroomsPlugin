package ru.goingplaces.backroomsplugin.utilities;


public record Span2i(int from, int to){
    @Override
    public int from() {
        return from;
    }
    @Override
    public int to() {
        return to;
    }

    public int first(){
        return from;
    }
    public int second(){
        return to;
    }

    public static Span2i chunk(){
        return new Span2i(15, 15);
    }
}
