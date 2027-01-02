// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

import java.util.ArrayList;

public abstract class TLGen_ephemeral_WelcomeMessages extends TLObject {
    public long hash;
    public ArrayList<TLGen_EphemeralMessage> messages = new ArrayList<>();

    public static TLGen_ephemeral_WelcomeMessages TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("ephemeral.WelcomeMessages", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_ephemeral_WelcomeMessages fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_ephemeral_WelcomeMessages_welcomeMessages.constructor:
                return new TLGen_ephemeral_WelcomeMessages_welcomeMessages();
            case TLGen_ephemeral_WelcomeMessages_welcomeMessagesNotModified.constructor:
                return new TLGen_ephemeral_WelcomeMessages_welcomeMessagesNotModified();
        }
        return null;
    }
}
