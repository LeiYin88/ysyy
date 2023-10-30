package net.ysyy.core;

import cn.hutool.core.io.StreamProgress;

/**
 * 进度条
 *
 * @author Yin
 * @since 2023/10/26 9:38 星期四
 */
public class ProgressBar implements StreamProgress {

    final String filename;

    int total = 1;

    int curr = 1;

    public ProgressBar(String filename) {
        this.filename = filename;
    }

    public ProgressBar(String filename, int total, int curr) {
        this.curr = curr;
        this.total = total;
        this.filename = filename;
    }

    @Override
    public void start() {
        System.out.printf("start downloading file: %s [%d / %d]\n", filename, total, curr);
    }

    @Override
    public void progress(long total, long progressSize) {
        // 下载进度，百分比显示
        System.out.printf("%.02f%s [%.02fMB / %.02fMB]\r",
                (double) progressSize / total * 100, "%", (double) progressSize / 1048576, (double) total / 1048576);
    }

    @Override
    public void finish() {
        System.out.println("\ndone.");
    }
}
