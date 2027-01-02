// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_help_getPeerProfileColors extends TLMethod<TLGen_help_PeerColors> {
    public static final int constructor = 0xabcfa9fd;

    public int hash;

    @Override
    public String getName() {
        return "help.getPeerProfileColors";
    }

    @Override
    public TLGen_help_PeerColors deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_help_PeerColors.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(hash);
    }
}
