// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_AutoDownloadSettings extends TLObject {
    public static final int constructor = 0xbaa57628;

    private int flags;
    public boolean disabled;
    public boolean video_preload_large;
    public boolean audio_preload_next;
    public boolean phonecalls_less_data;
    public boolean stories_preload;
    public int photo_size_max;
    public long video_size_max;
    public long file_size_max;
    public int video_upload_maxbitrate;
    public int small_queue_active_operations_max;
    public int large_queue_active_operations_max;

    public static TLGen_AutoDownloadSettings TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_AutoDownloadSettings result = TLGen_AutoDownloadSettings.constructor != constructor ? null : new TLGen_AutoDownloadSettings();
        return TLdeserialize("autoDownloadSettings", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "autoDownloadSettings";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        disabled = hasFlag(flags, FLAG_0);
        video_preload_large = hasFlag(flags, FLAG_1);
        audio_preload_next = hasFlag(flags, FLAG_2);
        phonecalls_less_data = hasFlag(flags, FLAG_3);
        stories_preload = hasFlag(flags, FLAG_4);
        photo_size_max = stream.readInt32(exception);
        video_size_max = stream.readInt64(exception);
        file_size_max = stream.readInt64(exception);
        video_upload_maxbitrate = stream.readInt32(exception);
        small_queue_active_operations_max = stream.readInt32(exception);
        large_queue_active_operations_max = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, disabled);
        flags = setFlag(flags, FLAG_1, video_preload_large);
        flags = setFlag(flags, FLAG_2, audio_preload_next);
        flags = setFlag(flags, FLAG_3, phonecalls_less_data);
        flags = setFlag(flags, FLAG_4, stories_preload);
        stream.writeInt32(flags);
        stream.writeInt32(photo_size_max);
        stream.writeInt64(video_size_max);
        stream.writeInt64(file_size_max);
        stream.writeInt32(video_upload_maxbitrate);
        stream.writeInt32(small_queue_active_operations_max);
        stream.writeInt32(large_queue_active_operations_max);
    }
}
