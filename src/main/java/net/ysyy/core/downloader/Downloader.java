package net.ysyy.core.downloader;

/**
 * @author Yin
 * @since 2023/10/18 11:57 星期三
 */
public interface Downloader<DTO> {
    void download(DTO dto);
}
