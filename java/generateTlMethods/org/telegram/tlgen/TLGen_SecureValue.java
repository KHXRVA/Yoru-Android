// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_SecureValue extends TLObject {
    public static final int constructor = 0x187fa0ca;

    private int flags;
    public TLGen_SecureValueType type;
    public TLGen_SecureData data;
    public TLGen_SecureFile front_side;
    public TLGen_SecureFile reverse_side;
    public TLGen_SecureFile selfie;
    public ArrayList<TLGen_SecureFile> translation = new ArrayList<>();
    public ArrayList<TLGen_SecureFile> files = new ArrayList<>();
    public TLGen_SecurePlainData plain_data;
    public byte[] hash;

    public static TLGen_SecureValue TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_SecureValue result = TLGen_SecureValue.constructor != constructor ? null : new TLGen_SecureValue();
        return TLdeserialize("secureValue", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "secureValue";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        type = TLGen_SecureValueType.TLdeserialize(stream, stream.readInt32(exception), exception);
        if (hasFlag(flags, FLAG_0)) {
            data = TLGen_SecureData.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            front_side = TLGen_SecureFile.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            reverse_side = TLGen_SecureFile.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            selfie = TLGen_SecureFile.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_6)) {
            translation = Vector.deserialize(stream, TLGen_SecureFile::TLdeserialize, exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            files = Vector.deserialize(stream, TLGen_SecureFile::TLdeserialize, exception);
        }
        if (hasFlag(flags, FLAG_5)) {
            plain_data = TLGen_SecurePlainData.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        hash = stream.readByteArray(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(flags);
        type.serializeToStream(stream);
        if (hasFlag(flags, FLAG_0)) {
            data.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_1)) {
            front_side.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_2)) {
            reverse_side.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_3)) {
            selfie.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_6)) {
            Vector.serialize(stream, translation);
        }
        if (hasFlag(flags, FLAG_4)) {
            Vector.serialize(stream, files);
        }
        if (hasFlag(flags, FLAG_5)) {
            plain_data.serializeToStream(stream);
        }
        stream.writeByteArray(hash);
    }
}
