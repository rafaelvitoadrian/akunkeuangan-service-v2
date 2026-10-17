package com.vito.akunkeuangan.common.util;


import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.persistence.Query;
import lombok.Generated;
import org.apache.commons.collections4.CollectionUtils;
import org.hibernate.collection.spi.PersistentCollection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class JpaUtil {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(JpaUtil.class);
    private static final String JPA_QUERY_TIMEOUT_PROPERTY = "jpa.query.timeout";
    private static final int QUERY_TIMEOUT_MS = getQueryTimeoutMs();
    private static final int DEFAULT_QUERY_TIMEOUT = 300000;

    private static int getQueryTimeoutMs() {
        String value = System.getProperty("jpa.query.timeout");
        if (value == null) {
            return 300000;
        } else {
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException var2) {
                log.error("Unparsable JPA query timeout {}", value);
                return 300000;
            }
        }
    }

    public static void applyTimeout(Query query) {
        if (query instanceof org.hibernate.query.Query) {
            ((org.hibernate.query.Query)query).setTimeout(QUERY_TIMEOUT_MS / 1000);
        } else {
            query.setHint("javax.persistence.query.timeout", QUERY_TIMEOUT_MS);
        }

    }

    public static <I> Set<I> persistentSetOf(Set<I> existingSet, Set<I> newSet) {
        if (existingSet != null && !(newSet instanceof PersistentCollection)) {
            existingSet.clear();
            if (CollectionUtils.isNotEmpty(newSet)) {
                existingSet.addAll(newSet);
            }

            return existingSet;
        } else {
            return (Set)(newSet == null ? new HashSet() : newSet);
        }
    }

    public static <I> List<I> persistentListOf(List<I> existingList, List<I> newList) {
        if (existingList != null && !(newList instanceof PersistentCollection)) {
            existingList.clear();
            if (CollectionUtils.isNotEmpty(newList)) {
                existingList.addAll(newList);
            }

            return existingList;
        } else {
            return (List)(newList == null ? new ArrayList() : newList);
        }
    }

    public static String makeLikeable(String str) {
        return str == null ? null : str.replace('?', '%').replace('*', '%');
    }

    public static String makeLowerLikeable(String str) {
        return makeLikeable(str.toLowerCase());
    }

    public static boolean isOnlyWildCard(String str) {
        return "?".equals(str) || "*".equals(str);
    }

    @Generated
    private JpaUtil() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

