package yipitData;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class DataContainer {
    @JsonProperty("records")
    private List<Record> records;

    @JsonProperty("batch_id")
    private String batchId;

    public List<Record> getRecords(){
        return records;
    }

    public void setRecords(List<Record> record){
        this.records=record;
    }




}
