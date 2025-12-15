package com.yourname.library.pattern.decorator;

public abstract class BookDecorator implements BookComponent {
    protected BookComponent decoratedBook;
    //Bu soyut sınıf (abstract class), elimizdeki kitap nesnesini sarmalıyor (wrap ediyor).
    // Kendisi de bir BookComponent olduğu için zincirleme işlem yapabiliyoruz.

    public BookDecorator(BookComponent decoratedBook) {
        this.decoratedBook = decoratedBook;
    }

    @Override
    public String getDescription() {
        return decoratedBook.getDescription();
    }
}