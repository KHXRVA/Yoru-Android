// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_chatlists;

import java.util.ArrayList;

public final class TLMethod_chatlists_editExportedInvite extends TLMethod<TL_chatlists.TL_exportedChatlistInvite> {
    public static final int constructor = 0x653db63d;

    public int flags;
    public TLGen_InputChatlist chatlist;
    public String slug;
    public String title;
    public ArrayList<TLGen_InputPeer> peers = new ArrayList<>();
    public boolean revoked;

    @Override
    public String getName() {
        return "chatlists.editExportedInvite";
    }

    @Override
    public TL_chatlists.TL_exportedChatlistInvite deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TL_chatlists.TL_exportedChatlistInvite.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, title != null);
        flags = setFlag(flags, FLAG_0, revoked);
        stream.writeInt32(flags);
        chatlist.serializeToStream(stream);
        stream.writeString(slug);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(title);
        }
        if (hasFlag(flags, FLAG_2)) {
            Vector.serialize(stream, peers);
        }
    }
}
