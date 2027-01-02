// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_Update_updateNotifySettings extends TLGen_Update {
    public static final int constructor = 0xbec268ef;

    public TLGen_NotifyPeer peer;
    public TLGen_PeerNotifySettings notify_settings;

    @Override
    public String getName() {
        return "updateNotifySettings";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        peer = TLGen_NotifyPeer.TLdeserialize(stream, stream.readInt32(exception), exception);
        notify_settings = TLGen_PeerNotifySettings.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        peer.serializeToStream(stream);
        notify_settings.serializeToStream(stream);
    }
}
