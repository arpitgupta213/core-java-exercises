package com.exercises.callbacks;

public class SynchronousEventListenerImpl implements EventListener{
    @Override
    public String onTrigger(){
        return "Synchronously running callback function";
    }
}
