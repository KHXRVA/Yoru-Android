// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_getNotifyExceptions extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x53577479;

    private int flags;
    public boolean compare_sound;
    public boolean compare_stories;
    public TLGen_InputNotifyPeer peer;

    @Override
    public String getName() {
        return "account.getNotifyExceptions";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, compare_sound);
        flags = setFlag(flags, FLAG_2, compare_stories);
        flags = setFlag(flags, FLAG_0, peer != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            peer.serializeToStream(stream);
        }
    }
}
