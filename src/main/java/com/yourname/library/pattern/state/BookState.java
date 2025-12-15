package com.yourname.library.pattern.state;

import com.yourname.library.model.Book;

public interface BookState {
    void borrow(Book book);
    void returnBook(Book book);
    //State desenini uygulamak için önce bir arayüz (interface) tanımladık.
    // Kitap üzerindeki 'Ödünç Alma' ve 'İade Etme' işlemlerini burada soyutladık.
}