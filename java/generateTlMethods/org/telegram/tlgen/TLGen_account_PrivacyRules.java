// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_account_PrivacyRules extends TLObject {
    public static final int constructor = 0x50a04e45;

    public ArrayList<TLGen_PrivacyRule> rules = new ArrayList<>();
    public ArrayList<TLGen_Chat> chats = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_account_PrivacyRules TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_account_PrivacyRules result = TLGen_account_PrivacyRules.constructor != constructor ? null : new TLGen_account_PrivacyRules();
        return TLdeserialize("account.privacyRules", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "account.privacyRules";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        rules = Vector.deserialize(stream, TLGen_PrivacyRule::TLdeserialize, exception);
        chats = Vector.deserialize(stream, TLGen_Chat::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, rules);
        Vector.serialize(stream, chats);
        Vector.serialize(stream, users);
    }
}
