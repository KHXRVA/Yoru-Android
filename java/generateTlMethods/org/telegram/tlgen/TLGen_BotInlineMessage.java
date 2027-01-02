// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

import java.util.ArrayList;

public abstract class TLGen_BotInlineMessage extends TLObject {
    public TLGen_GeoPoint geo;
    public String title;
    public String address;
    public String provider;
    public String venue_id;
    public String venue_type;
    public TLRPC.ReplyMarkup reply_markup;
    public String message;
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
    public String phone_number;
    public String first_name;
    public String last_name;
    public String vcard;
    public boolean no_webpage;
    public boolean invert_media;
    public int period;
    public int heading;
    public int proximity_notification_radius;
    public TLGen_RichMessage rich_message;

    public static TLGen_BotInlineMessage TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("BotInlineMessage", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_BotInlineMessage fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_BotInlineMessage_botInlineMessageMediaAuto.constructor:
                return new TLGen_BotInlineMessage_botInlineMessageMediaAuto();
            case TLRPC.TL_botInlineMessageMediaAuto_layer74.constructor:
                return new TLRPC.TL_botInlineMessageMediaAuto_layer74();
            case TLGen_BotInlineMessage_botInlineMessageMediaContact.constructor:
                return new TLGen_BotInlineMessage_botInlineMessageMediaContact();
            case TLRPC.TL_botInlineMessageMediaContact_layer81.constructor:
                return new TLRPC.TL_botInlineMessageMediaContact_layer81();
            case TLGen_BotInlineMessage_botInlineMessageMediaGeo.constructor:
                return new TLGen_BotInlineMessage_botInlineMessageMediaGeo();
            case TLGen_BotInlineMessage_botInlineMessageMediaGeo_layer119.constructor:
                return new TLGen_BotInlineMessage_botInlineMessageMediaGeo_layer119();
            case TLGen_BotInlineMessage_botInlineMessageMediaGeo_layer71.constructor:
                return new TLGen_BotInlineMessage_botInlineMessageMediaGeo_layer71();
            case TLGen_BotInlineMessage_botInlineMessageMediaInvoice.constructor:
                return new TLGen_BotInlineMessage_botInlineMessageMediaInvoice();
            case TLGen_BotInlineMessage_botInlineMessageMediaVenue.constructor:
                return new TLGen_BotInlineMessage_botInlineMessageMediaVenue();
            case TLRPC.TL_botInlineMessageMediaVenue_layer77.constructor:
                return new TLRPC.TL_botInlineMessageMediaVenue_layer77();
            case TLGen_BotInlineMessage_botInlineMessageMediaWebPage.constructor:
                return new TLGen_BotInlineMessage_botInlineMessageMediaWebPage();
            case TLGen_BotInlineMessage_botInlineMessageRichMessage.constructor:
                return new TLGen_BotInlineMessage_botInlineMessageRichMessage();
            case TLGen_BotInlineMessage_botInlineMessageText.constructor:
                return new TLGen_BotInlineMessage_botInlineMessageText();
            case TLGen_BotInlineMessage_botInlineMessageWidget.constructor:
                return new TLGen_BotInlineMessage_botInlineMessageWidget();
        }
        return null;
    }
}
