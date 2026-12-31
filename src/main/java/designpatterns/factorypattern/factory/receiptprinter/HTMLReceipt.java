package designpatterns.factorypattern.factory.receiptprinter;

public class HTMLReceipt implements Receit {
    @Override
    public void formatAndCreateReceipt() {
        System.out.println("HTML Receipt");
    }
}
