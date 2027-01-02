// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_InputSimBindDiagnosticEvent extends TLObject {
    public static final int constructor = 0xca57b6f6;

    public int flags;
    public boolean sim_present;
    public boolean sim_changed;
    public String event_id;
    public String correlation_id;
    public String trigger;
    public String network;
    public int client_date;
    public ArrayList<TLGen_InputSimBindDiagnosticSubscription> subscriptions;
    public int active_subscription_count;
    public int background_seconds;
    public int check_duration_ms;
    public String reason;
    public String ui_event;
    public int local_bound_subscription_id;
    public String code_entry;
    public String retriever_result;
    public String retriever_error;
    public int cached_state_age_seconds;
    public String last_server_outcome;
    public TLGen_InputSimInfo sim;

    public static TLGen_InputSimBindDiagnosticEvent TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_InputSimBindDiagnosticEvent result = TLGen_InputSimBindDiagnosticEvent.constructor != constructor ? null : new TLGen_InputSimBindDiagnosticEvent();
        return TLdeserialize("inputSimBindDiagnosticEvent", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "inputSimBindDiagnosticEvent";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        sim_present = hasFlag(flags, FLAG_11);
        sim_changed = hasFlag(flags, FLAG_12);
        event_id = stream.readString(exception);
        if (hasFlag(flags, FLAG_14)) {
            correlation_id = stream.readString(exception);
        }
        trigger = stream.readString(exception);
        network = stream.readString(exception);
        client_date = stream.readInt32(exception);
        if (hasFlag(flags, FLAG_0)) {
            subscriptions = Vector.deserialize(stream, TLGen_InputSimBindDiagnosticSubscription::TLdeserialize, exception);
        }
        if (hasFlag(flags, FLAG_1)) {
            active_subscription_count = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            background_seconds = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            check_duration_ms = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_4)) {
            reason = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_5)) {
            ui_event = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_6)) {
            local_bound_subscription_id = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_7)) {
            code_entry = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_8)) {
            retriever_result = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_15)) {
            retriever_error = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_9)) {
            cached_state_age_seconds = stream.readInt32(exception);
        }
        if (hasFlag(flags, FLAG_10)) {
            last_server_outcome = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_13)) {
            sim = TLGen_InputSimInfo.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_11, sim_present);
        flags = setFlag(flags, FLAG_12, sim_changed);
        flags = setFlag(flags, FLAG_14, correlation_id != null);
        flags = setFlag(flags, FLAG_0, subscriptions != null);
        flags = setFlag(flags, FLAG_4, reason != null);
        flags = setFlag(flags, FLAG_5, ui_event != null);
        flags = setFlag(flags, FLAG_7, code_entry != null);
        flags = setFlag(flags, FLAG_8, retriever_result != null);
        flags = setFlag(flags, FLAG_15, retriever_error != null);
        flags = setFlag(flags, FLAG_10, last_server_outcome != null);
        flags = setFlag(flags, FLAG_13, sim != null);
        stream.writeInt32(flags);
        stream.writeString(event_id);
        if (hasFlag(flags, FLAG_14)) {
            stream.writeString(correlation_id);
        }
        stream.writeString(trigger);
        stream.writeString(network);
        stream.writeInt32(client_date);
        if (hasFlag(flags, FLAG_0)) {
            Vector.serialize(stream, subscriptions);
        }
        if (hasFlag(flags, FLAG_1)) {
            stream.writeInt32(active_subscription_count);
        }
        if (hasFlag(flags, FLAG_2)) {
            stream.writeInt32(background_seconds);
        }
        if (hasFlag(flags, FLAG_3)) {
            stream.writeInt32(check_duration_ms);
        }
        if (hasFlag(flags, FLAG_4)) {
            stream.writeString(reason);
        }
        if (hasFlag(flags, FLAG_5)) {
            stream.writeString(ui_event);
        }
        if (hasFlag(flags, FLAG_6)) {
            stream.writeInt32(local_bound_subscription_id);
        }
        if (hasFlag(flags, FLAG_7)) {
            stream.writeString(code_entry);
        }
        if (hasFlag(flags, FLAG_8)) {
            stream.writeString(retriever_result);
        }
        if (hasFlag(flags, FLAG_15)) {
            stream.writeString(retriever_error);
        }
        if (hasFlag(flags, FLAG_9)) {
            stream.writeInt32(cached_state_age_seconds);
        }
        if (hasFlag(flags, FLAG_10)) {
            stream.writeString(last_server_outcome);
        }
        if (hasFlag(flags, FLAG_13)) {
            sim.serializeToStream(stream);
        }
    }
}
