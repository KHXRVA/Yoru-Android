// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_bots_PreviewInfo extends TLObject {
    public static final int constructor = 0xca71d64;

    public ArrayList<TLGen_BotPreviewMedia> media = new ArrayList<>();
    public ArrayList<String> lang_codes = new ArrayList<>();

    public static TLGen_bots_PreviewInfo TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_bots_PreviewInfo result = TLGen_bots_PreviewInfo.constructor != constructor ? null : new TLGen_bots_PreviewInfo();
        return TLdeserialize("bots.previewInfo", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "bots.previewInfo";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        media = Vector.deserialize(stream, TLGen_BotPreviewMedia::TLdeserialize, exception);
        lang_codes = Vector.deserializeString(stream, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, media);
        Vector.serializeString(stream, lang_codes);
    }
}
