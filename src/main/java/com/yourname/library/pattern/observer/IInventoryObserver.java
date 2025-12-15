package com.yourname.library.pattern.observer;

public interface IInventoryObserver {

    //Observer desenini uygulamak için önce dinleyicilerin
    // uyması gereken IInventoryObserver arayüzünü oluşturduk.

    void update();
}