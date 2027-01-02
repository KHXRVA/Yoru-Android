// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_help_TermsOfService extends TLObject {
    public static final int constructor = 0x780a0310;

    private int flags;
    public boolean popup;
    public TLGen_DataJSON id;
    public String text;
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
    public int min_age_confirm;

    public static TLGen_help_TermsOfService TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_help_TermsOfService result = TLGen_help_TermsOfService.constructor != constructor ? null : new TLGen_help_TermsOfService();
        return TLdeserialize("help.termsOfService", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "help.termsOfService";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        popup = hasFlag(flags, FLAG_0);
        id = TLGen_DataJSON.TLdeserialize(stream, stream.readInt32(exception), exception);
        text = stream.readString(exception);
        entities = Vector.deserialize(stream, TLRPC.MessageEntity::TLdeserialize, exception);
        if (hasFlag(flags, FLAG_1)) {
            min_age_confirm = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, popup);
        stream.writeInt32(flags);
        id.serializeToStream(stream);
        stream.writeString(text);
        Vector.serialize(stream, entities);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(min_age_confirm);
        }
    }
}
