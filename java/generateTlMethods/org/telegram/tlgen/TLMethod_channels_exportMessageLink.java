// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_channels_exportMessageLink extends TLMethod<TLGen_ExportedMessageLink> {
    public static final int constructor = 0xe63fadeb;

    private int flags;
    public boolean grouped;
    public boolean thread;
    public TLGen_InputChannel channel;
    public int id;

    @Override
    public String getName() {
        return "channels.exportMessageLink";
    }

    @Override
    public TLGen_ExportedMessageLink deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_ExportedMessageLink.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, grouped);
        flags = setFlag(flags, FLAG_1, thread);
        stream.writeInt32(flags);
        channel.serializeToStream(stream);
        stream.writeInt32(id);
    }
}
