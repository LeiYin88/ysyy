package net.ysyy.core.downloader;

import cn.hutool.http.HttpDownloader;
import net.ysyy.core.ProgressBar;
import net.ysyy.core.command.AddCommandArgs;
import net.ysyy.core.dto.M3U8;
import net.ysyy.core.parser.M3u8FileParser;
import net.ysyy.util.TSCombiner;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.nio.charset.StandardCharsets;

/**
 * 对m3u8的支持
 *
 * @author Yin
 * @since 2023/10/19 8:52 星期四
 */
@Component
public class IndexDownloader implements InitializingBean, Downloader<AddCommandArgs> {

    @Value("${download.path}")
    private File downloadPath;

    @Resource
    M3u8FileParser m3u8FileParser;

    @Resource
    TSCombiner tsCombiner;

    @Override
    public void download(AddCommandArgs args) {
        try {
            try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream(8192)) {
                // 由于是下载到内存中处理，故文件不宜太大
                HttpDownloader.download(
                        args.getIndexUrl(),
                        outputStream,
                        false,
                        new ProgressBar(args.getIndexUrl()));

                M3U8 m3u8 = m3u8FileParser.parse(outputStream.toString());
                String downloadAbsolutePath = downloadPath.getAbsolutePath();


                String indexUrl = args.getIndexUrl();
                int j = indexUrl.lastIndexOf("/");
                for (; j == indexUrl.length() - 1; j = indexUrl.lastIndexOf("/")) { // 去掉尾部多余的/
                    indexUrl = indexUrl.substring(0, j);
                }
                String baseUrl = indexUrl.substring(0, j);

                int i = 0;
                StringBuilder sb = new StringBuilder();
                int l = m3u8.getSegments().size();
                for (M3U8.Segment segment : m3u8.getSegments()) {
                    sb.append(downloadAbsolutePath).append(File.separator).append(i).append(".ts");

                    String uriOrUrl = segment.getUrl();
                    String url = uriOrUrl;
                    if (!uriOrUrl.startsWith("http") && !uriOrUrl.startsWith("https")) {
                        if (uriOrUrl.startsWith("/")) {
                            url = baseUrl.concat(uriOrUrl);
                        }
                        else {
                            url = baseUrl.concat("/").concat(uriOrUrl);
                        }
                    }

                    HttpDownloader.downloadFile(url, new File(sb.toString()), 30000, new ProgressBar(url, l, ++i));

                    sb.setLength(0);
                }

                String key = null;
                if (m3u8.getExtXKey() != null) {
                    String encUrl = baseUrl.concat("/").concat(m3u8.getExtXKey().getUri());
                    key = HttpDownloader.downloadString(encUrl, StandardCharsets.UTF_8, new ProgressBar(encUrl));
                }

                sb.append(downloadAbsolutePath).append(File.separator).append(args.getVideoName()).append(".ts");

                tsCombiner.merge(downloadAbsolutePath, sb.toString(), key);
            }
        } catch (Exception ex) {
            System.out.printf("下载出错，错误为：%s\n", ex.getMessage());
        }
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        if (!downloadPath.exists() && !downloadPath.mkdirs()) {
            // 创建不成功，抛出异常
            throw new FileNotFoundException(
                    "Unable to create folder: " + downloadPath.getAbsolutePath());
        }
    }

    public static void main(String[] args) throws Exception {
        /*IndexDownloader indexDownloader = new IndexDownloader();
        indexDownloader.afterPropertiesSet();
        AddCommandArgs addCommandArgs = new AddCommandArgs();
        addCommandArgs.setIndexUrl("https://1080p.jszyplay.com/play/7e5KMzBb/index.m3u8");
        indexDownloader.download(addCommandArgs);*/
    }
}
