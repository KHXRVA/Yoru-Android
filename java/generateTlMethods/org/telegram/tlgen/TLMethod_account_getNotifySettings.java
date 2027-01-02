// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_account_getNotifySettings extends TLMethod<TLGen_PeerNotifySettings> {
    public static final int constructor = 0x12b3ad31;

    public TLGen_InputNotifyPeer peer;

    @Override
    public String getName() {
        return "account.getNotifySettings";
    }

    @Override
    public TLGen_PeerNotifySettings deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_PeerNotifySettings.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
    }
}
