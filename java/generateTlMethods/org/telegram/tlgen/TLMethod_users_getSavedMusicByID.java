// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLMethod_users_getSavedMusicByID extends TLMethod<TLGen_users_SavedMusic> {
    public static final int constructor = 0x7573a4e9;

    public TLGen_InputUser id;
    public ArrayList<TLGen_InputDocument> documents = new ArrayList<>();

    @Override
    public String getName() {
        return "users.getSavedMusicByID";
    }

    @Override
    public TLGen_users_SavedMusic deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_users_SavedMusic.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        id.serializeToStream(stream);
        Vector.serialize(stream, documents);
    }
}
