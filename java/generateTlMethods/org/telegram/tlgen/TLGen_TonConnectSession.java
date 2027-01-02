// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_TonConnectSession extends TLObject {
    public static final int constructor = 0x126556c6;

    private int flags;
    public boolean pending;
    public boolean closing;
    public boolean closed;
    public long id;
    public String dapp_client_id;
    public String client_id;
    public byte[] nonce;
    public TLGen_TonConnectManifest manifest;
    public Integer manifest_error;
    public int date;

    public static TLGen_TonConnectSession TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_TonConnectSession result = TLGen_TonConnectSession.constructor != constructor ? null : new TLGen_TonConnectSession();
        return TLdeserialize("tonConnectSession", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "tonConnectSession";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        pending = hasFlag(flags, FLAG_0);
        closing = hasFlag(flags, FLAG_1);
        closed = hasFlag(flags, FLAG_2);
        id = stream.readInt64(exception);
        dapp_client_id = stream.readString(exception);
        if (hasFlag(flags, FLAG_3)) {
            client_id = stream.readString(exception);
        }
        nonce = stream.readByteArray(exception);
        if (hasFlag(flags, FLAG_4)) {
            manifest = TLGen_TonConnectManifest.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_5)) {
            manifest_error = stream.readInt32(exception);
        }
        date = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, pending);
        flags = setFlag(flags, FLAG_1, closing);
        flags = setFlag(flags, FLAG_2, closed);
        flags = setFlag(flags, FLAG_3, client_id != null);
        flags = setFlag(flags, FLAG_4, manifest != null);
        flags = setFlag(flags, FLAG_5, manifest_error != null);
        stream.writeInt32(flags);
        stream.writeInt64(id);
        stream.writeString(dapp_client_id);
        if (hasFlag(flags, FLAG_3)) {
            stream.writeString(client_id);
        }
        stream.writeByteArray(nonce);
        if (hasFlag(flags, FLAG_4)) {
            manifest.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_5)) {
            stream.writeInt32(manifest_error);
        }
        stream.writeInt32(date);
    }
}
