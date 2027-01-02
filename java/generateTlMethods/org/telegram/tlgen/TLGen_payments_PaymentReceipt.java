// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

import java.util.ArrayList;

public abstract class TLGen_payments_PaymentReceipt extends TLObject {
    public int date;
    public long bot_id;
    public long provider_id;
    public String title;
    public String description;
    public TLGen_WebDocument photo;
    public TLGen_Invoice invoice;
    public TLGen_PaymentRequestedInfo info;
    public TLGen_ShippingOption shipping;
    public long tip_amount;
    public String currency;
    public long total_amount;
    public String credentials_title;
    public ArrayList<TLGen_User> users = new ArrayList<>();
    public String transaction_id;

    public static TLGen_payments_PaymentReceipt TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("payments.PaymentReceipt", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_payments_PaymentReceipt fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_payments_PaymentReceipt_paymentReceipt.constructor:
                return new TLGen_payments_PaymentReceipt_paymentReceipt();
            case TLGen_payments_PaymentReceipt_paymentReceiptStars.constructor:
                return new TLGen_payments_PaymentReceipt_paymentReceiptStars();
        }
        return null;
    }
}
