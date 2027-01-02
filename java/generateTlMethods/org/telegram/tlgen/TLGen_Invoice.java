// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

import java.util.ArrayList;

public abstract class TLGen_Invoice extends TLObject {
    public int flags;
    public boolean test;
    public boolean name_requested;
    public boolean phone_requested;
    public boolean email_requested;
    public boolean shipping_address_requested;
    public boolean flexible;
    public boolean phone_to_provider;
    public boolean email_to_provider;
    public boolean recurring;
    public String currency;
    public ArrayList<TLGen_LabeledPrice> prices = new ArrayList<>();
    public long max_tip_amount;
    public ArrayList<Long> suggested_tip_amounts = new ArrayList<>();
    public String terms_url;
    public int subscription_period;

    public static TLGen_Invoice TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("Invoice", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_Invoice fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_Invoice_invoice.constructor:
                return new TLGen_Invoice_invoice();
            case TLGen_Invoice_invoice_layer192.constructor:
                return new TLGen_Invoice_invoice_layer192();
            case TLRPC.TL_invoice_layer163.constructor:
                return new TLRPC.TL_invoice_layer163();
        }
        return null;
    }
}
