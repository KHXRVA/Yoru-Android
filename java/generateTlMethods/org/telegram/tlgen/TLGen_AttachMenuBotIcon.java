// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_AttachMenuBotIcon extends TLObject {
    public static final int constructor = 0xb2a7386b;

    private int flags;
    public String name;
    public TLRPC.Document icon;
    public ArrayList<TLGen_AttachMenuBotIconColor> colors = new ArrayList<>();

    public static TLGen_AttachMenuBotIcon TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_AttachMenuBotIcon result = TLGen_AttachMenuBotIcon.constructor != constructor ? null : new TLGen_AttachMenuBotIcon();
        return TLdeserialize("attachMenuBotIcon", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "attachMenuBotIcon";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        name = stream.readString(exception);
        icon = TLRPC.Document.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_0)) {
            colors = Vector.deserialize(stream, TLGen_AttachMenuBotIconColor::TLdeserialize, exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        stream.writeString(name);
        icon.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            Vector.serialize(stream, colors);
        }
    }
}
