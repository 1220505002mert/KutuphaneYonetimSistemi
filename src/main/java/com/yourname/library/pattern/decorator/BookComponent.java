package com.yourname.library.pattern.decorator;

public interface BookComponent {
    //kitap detaylarını gösterirken Decorator desenini kullandık.
    // Temel bileşenimiz sadece kitabın açıklamasını döndüren bu metottur."
    String getDescription();
}