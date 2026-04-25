package com.vito.akunkeuangan.service.filepersister;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

import com.vito.akunkeuangan.ConfigService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

@Component
public class FilePersisterService {
    private static final Logger log = LoggerFactory.getLogger(FilePersisterService.class);

    public static final String TEMP_FILE_ENDING = "temp";

    @Autowired
    protected ConfigService configService;

    public String persist(MultipartFile file, String postfix) throws IOException {
        log.info("Persisting file " + file.getOriginalFilename());
        long systemMilli = System.currentTimeMillis();
        String newFileName = createFilenameWithPostfix(file.getOriginalFilename(), postfix, Long.valueOf(systemMilli));
        String tempFilename = setFilenameEndingToTemp(newFileName);
//        copy(file.getInputStream(), tempFilename);
        try (InputStream in = file.getInputStream()) {
            copy(in, tempFilename);
        }
        move(tempFilename, newFileName);
        return newFileName;
    }

    void move(String fromFile, String toFile) throws IOException {
        Path targetDirectory = this.configService.getTargetDirectoryPath();
        log.info("Moving file " + fromFile + " to " + toFile);
        Files.move(targetDirectory.resolve(fromFile), targetDirectory
                .resolve(toFile), new java.nio.file.CopyOption[0]);
    }

    void copy(InputStream stream, String filename) throws IOException {
        Path targetDirectory = this.configService.getTargetDirectoryPath();
        log.info("Creating file " + filename + " in " + targetDirectory.toString());
        Files.copy(stream, targetDirectory.resolve(filename), new java.nio.file.CopyOption[0]);
    }

    String setFilenameEndingToTemp(String filename) {
        StringBuilder sb = new StringBuilder();
        int index = filename.lastIndexOf('.');
        if (index != -1) {
            sb.append(filename.substring(0, index));
        } else {
            sb.append(filename);
        }
        sb.append(".");
        sb.append("temp");
        return sb.toString();
    }

    String createFilenameWithPostfix(String filename, String postfix, Long systemMilliSec) {
        StringBuilder sb = new StringBuilder();
        int index = filename.lastIndexOf('.');
        if (index != -1) {
            sb.append(filename.substring(0, index));
        } else {
            sb.append(filename);
        }
        sb.append("_");
        sb.append(systemMilliSec);
        sb.append("_");
        sb.append(postfix);
        if (index != -1) {
            sb.append(".");
            if (index + 1 < filename.length())
                sb.append(filename.substring(index + 1));
        }
        return sb.toString();
    }
}

