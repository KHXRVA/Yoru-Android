// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public class TLGen_MessageAction_messageActionBotAllowed extends TLGen_MessageAction {
    public static final int constructor = 0xc516d679;

    public boolean attach_menu;
    public boolean from_request;
    public String domain;
    public TLGen_BotApp app;

    @Override
    public String getName() {
        return "messageActionBotAllowed";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        attach_menu = hasFlag(flags, FLAG_1);
        from_request = hasFlag(flags, FLAG_3);
        if (hasFlag(flags, FLAG_0)) {
            domain = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            app = TLGen_BotApp.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, attach_menu);
        flags = setFlag(flags, FLAG_3, from_request);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(domain);
        }
        if (hasFlag(flags, FLAG_2)) {
            app.serializeToStream(stream);
        }
    }
}
