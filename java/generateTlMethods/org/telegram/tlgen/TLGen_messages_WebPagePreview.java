// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_WebPagePreview extends TLObject {
    public static final int constructor = 0x8c9a88ac;

    public TLRPC.MessageMedia media;
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_messages_WebPagePreview TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_messages_WebPagePreview result = TLGen_messages_WebPagePreview.constructor != constructor ? null : new TLGen_messages_WebPagePreview();
        return TLdeserialize("messages.webPagePreview", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.webPagePreview";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        media = TLRPC.MessageMedia.TLdeserialize(stream, stream.readInt32(exception), exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        media.serializeToStream(stream);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
