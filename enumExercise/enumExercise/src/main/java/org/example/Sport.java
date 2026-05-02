package org.example;


import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Getter;
import lombok.Setter;


import java.io.File;

@Getter
public enum Sport {
    FOOTBALL,
    MARATHON,
    MMA,
    BASKETBALL;

    String name;
    String description;
    String origin;



    public void setDescription(String description) {
        this.description = description;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    static{

        try{
            System.out.println("Im inside static block");

            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode root = objectMapper.readTree(new File("src/main/resources/categories.json"));



            for(Sport sport: Sport.values()){
                JsonNode particularSport = root.get(sport.toString());
                sport.setName(sport.toString());
                sport.setDescription(particularSport.get("description").toString());
                sport.setOrigin(particularSport.get("origin").toString());

            }


        } catch (Exception e) {
            System.out.println("error:"+e.getMessage());
        }


    }

}
