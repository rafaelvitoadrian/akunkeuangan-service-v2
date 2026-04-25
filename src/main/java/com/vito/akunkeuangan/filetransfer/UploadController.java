package com.vito.akunkeuangan.filetransfer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.vito.akunkeuangan.ConfigService;
import com.vito.akunkeuangan.service.filepersister.FilePersisterService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class UploadController {
    private static final Logger log = LoggerFactory.getLogger(UploadController.class);

    public static final String FILTER_PARTICIPANT = "PARTICIPANT";

    @Autowired
    protected FilePersisterService persister;

    @Autowired
    protected ConfigService configService;

    @PostMapping(value = {"/fileupload/**"}, produces = {"application/json"})
    public ResponseEntity<String> fileUpload(@RequestParam("file") MultipartFile file,
                                             @RequestHeader(value = "filter", required = false) String filter,
                                             @RequestHeader(value = "roles", required = false) String roles,
                                             RedirectAttributes redirectAttributes) {
        try {
            Map<String, String> filters = parseFilter(filter);
            List<String> roleList = parseRoles(roles);
            if (!this.configService.hasRole(roleList))
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("");
            String filename = this.persister.persist(file, filters.get("PARTICIPANT"));
            return ResponseEntity.ok("{\"filename\": \"" + filename + "\"}");
        } catch (Exception e) {
            log.error("Failed to persist file.", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("");
        }
    }

    protected Map<String, String> parseFilter(String filter) {
        Map<String, String> ret = new HashMap<>();
        try {
            for (String setting : filter.split(",")) {
                String[] prop = setting.split(":");
                ret.put(prop[0].toUpperCase(), prop[1]);
            }
        } catch (Exception exception) {
        }
        return ret;
    }

    protected List<String> parseRoles(String roles) {
        List<String> ret = new ArrayList<>();
        try {
            for (String role : roles.split(":"))
                ret.add(role);
            return ret;
        } catch (Exception exception) {
            return new ArrayList<>();
        }
    }
}

