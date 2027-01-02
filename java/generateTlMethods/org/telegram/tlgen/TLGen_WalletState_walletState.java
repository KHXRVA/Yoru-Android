// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_WalletState_walletState extends TLGen_WalletState {
    public static final int constructor = 0x95c5346b;

    private int flags;
    public boolean backup_enabled;
    public boolean can_export_phrase;
    public boolean can_enable_backup;
    public String address;
    public byte[] public_key;
    public long balance;

    @Override
    public String getName() {
        return "walletState";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        backup_enabled = hasFlag(flags, FLAG_0);
        can_export_phrase = hasFlag(flags, FLAG_1);
        can_enable_backup = hasFlag(flags, FLAG_2);
        address = stream.readString(exception);
        public_key = stream.readByteArray(exception);
        balance = stream.readInt64(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, backup_enabled);
        flags = setFlag(flags, FLAG_1, can_export_phrase);
        flags = setFlag(flags, FLAG_2, can_enable_backup);
        stream.writeInt32(flags);
        stream.writeString(address);
        stream.writeByteArray(public_key);
        stream.writeInt64(balance);
    }
}
