package net.ysyy.util;

import net.ysyy.core.CommandLine;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Component
public class TSCombiner implements InitializingBean {

    @Resource
    CommandLine commandLine;

    String ffmpeg;

    public void merge(String folderPath, String filePath, String key) throws Exception {
        List<File> tsFiles = getTSFiles(folderPath);
        mergeTSFiles(tsFiles, new File(filePath), key);
    }

    private List<File> getTSFiles(String folderPath) {
        List<File> tsFiles = new ArrayList<>();

        File[] files = new File(folderPath).listFiles();
        assert files != null;

        for (File file : files) {
            if (file.isFile() && file.getName().endsWith(".ts")) {
                tsFiles.add(file);
            }
        }

        tsFiles.sort(Comparator.comparing(file -> {
            String filename = file.getName();
            int index = filename.lastIndexOf(".");
            return Integer.parseInt(index == -1 ? filename : filename.substring(0, index));
        }));

        return tsFiles;
    }

    @SuppressWarnings("ResultOfMethodCallIgnored")
    private void mergeTSFiles(List<File> tsFiles, File file, String key) throws Exception {
        try (FileOutputStream outputStream = new FileOutputStream(file)) {
            for (File tsFile : tsFiles) {
                try (FileInputStream inputStream = new FileInputStream(tsFile)) {
                    // 要解密的数据
                    byte[] data = new byte[(int) tsFile.length()];
                    inputStream.read(data);

                    if (key != null) {
                        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                        SecretKeySpec skeySpec = new SecretKeySpec(key.getBytes(), "AES");
                        IvParameterSpec iv = new IvParameterSpec(key.getBytes());
                        cipher.init(Cipher.DECRYPT_MODE, skeySpec, iv);// 解密
                        data = cipher.doFinal(data);
                    }

                    outputStream.write(data);
                }

                tsFile.delete();
            }
        }

        //ffmpeg -i xx.ts -c copy -map 0:v -map 0:a -bsf:a aac_adtstoasc xx.mp4

        commandLine.exec(ffmpeg,
                "-i", file.getAbsolutePath(),
                "-c", "copy",
                "-map", "0:v",
                "-map", "0:a",
                "-bsf:a",
                "aac_adtstoasc",
                file.getAbsolutePath().replace(".ts", ".mp4"));

        file.delete();
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        ffmpeg = System.getProperty("user.dir")
                + File.separator
                + "bin"
                + File.separator
                + "ffmpeg.exe";

        if (!new File(ffmpeg).exists()) {
            throw new IllegalStateException("Missing important components: ffmpeg");
        }
    }
}
