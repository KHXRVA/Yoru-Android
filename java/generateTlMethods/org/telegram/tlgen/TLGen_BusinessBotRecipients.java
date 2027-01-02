// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_BusinessBotRecipients extends TLObject {
    public static final int constructor = 0xb88cf373;

    public int flags;
    public boolean existing_chats;
    public boolean new_chats;
    public boolean contacts;
    public boolean non_contacts;
    public boolean exclude_selected;
    public ArrayList<Long> users = new ArrayList<>();
    public ArrayList<Long> exclude_users = new ArrayList<>();

    public static TLGen_BusinessBotRecipients TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_BusinessBotRecipients result = TLGen_BusinessBotRecipients.constructor != constructor ? null : new TLGen_BusinessBotRecipients();
        return TLdeserialize("businessBotRecipients", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "businessBotRecipients";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        existing_chats = hasFlag(flags, FLAG_0);
        new_chats = hasFlag(flags, FLAG_1);
        contacts = hasFlag(flags, FLAG_2);
        non_contacts = hasFlag(flags, FLAG_3);
        exclude_selected = hasFlag(flags, FLAG_5);
        if (hasFlag(flags, FLAG_4)) {
            users = Vector.deserializeLong(stream, exception);
        }
        if (hasFlag(flags, FLAG_6)) {
            exclude_users = Vector.deserializeLong(stream, exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, existing_chats);
        flags = setFlag(flags, FLAG_1, new_chats);
        flags = setFlag(flags, FLAG_2, contacts);
        flags = setFlag(flags, FLAG_3, non_contacts);
        flags = setFlag(flags, FLAG_5, exclude_selected);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_4)) {
            Vector.serializeLong(stream, users);
        }
        if (hasFlag(flags, FLAG_6)) {
            Vector.serializeLong(stream, exclude_users);
        }
    }
}
