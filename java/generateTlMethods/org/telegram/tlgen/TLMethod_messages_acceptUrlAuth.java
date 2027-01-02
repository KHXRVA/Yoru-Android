// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_acceptUrlAuth extends TLMethod<TLGen_UrlAuthResult> {
    public static final int constructor = 0x18dd4e92;

    public int flags;
    public boolean write_allowed;
    public boolean share_phone_number;
    public TLGen_InputPeer peer;
    public int msg_id;
    public int button_id;
    public String url;
    public String match_code;
    public TLGen_InputTonConnectOauthSession tonconnect_session;

    @Override
    public String getName() {
        return "messages.acceptUrlAuth";
    }

    @Override
    public TLGen_UrlAuthResult deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_UrlAuthResult.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, write_allowed);
        flags = setFlag(flags, FLAG_3, share_phone_number);
        flags = setFlag(flags, FLAG_2, url != null);
        flags = setFlag(flags, FLAG_4, match_code != null);
        flags = setFlag(flags, FLAG_5, tonconnect_session != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_1)) {
            peer.serializeToStream(stream);
            stream.writeInt32(msg_id);
            stream.writeInt32(button_id);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(url);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeString(match_code);
        }
        if (hasFlag(flags, FLAG_5)) {
            tonconnect_session.serializeToStream(stream);
        }
    }
}
