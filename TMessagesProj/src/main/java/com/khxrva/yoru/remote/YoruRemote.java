package com.khxrva.yoru.remote;

import static org.telegram.messenger.LocaleController.getString;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

import com.exteragram.messenger.ExteraConfig;
import com.exteragram.messenger.plugins.PluginsController;
import com.khxrva.yoru.sync.YoruSyncEngine;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.BuildConfig;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.messenger.UserConfig;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.LaunchActivity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class YoruRemote {

    public enum Feature {
        SYNC("sync"),
        PLUGINS("plugins"),
        BACKGROUND("background"),
        REACTIONS("reactions"),
        LINKS("links"),
        PREMIUM("premium"),
        SHOTS("shots");

        private final String id;

        Feature(String id) {
            this.id = id;
        }

        private int bit() {
            return 1 << ordinal();
        }
    }

    public static final int DID_CHANGE = 6991;

    private static final String DEFAULT_BOT = "YoruHelp_bot";
    private static final String BODY = "body";
    private static final String CERTIFICATE = "certificate";
    private static final String DISMISSED = "dismissed";

    private static final Object LOCK = new Object();
    private static volatile boolean loaded;
    private static volatile YoruRemoteConfig config;
    private static volatile int mask;
    private static String shown = "";
    private static final List<String> blockedNames = new ArrayList<>();

    private YoruRemote() {
    }

    public static Feature feature(String key) {
        switch (key) {
            case "localPremium":
                return Feature.PREMIUM;
            case "FixLinkPreview":
                return Feature.LINKS;
            case "UsePinnedReactionsChats":
            case "UsePinnedReactionsChannels":
                return Feature.REACTIONS;
            default:
                return null;
        }
    }

    private static SharedPreferences preferences() {
        return ApplicationLoader.applicationContext.getSharedPreferences("yoru_remote", Activity.MODE_PRIVATE);
    }

    private static long now() {
        return System.currentTimeMillis() / 1000;
    }

    private static void load() {
        if (loaded || ApplicationLoader.applicationContext == null) {
            return;
        }
        synchronized (LOCK) {
            if (loaded) {
                return;
            }
            String body = preferences().getString(BODY, null);
            config = body == null ? null : YoruRemoteConfig.parse(body);
            mask = findMask(Collections.emptySet());
            loaded = true;
        }
    }

    private static Set<Long> accounts() {
        Set<Long> result = new HashSet<>();
        for (int i = 0; i < UserConfig.MAX_ACCOUNT_COUNT; i++) {
            if (UserConfig.getInstance(i).isClientActivated()) {
                result.add(UserConfig.getInstance(i).getClientUserId());
            }
        }
        return result;
    }

    private static int findMask(Set<Long> accounts) {
        YoruRemoteConfig config = YoruRemote.config;
        int result = 0;
        if (config != null) {
            for (Feature feature : Feature.values()) {
                if (config.offText(feature.id, false, BuildConfig.VERSION_CODE, accounts, now()) != null) {
                    result |= feature.bit();
                }
            }
        }
        return result;
    }

    private static boolean isRussian() {
        LocaleController.LocaleInfo info = LocaleController.getInstance().getCurrentLocaleInfo();
        if (info == null) {
            return false;
        }
        String code = TextUtils.isEmpty(info.baseLangCode) ? info.getLangCode() : info.baseLangCode;
        return code != null && code.startsWith("ru");
    }

    public static boolean isOff(Feature feature) {
        if (feature == null) {
            return false;
        }
        load();
        return (mask & feature.bit()) != 0;
    }

    public static String offText(Feature feature) {
        YoruRemoteConfig config = YoruRemote.config;
        if (!isOff(feature) || config == null) {
            return null;
        }
        String text = config.offText(feature.id, isRussian(), BuildConfig.VERSION_CODE, accounts(), now());
        return TextUtils.isEmpty(text) ? getString(R.string.YoruRemoteOff) : text;
    }

    public static YoruRemoteConfig.Badge badge(long userId) {
        load();
        YoruRemoteConfig config = YoruRemote.config;
        return config == null ? null : config.badges.get(userId);
    }

    public static String badgeText(YoruRemoteConfig.Badge badge, String name) {
        return (isRussian() ? badge.ru : badge.en).replace("{name}", name);
    }

    public static YoruRemoteConfig.News news() {
        load();
        YoruRemoteConfig config = YoruRemote.config;
        if (config == null) {
            return null;
        }
        Set<String> dismissed = preferences().getStringSet(DISMISSED, Collections.emptySet());
        for (YoruRemoteConfig.News item : config.news(isRussian(), BuildConfig.VERSION_CODE, accounts(), now(), getString(R.string.YoruRemoteVersion))) {
            if (!dismissed.contains(item.id)) {
                return item;
            }
        }
        return null;
    }

    public static void dismiss(YoruRemoteConfig.News item) {
        Set<String> dismissed = new HashSet<>(preferences().getStringSet(DISMISSED, Collections.emptySet()));
        dismissed.add(item.id);
        preferences().edit().putStringSet(DISMISSED, dismissed).apply();
        refresh();
    }

    public static YoruPluginTrust trust(String hash, String name, String author) {
        load();
        YoruRemoteConfig config = YoruRemote.config;
        YoruPluginTrust trust = config == null ? YoruPluginTrust.UNKNOWN : config.trust(hash);
        return trust == YoruPluginTrust.UNKNOWN && (YoruPluginTrust.claimsYoru(name) || YoruPluginTrust.claimsYoru(author)) ? YoruPluginTrust.IMPOSTOR : trust;
    }

    public static boolean isKnown() {
        load();
        return config != null;
    }

    public static String trustTitle(YoruPluginTrust trust) {
        switch (trust) {
            case VERIFIED:
                return getString(R.string.YoruPluginVerified);
            case IMPOSTOR:
                return getString(R.string.YoruPluginImpostor);
            case BLOCKED:
                return getString(R.string.YoruPluginBlocked);
            default:
                return getString(R.string.YoruPluginUnknown);
        }
    }

    public static String trustAbout(YoruPluginTrust trust, String hash) {
        YoruRemoteConfig config = YoruRemote.config;
        switch (trust) {
            case VERIFIED:
                return "";
            case IMPOSTOR:
                return getString(R.string.YoruPluginImpostorAbout);
            case BLOCKED:
                return config == null ? "" : config.blockedText(hash, isRussian());
            default:
                return getString(R.string.YoruPluginUnknownAbout);
        }
    }

    public static String trustText(YoruPluginTrust trust, String hash) {
        String about = trustAbout(trust, hash);
        return about.isEmpty() ? trustTitle(trust) : trustTitle(trust) + ": " + about;
    }

    public static void pluginBlocked(String name) {
        AndroidUtilities.runOnUIThread(() -> {
            blockedNames.add(name);
            showBlocked();
        });
    }

    private static void showBlocked() {
        if (blockedNames.isEmpty() || ApplicationLoader.mainInterfacePaused) {
            return;
        }
        BaseFragment fragment = LaunchActivity.getLastFragment();
        if (fragment == null || fragment.getParentActivity() == null || !BulletinFactory.canShowBulletin(fragment)) {
            return;
        }
        String text = LocaleController.formatString(R.string.YoruPluginBlockedNotice, TextUtils.join(", ", blockedNames));
        blockedNames.clear();
        BulletinFactory.of(fragment).createSimpleBulletin(R.raw.error, text).show();
    }

    static List<String> bots() {
        load();
        YoruRemoteConfig config = YoruRemote.config;
        List<String> result = config == null ? new ArrayList<>() : new ArrayList<>(config.bots);
        if (!result.contains(DEFAULT_BOT)) {
            result.add(DEFAULT_BOT);
        }
        return result;
    }

    public static String support() {
        load();
        YoruRemoteConfig config = YoruRemote.config;
        return config == null || config.support.isEmpty() ? DEFAULT_BOT : config.support;
    }

    public static String supportUrl(String topic) {
        return "https://t.me/" + support() + "?start=" + topic + "_android";
    }

    static int certificate() {
        return preferences().getInt(CERTIFICATE, 0);
    }

    static boolean update(YoruRemoteCodec.Answer answer) {
        load();
        YoruRemoteConfig previous = config;
        YoruRemoteConfig next = YoruRemoteConfig.parse(answer.body);
        if (next == null || next.time > now() + 86400 || previous != null && next.time < previous.time) {
            return false;
        }
        boolean changed = !answer.body.equals(preferences().getString(BODY, null));
        preferences().edit().putInt(CERTIFICATE, answer.certificate).putString(BODY, answer.body).apply();
        if (changed) {
            config = next;
            PluginsController.getInstance().applyBlocks();
            for (int i = 0; i < UserConfig.MAX_ACCOUNT_COUNT; i++) {
                if (UserConfig.getInstance(i).isClientActivated()) {
                    NotificationCenter.getInstance(i).postNotificationName(NotificationCenter.updateInterfaces, MessagesController.UPDATE_MASK_NAME);
                }
            }
        }
        refresh();
        return true;
    }

    static void refresh() {
        load();
        showBlocked();
        int next = findMask(accounts());
        int changed = mask ^ next;
        mask = next;
        YoruRemoteConfig.News item = news();
        String id = item == null ? "" : item.id;
        if (changed == 0 && id.equals(shown)) {
            return;
        }
        shown = id;
        if ((changed & Feature.PREMIUM.bit()) != 0) {
            NotificationCenter.getGlobalInstance().postNotificationName(NotificationCenter.mainUserInfoChanged);
            NotificationCenter.getGlobalInstance().postNotificationName(NotificationCenter.reloadInterface);
        }
        if ((changed & Feature.BACKGROUND.bit()) != 0) {
            ApplicationLoader.startPushService();
        }
        if ((changed & Feature.PLUGINS.bit()) != 0) {
            switchPlugins();
        }
        if ((changed & Feature.SYNC.bit()) != 0) {
            for (int i = 0; i < UserConfig.MAX_ACCOUNT_COUNT; i++) {
                if (UserConfig.getInstance(i).isClientActivated()) {
                    YoruSyncEngine.getInstance(i).syncNow();
                }
            }
        }
        NotificationCenter.getGlobalInstance().postNotificationName(DID_CHANGE);
    }

    public static boolean isPluginsEngineChosen() {
        return ApplicationLoader.applicationContext.getSharedPreferences("exteraconfig", Context.MODE_PRIVATE).getBoolean("pluginsEngine", false);
    }

    private static void switchPlugins() {
        boolean value = PluginsController.isPluginEngineSupported() && isPluginsEngineChosen() && !isOff(Feature.PLUGINS);
        ExteraConfig.loadConfig();
        if (ExteraConfig.pluginsEngine == value) {
            return;
        }
        ExteraConfig.pluginsEngine = value;
        Runnable done = () -> AndroidUtilities.runOnUIThread(() -> NotificationCenter.getGlobalInstance().postNotificationName(NotificationCenter.pluginsUpdated));
        if (value) {
            PluginsController.getInstance().init(done);
        } else {
            PluginsController.getInstance().shutdown(done);
        }
    }
}
