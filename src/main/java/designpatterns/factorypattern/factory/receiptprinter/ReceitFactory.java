package designpatterns.factorypattern.factory.receiptprinter;

public class ReceitFactory implements AbstractReceitFactory {
    public Receit getReceiptFormat(String format) {
        if("PLAIN_TEXT".equalsIgnoreCase(format)) {
            return new PlainTextReceipt();
        } else if("JSON".equalsIgnoreCase(format)) {
            return new JsonReceipt();
        } else if("HTML".equalsIgnoreCase(format)) {
            return new HTMLReceipt();
        }

        throw new IllegalArgumentException("Unsupported format");
    }
}
