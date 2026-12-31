package designpatterns.factorypattern.factory.receiptprinter;

public interface AbstractReceitFactory {
    Receit getReceiptFormat(String format);
}
