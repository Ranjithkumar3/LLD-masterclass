package designpatterns.factorypattern.factory.receiptprinter;

public class ReceiptService {
    private final AbstractReceitFactory receitFactory;

    public ReceiptService(AbstractReceitFactory receitFactory) {
        this.receitFactory = receitFactory;
    }

    public void returnReceipt(String format) {
        Receit receit = receitFactory.getReceiptFormat(format);
        receit.formatAndCreateReceipt();
    }
}
