package com.example;

import java.util.List;
import java.util.Arrays;

public class Alex extends Lion {


    public Alex(Feline feline) throws Exception {
        super(feline, "Самец");
    }


    public List<String> getFriends() {
        return Arrays.asList("Marty", "Gloria", "Melman");
    }


    public String getPlaceOfLiving() {
        return "New York Zoo";
    }


    @Override
    public int getKittens() {
        return 0;
    }
}
