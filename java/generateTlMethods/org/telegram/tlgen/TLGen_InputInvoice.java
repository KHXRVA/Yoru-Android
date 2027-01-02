// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_InputInvoice extends TLObject {
    public static TLGen_InputInvoice TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputInvoice", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputInvoice fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputInvoice_inputInvoiceChatInviteSubscription.constructor:
                return new TLGen_InputInvoice_inputInvoiceChatInviteSubscription();
            case TLGen_InputInvoice_inputInvoiceMessage.constructor:
                return new TLGen_InputInvoice_inputInvoiceMessage();
            case TLGen_InputInvoice_inputInvoicePremiumAuthCode.constructor:
                return new TLGen_InputInvoice_inputInvoicePremiumAuthCode();
            case TLGen_InputInvoice_inputInvoicePremiumGiftCode.constructor:
                return new TLGen_InputInvoice_inputInvoicePremiumGiftCode();
            case TLGen_InputInvoice_inputInvoicePremiumGiftStars.constructor:
                return new TLGen_InputInvoice_inputInvoicePremiumGiftStars();
            case TLGen_InputInvoice_inputInvoiceSlug.constructor:
                return new TLGen_InputInvoice_inputInvoiceSlug();
            case TLGen_InputInvoice_inputInvoiceStarGift.constructor:
                return new TLGen_InputInvoice_inputInvoiceStarGift();
            case TLGen_InputInvoice_inputInvoiceStarGiftAuctionBid.constructor:
                return new TLGen_InputInvoice_inputInvoiceStarGiftAuctionBid();
            case TLGen_InputInvoice_inputInvoiceStarGiftDropOriginalDetails.constructor:
                return new TLGen_InputInvoice_inputInvoiceStarGiftDropOriginalDetails();
            case TLGen_InputInvoice_inputInvoiceStarGiftPrepaidUpgrade.constructor:
                return new TLGen_InputInvoice_inputInvoiceStarGiftPrepaidUpgrade();
            case TLGen_InputInvoice_inputInvoiceStarGiftResale.constructor:
                return new TLGen_InputInvoice_inputInvoiceStarGiftResale();
            case TLGen_InputInvoice_inputInvoiceStarGiftTransfer.constructor:
                return new TLGen_InputInvoice_inputInvoiceStarGiftTransfer();
            case TLGen_InputInvoice_inputInvoiceStarGiftUpgrade.constructor:
                return new TLGen_InputInvoice_inputInvoiceStarGiftUpgrade();
            case TLGen_InputInvoice_inputInvoiceStars.constructor:
                return new TLGen_InputInvoice_inputInvoiceStars();
        }
        return null;
    }
}
