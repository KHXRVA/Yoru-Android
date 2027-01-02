// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_CodeSettings extends TLObject {
    public static final int constructor = 0xf1313709;

    public int flags;
    public boolean allow_flashcall;
    public boolean current_number;
    public boolean allow_app_hash;
    public boolean allow_missed_call;
    public boolean allow_firebase;
    public boolean unknown_number;
    public ArrayList<byte[]> logout_tokens = new ArrayList<>();
    public String token;
    public boolean app_sandbox;
    public TLGen_InputSimStatus sim_status;

    public static TLGen_CodeSettings TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_CodeSettings result = TLGen_CodeSettings.constructor != constructor ? null : new TLGen_CodeSettings();
        return TLdeserialize("codeSettings", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "codeSettings";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        allow_flashcall = hasFlag(flags, FLAG_0);
        current_number = hasFlag(flags, FLAG_1);
        allow_app_hash = hasFlag(flags, FLAG_4);
        allow_missed_call = hasFlag(flags, FLAG_5);
        allow_firebase = hasFlag(flags, FLAG_7);
        unknown_number = hasFlag(flags, FLAG_9);
        if (hasFlag(flags, FLAG_6)) {
            logout_tokens = Vector.deserializeByteArray(stream, exception);
        }
        if (hasFlag(flags, FLAG_8)) {
            token = stream.readString(exception);
            app_sandbox = stream.readBool(exception);
        }
        if (hasFlag(flags, FLAG_10)) {
            sim_status = TLGen_InputSimStatus.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, allow_flashcall);
        flags = setFlag(flags, FLAG_1, current_number);
        flags = setFlag(flags, FLAG_4, allow_app_hash);
        flags = setFlag(flags, FLAG_5, allow_missed_call);
        flags = setFlag(flags, FLAG_7, allow_firebase);
        flags = setFlag(flags, FLAG_9, unknown_number);
        flags = setFlag(flags, FLAG_10, sim_status != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_6)) {
            Vector.serializeByteArray(stream, logout_tokens);
        }
        if (hasFlag(flags, FLAG_8)) {
            stream.writeString(token);
            stream.writeBool(app_sandbox);
        }
        if (hasFlag(flags, FLAG_10)) {
            sim_status.serializeToStream(stream);
        }
    }
}
