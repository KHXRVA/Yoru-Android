// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public final class TLGen_Folder extends TLObject {
    public static final int constructor = 0xff544e65;

    private int flags;
    public boolean autofill_new_broadcasts;
    public boolean autofill_public_groups;
    public boolean autofill_new_correspondents;
    public int id;
    public String title;
    public TLRPC.ChatPhoto photo;

    public static TLGen_Folder TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_Folder result = TLGen_Folder.constructor != constructor ? null : new TLGen_Folder();
        return TLdeserialize("folder", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "folder";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        autofill_new_broadcasts = hasFlag(flags, FLAG_0);
        autofill_public_groups = hasFlag(flags, FLAG_1);
        autofill_new_correspondents = hasFlag(flags, FLAG_2);
        id = stream.readInt32(exception);
        title = stream.readString(exception);
        if (hasFlag(flags, FLAG_3)) {
            photo = TLRPC.ChatPhoto.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, autofill_new_broadcasts);
        flags = setFlag(flags, FLAG_1, autofill_public_groups);
        flags = setFlag(flags, FLAG_2, autofill_new_correspondents);
        stream.writeInt32(flags);
        stream.writeInt32(id);
        stream.writeString(title);
        if (hasFlag(flags, FLAG_3)) {
            photo.serializeToStream(stream);
        }
    }
}
