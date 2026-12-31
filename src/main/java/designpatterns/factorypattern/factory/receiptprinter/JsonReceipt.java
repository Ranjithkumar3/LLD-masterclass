package designpatterns.factorypattern.factory.receiptprinter;

public class JsonReceipt implements Receit {
    @Override
    public void formatAndCreateReceipt() {
        System.out.println("JSON Receipt");
    }
}
