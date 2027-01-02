// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.messenger.utils.tlutils.TLChatThemeHelper;
import org.telegram.tgnet.InputSerializedData;

final class TLGen_MessageAction_messageActionSetChatTheme_layer213 extends TLGen_MessageAction_messageActionSetChatTheme {
    public static final int constructor = 0xaa786345;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        theme = TLChatThemeHelper.ofEmoticon(stream.readString(exception));
    }
}
