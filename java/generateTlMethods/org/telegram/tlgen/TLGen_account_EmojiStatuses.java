// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

import java.util.ArrayList;

public abstract class TLGen_account_EmojiStatuses extends TLObject {
    public long hash;
    public ArrayList<TLRPC.EmojiStatus> statuses = new ArrayList<>();

    public static TLGen_account_EmojiStatuses TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("account.EmojiStatuses", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_account_EmojiStatuses fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_account_EmojiStatuses_emojiStatuses.constructor:
                return new TLGen_account_EmojiStatuses_emojiStatuses();
            case TLGen_account_EmojiStatuses_emojiStatusesNotModified.constructor:
                return new TLGen_account_EmojiStatuses_emojiStatusesNotModified();
        }
        return null;
    }
}
