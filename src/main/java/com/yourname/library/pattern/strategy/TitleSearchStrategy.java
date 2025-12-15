package com.yourname.library.pattern.strategy;

import com.yourname.library.model.Book;
import java.util.List;
import java.util.stream.Collectors;

public class TitleSearchStrategy implements SearchStrategy {
    @Override
    public List<Book> search(List<Book> books, String query) {
        if (query == null || query.isEmpty()) return books;
        String lowerQuery = query.toLowerCase();

        return books.stream()
                .filter(b -> b.getTitle() != null && b.getTitle().toLowerCase().contains(lowerQuery))
                .collect(Collectors.toList());

        //Her arama kriterini (Kitap adı, Yazar, ISBN) ayrı bir sınıf olarak kodladık.
        // Örneğin burada sadece başlığa göre filtreleme yapıyoruz.
        // Bu sayede sisteme 'Yayınevine Göre Arama' eklemek istersek mevcut kodlara dokunmadan
        // yeni bir sınıf eklememiz yeterli oluyor
    }
}