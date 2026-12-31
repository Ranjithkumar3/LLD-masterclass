package designpatterns.factorypattern.factory.receiptprinter;

public class PlainTextReceipt implements Receit {
    @Override
    public void formatAndCreateReceipt() {
        System.out.println("Plain text receipt");
    }
}
