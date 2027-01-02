// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;

import java.util.ArrayList;

public abstract class TLGen_BotInfo extends TLObject {
    public int flags;
    public boolean has_preview_medias;
    public long user_id;
    public String description;
    public TLRPC.Photo description_photo;
    public TLRPC.Document description_document;
    public ArrayList<TLGen_BotCommand> commands = new ArrayList<>();
    public TLGen_BotMenuButton menu_button;
    public String privacy_policy_url;
    public TL_bots.botAppSettings app_settings;
    public TL_bots.BotVerifierSettings verifier_settings;

    public static TLGen_BotInfo TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("BotInfo", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_BotInfo fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_BotInfo_botInfo.constructor:
                return new TLGen_BotInfo_botInfo();
            case TLGen_BotInfo_botInfo_layer195.constructor:
                return new TLGen_BotInfo_botInfo_layer195();
            case TLGen_BotInfo_botInfo_layer192.constructor:
                return new TLGen_BotInfo_botInfo_layer192();
            case TLGen_BotInfo_botInfo_layer185.constructor:
                return new TLGen_BotInfo_botInfo_layer185();
            case TL_bots.TL_botInfo_layer140.constructor:
                return new TL_bots.TL_botInfo_layer140();
            case TL_bots.TL_botInfo_layer139.constructor:
                return new TL_bots.TL_botInfo_layer139();
            case TL_bots.TL_botInfo_layer131.constructor:
                return new TL_bots.TL_botInfo_layer131();
            case TL_bots.TL_botInfoEmpty_layer48.constructor:
                return new TL_bots.TL_botInfoEmpty_layer48();
            case TL_bots.TL_botInfo_layer48.constructor:
                return new TL_bots.TL_botInfo_layer48();
        }
        return null;
    }
}
