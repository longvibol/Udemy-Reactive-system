package com.example.ReactiveDemo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
public class ReactiveDemoController {

    @GetMapping("/demo")
    public Flux<String> getItems() {
        return getItemsFromDatasource();
    }

    private Flux<String> getItemsFromDatasource() {
        return Flux.just("Pen", "Pencil", "Eraser","Notepad"); //Publisher
    }

    public static void main(String[] args){
        new ReactiveDemoController().getItems()
               .log()
//                .subscribe(item->System.out.println("Received: " + item));
               .subscribe();
    }
    
    /*
     * 12:11:24.590 [main] INFO reactor.Flux.Array.1 -- | onSubscribe([Synchronous Fuseable] FluxArray.ArraySubscription)
		12:11:24.595 [main] INFO reactor.Flux.Array.1 -- | request(unbounded) : Max data 
		12:11:24.596 [main] INFO reactor.Flux.Array.1 -- | onNext(Pen)
		12:11:24.596 [main] INFO reactor.Flux.Array.1 -- | onNext(Pencil)
		12:11:24.596 [main] INFO reactor.Flux.Array.1 -- | onNext(Eraser)
		12:11:24.597 [main] INFO reactor.Flux.Array.1 -- | onNext(Notepad)
		12:11:24.597 [main] INFO reactor.Flux.Array.1 -- | onComplete()
     */

}
