// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_account_Password extends TLObject {
    public boolean has_recovery;
    public boolean has_secure_values;
    public boolean has_password;
    public TLGen_PasswordKdfAlgo current_algo;
    public byte[] srp_B;
    public long srp_id;
    public String hint;
    public String email_unconfirmed_pattern;
    public TLGen_PasswordKdfAlgo new_algo;
    public TLGen_SecurePasswordKdfAlgo new_secure_algo;
    public byte[] secure_random;
    public int pending_reset_date;
    public String login_email_pattern;

    public static TLGen_account_Password TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("account.Password", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_account_Password fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_account_Password_password.constructor:
                return new TLGen_account_Password_password();
            case TLGen_account_Password_password_layer144.constructor:
                return new TLGen_account_Password_password_layer144();
        }
        return null;
    }
}
