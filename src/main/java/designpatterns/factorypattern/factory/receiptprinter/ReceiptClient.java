package designpatterns.factorypattern.factory.receiptprinter;

public class ReceiptClient {
    public static void main(String[] args) {
        String format = "sdkj";
        ReceiptService receiptService = new ReceiptService(new ReceitFactory());
        receiptService.returnReceipt(format);
    }
}
