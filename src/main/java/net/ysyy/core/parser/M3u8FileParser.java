package net.ysyy.core.parser;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.lang.Assert;
import net.ysyy.core.dto.M3U8;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import static net.ysyy.Constants.*;

/**
 * 解析m3u8文件，并不健壮
 *
 * @author Yin
 * @since 2023/10/19 10:07 星期四
 */
@Component
@SuppressWarnings("SpellCheckingInspection")
public class M3u8FileParser {

    public M3U8 parseOfFile(String path) {
        return parse(FileUtil.readString(path, Charset.defaultCharset()));
    }

    public M3U8 parse(String content) {
        Assert.notNull(content, "Content cannot be null");

        M3U8 m3u8 = null; // 最终解析的M3u8对象

        char[] src = content.toCharArray();

        StringBuilder sb = new StringBuilder();
        for (int index = 0, begin = -1; index < src.length; ++index) {
            // 找到文件的开始，允许文件存在空格
            if (src[index] == FLAG) {
                if (begin > -1) { // 如果已经命中过了，说明到了下一条的开始，解析
                    String loaf = sb
                            .toString()
                            .trim()
                            .replace("\r", "")
                            .replace("\n", ""); // 去除多余的\r\n

                    branch:
                    {
                        if (loaf.startsWith(HEADER)) {
                            if (m3u8 == null) {
                                m3u8 = new M3U8();
                                break branch;
                            }

                            throw new IllegalStateException("M3U8 files can only have one header: " + HEADER);
                        }

                        Assert.notNull(m3u8, "The m3u8 file must contain a header: %s, and must be on the first line", HEADER);
                        assert m3u8 != null;

                        if (loaf.startsWith(EXT_X_VERSION)) {
                            m3u8.setExtXVersion(
                                    Integer.parseInt(
                                            match(String.format(TEMPLATE1, EXT_X_VERSION), loaf)
                                    ));
                            break branch;
                        }

                        if (loaf.startsWith(EXT_X_TARGETDURATION)) {
                            m3u8.setExtXTargetduration(
                                    Integer.parseInt(
                                            match(String.format(TEMPLATE1, EXT_X_TARGETDURATION), loaf)
                                    ));
                            break branch;
                        }

                        if (loaf.startsWith(EXT_X_MEDIA_SEQUENCE)) {
                            m3u8.setExtXMediaSequence(
                                    Integer.parseInt(
                                            match(String.format(TEMPLATE1, EXT_X_MEDIA_SEQUENCE), loaf)
                                    ));
                            break branch;
                        }

                        if (loaf.startsWith(EXT_X_KEY)) {
                            Matcher matcher = Pattern
                                    .compile(TEMPLATE2)
                                    .matcher(loaf);

                            if (matcher.find() && matcher.groupCount() == 3) {
                                m3u8.setExtXKey(new M3U8.ExtXKey(
                                        matcher.group(1), matcher.group(2), matcher.group(3)
                                ));
                                break branch;
                            }

                            throw new IllegalStateException(loaf + " is illegal");
                        }

                        if (loaf.startsWith(EXTINF)) {
                            Matcher matcher = Pattern
                                    .compile(TEMPLATE3)
                                    .matcher(loaf);

                            if (matcher.find() && matcher.groupCount() == 2) {
                                m3u8.getSegments().add(new M3U8.Segment(new BigDecimal(matcher.group(1)), matcher.group(2)));
                                break branch;
                            }

                            throw new IllegalStateException(loaf + " is illegal");
                        }

                        if (loaf.startsWith(EXT_X_ALLOW_CACHE)) {
                            String match = match(String.format(TEMPLATE4, EXT_X_ALLOW_CACHE), loaf);
                            if (ALLOW.equals(match)) {
                                m3u8.setExtXAllowCache(true);
                                break branch;
                            }

                            if (NOT_ALLOW.equals(match)) {
                                m3u8.setExtXAllowCache(false);
                                break branch;
                            }

                            throw new IllegalStateException(match + " is illegal");
                        }

                        if (loaf.startsWith(EXT_X_PLAYLIST_TYPE)) {
                            m3u8.setExtXPlayListType(
                                    match(String.format(TEMPLATE4, EXT_X_PLAYLIST_TYPE), loaf)
                            );
                            break branch;
                        }

                        if (loaf.startsWith(EXT_X_STREAM_INF)) {
                            // TODO
                            break branch;
                        }

                        throw new IllegalStateException("Unsupported Description: " + loaf);
                    }
                }

                begin = index;
                sb.setLength(0);
                sb.append(src[begin]);
            } else {
                char ch = src[index];
                if (begin == -1 && ch != '\0' && ch != ' ' && ch != '\r' && ch != '\n' && ch != '\t') {
                    throw new IllegalStateException("Illegal character: " + ch);
                }

                sb.append(ch);
                if (EXT_X_ENDLIST.equals(sb.toString().trim())) {
                    break;
                }
            }
        }

        return m3u8;
    }

    private String match(String template, String content) {
        Matcher matcher = Pattern
                .compile(template)
                .matcher(content);

        if (matcher.find())
            return matcher.group(1);

        throw new IllegalStateException(content + " is illegal");
    }

    public static void main(String[] args) {
        System.out.println(new M3u8FileParser().parseOfFile("D:\\code\\ysyy\\test.m3u8"));
    }
}
