package yipitData;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Metric {
    @JsonProperty("type")
    String type;
    @JsonProperty("value")
    double value;

    public String getType(){
        return type;
    }

    public double getValue(){
        return value;
    }


}
