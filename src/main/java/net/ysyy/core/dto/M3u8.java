package net.ysyy.core.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Yin
 * @since 2023/10/19 11:34 星期四
 */
@Data
public class M3u8 {

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class ExtXKey {
        String method;
        String uri;
        String iv;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Segment {
        BigDecimal duration;
        String url;
    }

    Integer extXVersion = 1;

    Integer extXTargetduration;

    Integer extXMediaSequence = 0;

    Boolean extXAllowCache;

    String extXPlayListType;

    ExtXKey extXKey;

    List<Segment> segments = new ArrayList<>();
}
