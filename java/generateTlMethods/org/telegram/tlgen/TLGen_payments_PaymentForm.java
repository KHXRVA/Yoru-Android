// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

import java.util.ArrayList;

public abstract class TLGen_payments_PaymentForm extends TLObject {
    public boolean can_save_credentials;
    public boolean password_missing;
    public long form_id;
    public long bot_id;
    public String title;
    public String description;
    public TLGen_WebDocument photo;
    public TLGen_Invoice invoice;
    public long provider_id;
    public String url;
    public String native_provider;
    public TLGen_DataJSON native_params;
    public ArrayList<TLGen_PaymentFormMethod> additional_methods = new ArrayList<>();
    public TLGen_PaymentRequestedInfo saved_info;
    public ArrayList<TLGen_PaymentSavedCredentials> saved_credentials = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_payments_PaymentForm TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("payments.PaymentForm", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_payments_PaymentForm fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_payments_PaymentForm_paymentForm.constructor:
                return new TLGen_payments_PaymentForm_paymentForm();
            case TLGen_payments_PaymentForm_paymentFormStarGift.constructor:
                return new TLGen_payments_PaymentForm_paymentFormStarGift();
            case TLGen_payments_PaymentForm_paymentFormStars.constructor:
                return new TLGen_payments_PaymentForm_paymentFormStars();
        }
        return null;
    }
}
