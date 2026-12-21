package pl.commercelink.invoicing.api;

/**
 * The receipt an invoice is issued to: the sale was already registered by that receipt, so the invoice is a second
 * document for the same sale, not a second sale. {@code key} is the identifier the receipt was issued under (what a
 * receipts provider stores as the document's external id), {@code number} the number printed on it; either may be
 * missing. A provider that holds the receipt links the invoice to it; one that does not names the number on the
 * invoice.
 */
public record ReceiptReference(String key, String number) {

    public boolean hasKey() {
        return key != null && !key.isBlank();
    }

    public boolean hasNumber() {
        return number != null && !number.isBlank();
    }
}
