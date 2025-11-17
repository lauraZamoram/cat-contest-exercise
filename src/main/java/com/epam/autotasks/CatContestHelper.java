package com.epam.autotasks;
import java.lang.Math;
import java.util.List;
import java.util.stream.Collectors;

public class CatContestHelper {

    public static final Integer CARRIER_THRESHOLD = 30;

    public Integer getCarrierNumber(List<Cat> cats) {
        if (cats == null || cats.isEmpty()) return 0; 
        Double numCarriers = cats.stream()
        .map(cat -> (cat.getWeight()<= 0.5 ? 1.0 : cat.getWeight()))
        .reduce(0.0, Double::sum);
        numCarriers = numCarriers/30.0;
        return (int)Math.ceil(numCarriers); 
    }
        
    
    public String getCarrierId(List<Cat> cats) {
        if (cats == null || cats.isEmpty()) return "CF"; 
        String carrierID = cats.stream()
        .map(cat -> cat.getName().substring(0, 3) + cat.getBreed().name().substring(0,3)) 
        .collect(Collectors.joining());

        return "CF" + carrierID.toUpperCase();
        
    }

    public Integer countTeamAwards(List<Cat> cats) {
        if (cats == null || cats.isEmpty()) return 0; 
        Integer awards =  cats.stream()
        .map(cat -> cat.getAwards())
        .reduce(0,Integer::sum);
        return awards;
    }
}