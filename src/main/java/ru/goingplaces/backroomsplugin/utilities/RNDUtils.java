package ru.goingplaces.backroomsplugin.utilities;

import java.util.Random;

public class RNDUtils {
    public static int randInt(Random random, int from, int to){
        int left = Math.min(from ,to);
        int right =  Math.max(from ,to);
        int between = right - left;
        return random.nextInt(between) + left;
    }
}
