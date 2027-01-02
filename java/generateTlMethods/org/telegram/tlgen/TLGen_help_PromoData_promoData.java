// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public class TLGen_help_PromoData_promoData extends TLGen_help_PromoData {
    public static final int constructor = 0x8a4d87a;

    public int flags;
    public boolean proxy;
    public int expires;
    public TLGen_Peer peer;
    public String psa_type;
    public String psa_message;
    public ArrayList<String> pending_suggestions = new ArrayList<>();
    public ArrayList<String> dismissed_suggestions = new ArrayList<>();
    public TLGen_PendingSuggestion custom_pending_suggestion;
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    @Override
    public String getName() {
        return "help.promoData";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        proxy = hasFlag(flags, FLAG_0);
        expires = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_3)) {
            peer = TLGen_Peer.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            psa_type = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            psa_message = stream.readString(exception);
        }
        pending_suggestions = Vector.deserializeString(stream, exception);
        dismissed_suggestions = Vector.deserializeString(stream, exception);
        if (hasFlag(flags, FLAG_4)) {
            custom_pending_suggestion = TLGen_PendingSuggestion.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, proxy);
        stream.writeInt32(flags);
        stream.writeInt32(expires);
        if (hasFlag(flags, FLAG_3)) {
            peer.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(psa_type);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeString(psa_message);
        }
        Vector.serializeString(stream, pending_suggestions);
        Vector.serializeString(stream, dismissed_suggestions);
        if (hasFlag(flags, FLAG_4)) {
            custom_pending_suggestion.serializeToStream(stream);
        }
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
