// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_AttachMenuBots extends TLObject {
    public static TLGen_AttachMenuBots TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("AttachMenuBots", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_AttachMenuBots fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_AttachMenuBots_attachMenuBots.constructor:
                return new TLGen_AttachMenuBots_attachMenuBots();
            case TLGen_AttachMenuBots_attachMenuBotsNotModified.constructor:
                return new TLGen_AttachMenuBots_attachMenuBotsNotModified();
        }
        return null;
    }
}
