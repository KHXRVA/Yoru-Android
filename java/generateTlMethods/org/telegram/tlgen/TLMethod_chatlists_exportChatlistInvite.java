// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_chatlists_exportChatlistInvite extends TLMethod<TLGen_chatlists_ExportedChatlistInvite> {
    public static final int constructor = 0x8472478e;

    public TLGen_InputChatlist chatlist;
    public String title;
    public ArrayList<TLGen_InputPeer> peers = new ArrayList<>();

    @Override
    public String getName() {
        return "chatlists.exportChatlistInvite";
    }

    @Override
    public TLGen_chatlists_ExportedChatlistInvite deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_chatlists_ExportedChatlistInvite.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        chatlist.serializeToStream(stream);
        stream.writeString(title);
        Vector.serialize(stream, peers);
    }
}
