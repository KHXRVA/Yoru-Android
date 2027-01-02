// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_BotApp extends TLObject {
    public long id;
    public long access_hash;
    public String short_name;
    public String title;

    public static TLGen_BotApp TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("BotApp", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_BotApp fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_BotApp_botApp.constructor:
                return new TLGen_BotApp_botApp();
            case TLGen_BotApp_botAppNotModified.constructor:
                return new TLGen_BotApp_botAppNotModified();
        }
        return null;
    }
}
