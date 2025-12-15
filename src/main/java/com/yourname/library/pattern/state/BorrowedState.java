package com.yourname.library.pattern.state;

import com.yourname.library.model.Book;

public class BorrowedState implements BookState {
    @Override
    public void borrow(Book book) {
        System.out.println("HATA: Bu kitap şu an başkasında (Ödünçte). Tekrar ödünç verilemez.");
        //kitap zaten 'Ödünçte' (Borrowed) durumundaysa, biri onu tekrar ödünç almaya çalıştığında
        // sistem hata veriyor ve duruma izin vermiyor. Böylece if-else karmaşasından kurtuluyoruz.
    }

    @Override
    public void returnBook(Book book) {
        System.out.println("Kitap başarıyla iade edildi. Durum 'Available' (Mevcut) olarak güncelleniyor.");
        book.setState(new AvailableState());
    }
}