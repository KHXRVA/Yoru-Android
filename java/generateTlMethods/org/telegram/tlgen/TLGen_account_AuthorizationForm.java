// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_account_AuthorizationForm extends TLObject {
    public static final int constructor = 0xad2e1cd8;

    private int flags;
    public ArrayList<TLGen_SecureRequiredType> required_types = new ArrayList<>();
    public ArrayList<TLGen_SecureValue> values = new ArrayList<>();
    public ArrayList<TLGen_SecureValueError> errors = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();
    public String privacy_policy_url;

    public static TLGen_account_AuthorizationForm TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_account_AuthorizationForm result = TLGen_account_AuthorizationForm.constructor != constructor ? null : new TLGen_account_AuthorizationForm();
        return TLdeserialize("account.authorizationForm", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "account.authorizationForm";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        required_types = Vector.deserialize(stream, TLGen_SecureRequiredType::TLdeserialize, exception);
        values = Vector.deserialize(stream, TLGen_SecureValue::TLdeserialize, exception);
        errors = Vector.deserialize(stream, TLGen_SecureValueError::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
        if (hasFlag(flags, FLAG_0)) {
            privacy_policy_url = stream.readString(exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        Vector.serialize(stream, required_types);
        Vector.serialize(stream, values);
        Vector.serialize(stream, errors);
        Vector.serialize(stream, users);
        if (hasFlag(flags, FLAG_0)) {
            stream.writeString(privacy_policy_url);
        }
    }
}
