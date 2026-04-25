package com.vito.akunkeuangan;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "filetransfer")
public class ConfigService {
    @Value("${filetransfer.targetDirectory}")
    protected String targetDirectory;
//    protected String targetDirectory = "C:\\Test\\input";
    private Set<String> roleIndex = new HashSet<>();

    public void setRoles(List<String> roles) {
        this.roleIndex.addAll(roles);
    }

    public Set<String> getRoleIndex() {
        return this.roleIndex;
    }

    public boolean hasRole(String role) {
        return this.roleIndex.contains(role);
    }

    public boolean hasRole(List<String> roles) {
        if (roles.isEmpty())
            return false;
        for (String role : roles) {
            if (hasRole(role))
                return true;
        }
        return false;
    }

    public Path getTargetDirectoryPath() {
        return Paths.get(this.targetDirectory, new String[0]);
    }
}
