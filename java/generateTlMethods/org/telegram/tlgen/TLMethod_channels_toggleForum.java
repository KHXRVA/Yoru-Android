// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_channels_toggleForum extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0xa2952b54;

    public TLGen_InputChannel channel;
    public boolean enabled;
    public boolean tabs;
    public boolean sidebar;

    @Override
    public String getName() {
        return "channels.toggleForum";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        channel.serializeToStream(stream);
        stream.writeBool(enabled);
        stream.writeBool(tabs);
        stream.writeBool(sidebar);
    }
}
