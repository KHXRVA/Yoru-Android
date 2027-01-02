// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public class TLGen_help_AppUpdate_appUpdate extends TLGen_help_AppUpdate {
    public static final int constructor = 0xccbbce30;

    public int flags;
    public boolean can_not_skip;
    public int id;
    public String version;
    public String text;
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
    public TLRPC.Document document;
    public String url;
    public TLRPC.Document sticker;

    @Override
    public String getName() {
        return "help.appUpdate";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        can_not_skip = hasFlag(flags, FLAG_0);
        id = stream.readInt32(exception);
        version = stream.readString(exception);
        text = stream.readString(exception);
        entities = Vector.deserialize(stream, TLRPC.MessageEntity::TLdeserialize, exception);
        if (hasFlag(flags, FLAG_1)) {
            document = TLRPC.Document.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            url = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            sticker = TLRPC.Document.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, can_not_skip);
        stream.writeInt32(flags);
        stream.writeInt32(id);
        stream.writeString(version);
        stream.writeString(text);
        Vector.serialize(stream, entities);
        if (hasFlag(flags, FLAG_1)) {
            document.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(url);
        }
        if (hasFlag(flags, FLAG_3)) {
            sticker.serializeToStream(stream);
        }
    }
}
