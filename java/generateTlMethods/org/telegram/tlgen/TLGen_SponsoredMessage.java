// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_SponsoredMessage extends TLObject {
    public static final int constructor = 0x7dbf8673;

    private int flags;
    public boolean recommended;
    public boolean can_report;
    public byte[] random_id;
    public String url;
    public String title;
    public String message;
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
    public TLRPC.Photo photo;
    public TLRPC.MessageMedia media;
    public TLRPC.PeerColor color;
    public String button_text;
    public String sponsor_info;
    public String additional_info;
    public int min_display_duration;
    public int max_display_duration;

    public static TLGen_SponsoredMessage TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_SponsoredMessage result = TLGen_SponsoredMessage.constructor != constructor ? null : new TLGen_SponsoredMessage();
        return TLdeserialize("sponsoredMessage", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "sponsoredMessage";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        recommended = hasFlag(flags, FLAG_5);
        can_report = hasFlag(flags, FLAG_12);
        random_id = stream.readByteArray(exception);
        url = stream.readString(exception);
        title = stream.readString(exception);
        message = stream.readString(exception);
        if (hasFlag(flags, FLAG_1)) {
            entities = Vector.deserialize(stream, TLRPC.MessageEntity::TLdeserialize, exception);
        }
        if (hasFlag(flags, FLAG_6)) {
            photo = TLRPC.Photo.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_14)) {
            media = TLRPC.MessageMedia.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_13)) {
            color = TLRPC.PeerColor.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        button_text = stream.readString(exception);
        if (hasFlag(flags, FLAG_7)) {
            sponsor_info = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_8)) {
            additional_info = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_15)) {
            min_display_duration = stream.readInt32(exception);
            max_display_duration = stream.readInt32(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_5, recommended);
        flags = setFlag(flags, FLAG_12, can_report);
        stream.writeInt32(flags);
        stream.writeByteArray(random_id);
        stream.writeString(url);
        stream.writeString(title);
        stream.writeString(message);
        if (hasFlag(flags, FLAG_1)) {
            Vector.serialize(stream, entities);
        }
        if (hasFlag(flags, FLAG_6)) {
            photo.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_14)) {
            media.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_13)) {
            color.serializeToStream(stream);
        }
        stream.writeString(button_text);
        if (hasFlag(flags, FLAG_7)) {
            stream.writeString(sponsor_info);
        }
        if (hasFlag(flags, FLAG_8)) {
            stream.writeString(additional_info);
        }
        if (hasFlag(flags, FLAG_15)) {
            stream.writeInt32(min_display_duration);
            stream.writeInt32(max_display_duration);
        }
    }
}
