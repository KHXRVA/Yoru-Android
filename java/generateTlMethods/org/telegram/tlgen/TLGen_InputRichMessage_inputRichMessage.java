// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;

import java.util.ArrayList;

public final class TLGen_InputRichMessage_inputRichMessage extends TLGen_InputRichMessage {
    public static final int constructor = 0xe4c449fc;

    public int flags;
    public boolean rtl;
    public boolean noautolink;
    public ArrayList<TL_iv.PageBlock> blocks = new ArrayList<>();
    public ArrayList<TLGen_InputPhoto> photos = new ArrayList<>();
    public ArrayList<TLGen_InputDocument> documents = new ArrayList<>();
    public ArrayList<TLGen_InputUser> users = new ArrayList<>();

    @Override
    public String getName() {
        return "inputRichMessage";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        rtl = hasFlag(flags, FLAG_0);
        noautolink = hasFlag(flags, FLAG_1);
        blocks = Vector.deserialize(stream, TL_iv.PageBlock::TLdeserialize, exception);
        if (hasFlag(flags, FLAG_2)) {
            photos = Vector.deserialize(stream, TLGen_InputPhoto::TLdeserialize, exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            documents = Vector.deserialize(stream, TLGen_InputDocument::TLdeserialize, exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            users = Vector.deserialize(stream, TLGen_InputUser::TLdeserialize, exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, rtl);
        flags = setFlag(flags, FLAG_1, noautolink);
        stream.writeInt32(flags);
        Vector.serialize(stream, blocks);
        if (hasFlag(flags, FLAG_2)) {
            Vector.serialize(stream, photos);
        }
        if (hasFlag(flags, FLAG_3)) {
            Vector.serialize(stream, documents);
        }
        if (hasFlag(flags, FLAG_4)) {
            Vector.serialize(stream, users);
        }
    }
}
