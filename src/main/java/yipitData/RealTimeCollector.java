package yipitData;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public class RealTimeCollector {
    private final BlockingQueue<WebhookEvent> buffer;
    private final ExecutorService service;
    private final AtomicBoolean isRunning;

    public RealTimeCollector(BlockingQueue<WebhookEvent> buffer, ExecutorService service, AtomicBoolean isRunning) {
        this.buffer = buffer;
        this.service = service;
        this.isRunning = isRunning;
    }

    public void startProcessing(){
        if(isRunning.compareAndSet(false,true)){
            service.submit(this::consumeElements);
        }
    }

    public void acceptElements(WebhookEvent event){
        buffer.offer(event);

    }

    private void consumeElements() {
        while(isRunning.get()|| buffer!=null ){
            try {
                WebhookEvent event=buffer.poll(50, TimeUnit.MILLISECONDS);
                if(event!=null){
                    processDownStream(event);
                }

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

    }

    private void processDownStream(WebhookEvent event){
        System.out.println("printing the event"+event+"event id::"+event.getId()+"event importance::"+event.importance());
    }

    private void stop(){
        isRunning.set(false);
        service.shutdown();

    }


}
