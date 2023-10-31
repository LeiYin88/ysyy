package net.ysyy;

/**
 * 系统常量
 *
 * @author Yin
 * @since 2023/10/18 9:04 星期三
 */
@SuppressWarnings("SpellCheckingInspection")
public interface Constants {
    String HEADER = "#EXTM3U";

    String EXT_X_VERSION = "#EXT-X-VERSION";

    String EXT_X_TARGETDURATION = "#EXT-X-TARGETDURATION";

    String EXT_X_MEDIA_SEQUENCE = "#EXT-X-MEDIA-SEQUENCE";

    String EXT_X_ALLOW_CACHE = "#EXT-X-ALLOW-CACHE";

    String EXT_X_STREAM_INF = "#EXT-X-STREAM-INF";

    String ALLOW = "YES";

    String NOT_ALLOW = "NO";

    String EXT_X_KEY = "#EXT-X-KEY";

    String EXT_X_PLAYLIST_TYPE = "#EXT-X-PLAYLIST-TYPE";

    String EXTINF = "#EXTINF";

    String EXT_X_ENDLIST = "#EXT-X-ENDLIST";

    String TEMPLATE1 = "%s:\\s*(\\d+)\\s*";

    String TEMPLATE2 = "#EXT-X-KEY:METHOD=\\s*(\\S*)\\s*,\\s*URI=\"\\s*(\\S*)\\s*\"\\s*,\\s*IV=\\s*(\\S*)\\s*";

    String TEMPLATE3 = "#EXTINF:\\s*(\\d+\\.\\d+)\\s*,\\s*(\\S*)\\s*";

    String TEMPLATE4 = "%s:\\s*(\\S*)\\s*";

    char FLAG = '#';

    String COMMENT_PREFIX = String.valueOf(FLAG);
}
