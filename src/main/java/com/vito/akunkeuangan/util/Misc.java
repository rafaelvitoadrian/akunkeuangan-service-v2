package com.vito.akunkeuangan.util;

import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Comparator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public final class Misc {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(Misc.class);
    public static final Function<LocalDateTime, ZonedDateTime> TO_GMT = (ldt) -> {
        return ldt.atZone(ZoneId.systemDefault()).withZoneSameInstant(ZoneId.of("GMT"));
    };

    /** @deprecated */
    @Deprecated(
            since = "2019-05-13"
    )
    public static <T> Optional<T> optionalOf(Supplier<T> supplier) {
        return Optional.ofNullable(nullableOf(supplier));
    }

    /** @deprecated */
    @Deprecated(
            since = "2019-05-13"
    )
    public static <T> T nullableOf(Supplier<T> supplier) {
        try {
            return supplier.get();
        } catch (IndexOutOfBoundsException | NoSuchElementException | NullPointerException var2) {
            return null;
        }
    }

    public static boolean isJUnitTest() {
        StackTraceElement[] var0 = Thread.currentThread().getStackTrace();
        int var1 = var0.length;

        for(int var2 = 0; var2 < var1; ++var2) {
            StackTraceElement element = var0[var2];
            if (element.getClassName().startsWith("org.junit.")) {
                return true;
            }
        }

        return false;
    }

    public static <E> Comparator<E> compare() {
        return (e1, e2) -> {
            return 0;
        };
    }

    public static void sleepQuietly(long millis) {
        Sleeper.builder().timeUnit(TimeUnit.MILLISECONDS).length(millis).build().sleep();
    }

//    public static <T extends Annotation> @NotNull Optional<T> findAnnotation(Object beanInstance, Class<T> annotationClass) {
//        Annotation annotation = ProxyUtils.getUnproxiedClass(beanInstance.getClass()).getAnnotation(annotationClass);
//        if (annotation != null) {
//            return Optional.of(annotation);
//        } else if (!BeanManagerProvider.isActive()) {
//            if (isJUnitTest()) {
//                return Optional.empty();
//            } else {
//                throw new IllegalStateException("No CDI infrastructure available.");
//            }
//        } else {
//            return Optional.ofNullable(AnnotationUtils.findAnnotation(BeanManagerProvider.getInstance().getBeanManager(), ProxyUtils.getUnproxiedClass(beanInstance.getClass()).getAnnotations(), annotationClass));
//        }
//    }

    public static void checkForInterruption() {
        if (Thread.currentThread().isInterrupted()) {
            throw new IllegalStateException("Execution interrupted!");
        }
    }

    public static String renameThread(String newName) {
        if (newName == null) {
            return null;
        } else {
            String oldName = Thread.currentThread().getName();
            Thread.currentThread().setName(newName);
            return oldName;
        }
    }

    public static <T, Y> boolean valueDiffers(T x, T y, Function<T, Y> valueExtractor) {
        return !Objects.equals(valueExtractor.apply(x), valueExtractor.apply(y));
    }

    public static boolean optionalDiffers(Optional o1, Optional o2) {
        if (o1.isPresent() && o2.isPresent()) {
            return !o1.get().equals(o2.get());
        } else {
            return o1.isPresent() != o2.isPresent();
        }
    }

    public static String getNodeName() {
        return System.getProperty("jboss.node.name");
    }

    public static String getHostName() {
        try {
            return InetAddress.getLocalHost().getHostName();
        } catch (UnknownHostException var1) {
            log.warn("Failed to get host name", var1);
            return null;
        }
    }

    @Generated
    private Misc() {
    }

    public static class Sleeper {
        private TimeUnit timeUnit;
        private Long length;
        private Consumer<InterruptedException> exceptionConsumer;

        public void sleep() {
            try {
                this.timeUnit.sleep(this.length);
            } catch (InterruptedException var2) {
                if (this.exceptionConsumer != null) {
                    this.exceptionConsumer.accept(var2);
                }
            }

        }

        @Generated
        public static SleeperBuilder builder() {
            return new SleeperBuilder();
        }

        @Generated
        private Sleeper(TimeUnit timeUnit, Long length, Consumer<InterruptedException> exceptionConsumer) {
            this.timeUnit = timeUnit;
            this.length = length;
            this.exceptionConsumer = exceptionConsumer;
        }

        @Generated
        public static class SleeperBuilder {
            @Generated
            private TimeUnit timeUnit;
            @Generated
            private Long length;
            @Generated
            private Consumer<InterruptedException> exceptionConsumer;

            @Generated
            SleeperBuilder() {
            }

            @Generated
            public SleeperBuilder timeUnit(TimeUnit timeUnit) {
                this.timeUnit = timeUnit;
                return this;
            }

            @Generated
            public SleeperBuilder length(Long length) {
                this.length = length;
                return this;
            }

            @Generated
            public SleeperBuilder exceptionConsumer(Consumer<InterruptedException> exceptionConsumer) {
                this.exceptionConsumer = exceptionConsumer;
                return this;
            }

            @Generated
            public Sleeper build() {
                return new Sleeper(this.timeUnit, this.length, this.exceptionConsumer);
            }

            @Generated
            public String toString() {
                return "Misc.Sleeper.SleeperBuilder(timeUnit=" + this.timeUnit + ", length=" + this.length + ", exceptionConsumer=" + this.exceptionConsumer + ")";
            }
        }
    }
}
