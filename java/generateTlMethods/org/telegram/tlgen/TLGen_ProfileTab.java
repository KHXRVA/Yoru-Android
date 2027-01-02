// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLParseException;

public enum TLGen_ProfileTab implements TLEnum {
    profileTabFiles(0xab339c00),
    profileTabGifs(0xa2c0f695),
    profileTabGifts(0x4d4bd46a),
    profileTabLinks(0xd3656499),
    profileTabMedia(0x72c64955),
    profileTabMusic(0x9f27d26e),
    profileTabPosts(0xb98cd696),
    profileTabVoice(0xe477092e);

    private final int constructor;

    TLGen_ProfileTab(int constructor) {
        this.constructor = constructor;
    }

    public static TLGen_ProfileTab TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_ProfileTab result = fromConstructor(constructor);
        if (result == null) {
            TLParseException.doThrowOrLog(stream, "ProfileTab", constructor, exception);
        }
        return result;
    }

    private static TLGen_ProfileTab fromConstructor(int constructor) {
        switch (constructor) {
            case 0xab339c00:
                return profileTabFiles;
            case 0xa2c0f695:
                return profileTabGifs;
            case 0x4d4bd46a:
                return profileTabGifts;
            case 0xd3656499:
                return profileTabLinks;
            case 0x72c64955:
                return profileTabMedia;
            case 0x9f27d26e:
                return profileTabMusic;
            case 0xb98cd696:
                return profileTabPosts;
            case 0xe477092e:
                return profileTabVoice;
        }
        return null;
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
