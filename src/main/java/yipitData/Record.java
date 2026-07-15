package yipitData;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class Record {
    @JsonProperty("id")
    String id;
    @JsonProperty("metrics")
    List<Metric> metrics;

    public List<Metric> getMetrics(){
        return metrics;
    }
}
