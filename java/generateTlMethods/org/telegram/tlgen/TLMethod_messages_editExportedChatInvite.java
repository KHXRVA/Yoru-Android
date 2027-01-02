// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_messages_editExportedChatInvite extends TLMethod<TLGen_messages_ExportedChatInvite> {
    public static final int constructor = 0xbdca2f75;

    public int flags;
    public boolean revoked;
    public TLGen_InputPeer peer;
    public String link;
    public int expire_date;
    public int usage_limit;
    public boolean request_needed;
    public String title;

    @Override
    public String getName() {
        return "messages.editExportedChatInvite";
    }

    @Override
    public TLGen_messages_ExportedChatInvite deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_messages_ExportedChatInvite.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_2, revoked);
        flags = setFlag(flags, FLAG_4, title != null);
        stream.writeInt32(flags);
        peer.serializeToStream(stream);
        stream.writeString(link);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeInt32(expire_date);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(usage_limit);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeBool(request_needed);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeString(title);
        }
    }
}
