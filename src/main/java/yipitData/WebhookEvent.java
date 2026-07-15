package yipitData;

public class WebhookEvent implements  Comparable<WebhookEvent> {
    private final String id;
    private final String payload;
    private final Importance importance;
    private final long timestamp;


    public WebhookEvent(String id, String payload, Importance importance){
        this.id=id;
        this.payload=payload;
        this.importance=importance;
        timestamp = System.currentTimeMillis();
    }


    public String getId(){
        return id;
    }

    public String getPayload(){
        return payload;
    }

    public Importance importance(){
        return importance;
    }

    @Override
    public int compareTo(WebhookEvent other){
        int importanceCompare=this.importance.compareTo(other.importance);
        if(importanceCompare!=0){
            return importanceCompare;
        }
        return Long.compare(this.timestamp,other.timestamp);
    }



}
