package com.yourname.library.pattern.strategy;

import com.yourname.library.model.Book;
import java.util.List;

public interface SearchStrategy {

    //arama işlemleri için Strategy desenini tercih ettik.
    // Öncelikle tüm arama türlerinin uyması gereken ortak bir arayüz (interface) tanımladık.
    List<Book> search(List<Book> books, String query);
}