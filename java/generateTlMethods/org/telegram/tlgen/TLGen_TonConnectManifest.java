// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_TonConnectManifest extends TLObject {
    public static final int constructor = 0x12229264;

    private int flags;
    public String url;
    public String name;
    public TLGen_WebDocument icon;

    public static TLGen_TonConnectManifest TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_TonConnectManifest result = TLGen_TonConnectManifest.constructor != constructor ? null : new TLGen_TonConnectManifest();
        return TLdeserialize("tonConnectManifest", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "tonConnectManifest";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        url = stream.readString(exception);
        name = stream.readString(exception);
        if (hasFlag(flags, FLAG_0)) {
            icon = TLGen_WebDocument.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, icon != null);
        stream.writeInt32(flags);
        stream.writeString(url);
        stream.writeString(name);
        if (hasFlag(flags, FLAG_0)) {
            icon.serializeToStream(stream);
        }
    }
}
