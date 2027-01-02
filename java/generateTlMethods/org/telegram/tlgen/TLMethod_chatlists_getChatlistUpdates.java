// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_chatlists_getChatlistUpdates extends TLMethod<TLGen_chatlists_ChatlistUpdates> {
    public static final int constructor = 0x89419521;

    public TLGen_InputChatlist chatlist;

    @Override
    public String getName() {
        return "chatlists.getChatlistUpdates";
    }

    @Override
    public TLGen_chatlists_ChatlistUpdates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_chatlists_ChatlistUpdates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        chatlist.serializeToStream(stream);
    }
}
