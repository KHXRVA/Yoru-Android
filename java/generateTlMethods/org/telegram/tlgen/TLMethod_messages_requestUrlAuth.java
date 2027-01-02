// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_requestUrlAuth extends TLMethod<TLGen_UrlAuthResult> {
    public static final int constructor = 0x894cc99c;

    public int flags;
    public TLGen_InputPeer peer;
    public int msg_id;
    public int button_id;
    public String url;
    public String in_app_origin;

    @Override
    public String getName() {
        return "messages.requestUrlAuth";
    }

    @Override
    public TLGen_UrlAuthResult deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_UrlAuthResult.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_2, url != null);
        flags = setFlag(flags, FLAG_3, in_app_origin != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_1)) {
            peer.serializeToStream(stream);
            stream.writeInt32(msg_id);
            stream.writeInt32(button_id);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(url);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeString(in_app_origin);
        }
    }
}
