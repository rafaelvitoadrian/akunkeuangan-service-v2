package com.vito.akunkeuangan.model.business;


import com.google.gson.GsonBuilder;
import com.vito.akunkeuangan.util.AnnotationUtil;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;
import javax.inject.Inject;
import lombok.Generated;
import org.springframework.stereotype.Component;

@Component
public class BusinessEntities {
    public static final String ENTITY_SEPARATOR = " :: ";
    private BusinessProperties businessProperties;

    public BusinessEntities(BusinessProperties businessProperties) {
        this.businessProperties = businessProperties;
    }

    public String objectsAsIdentifiers(Object obj) {
        return this.identifiersOf(AnnotationUtil.extractObjectsWithClassAnnotationFrom(obj, BusinessEntity.class));
    }

    public String identifiersOf(Collection<Object> businessEntities) {
        return businessEntities != null && !businessEntities.isEmpty() ? (String)businessEntities.stream().map(this::identifierOf).collect(Collectors.joining(" :: ")) : null;
    }

    public String identifierOf(Object businessEntity) {
        return !isBusinessEntity(businessEntity) ? null : BusinessIdentifiers.valueOf(businessEntity);
    }

    public BusinessData businessDataOf(Object businessEntity) {
        return !isBusinessEntity(businessEntity) ? null : BusinessEntities.BusinessData.builder().key(BusinessEntities.BusinessEntityKey.of(businessEntity)).data(this.objectsAsJson(businessEntity)).build();
    }

    public String objectsAsJson(Object obj) {
        List<Object> businessEntities = AnnotationUtil.extractObjectsWithClassAnnotationFrom(obj, BusinessEntity.class);
        if (businessEntities.isEmpty()) {
            return null;
        } else {
            return businessEntities.size() == 1 ? (new GsonBuilder()).disableHtmlEscaping().create().toJson(this.businessProperties.mapOf(businessEntities.get(0))) : (new GsonBuilder()).disableHtmlEscaping().create().toJson(businessEntities.stream().map((e) -> {
                return this.businessProperties.mapOf(e);
            }).collect(Collectors.toList()));
        }
    }

    public static boolean isBusinessEntity(Object obj) {
        return obj != null && obj.getClass().isAnnotationPresent(BusinessEntity.class);
    }

    public static String businessEntityName(Object obj) {
        return isBusinessEntity(obj) ? ((BusinessEntity)obj.getClass().getAnnotation(BusinessEntity.class)).value() : null;
    }

    public static boolean isAuditableEntity(Object obj) {
        return isBusinessEntity(obj) && ((BusinessEntity)obj.getClass().getAnnotation(BusinessEntity.class)).audit();
    }

//    @Generated
//    public BusinessEntities() {
//    }

    public static final class BusinessData {
        private final BusinessEntityKey key;
        private final String data;

        @Generated
        BusinessData(BusinessEntityKey key, String data) {
            this.key = key;
            this.data = data;
        }

        @Generated
        public static BusinessDataBuilder builder() {
            return new BusinessDataBuilder();
        }

        @Generated
        public BusinessEntityKey getKey() {
            return this.key;
        }

        @Generated
        public String getData() {
            return this.data;
        }

        @Generated
        public boolean equals(Object o) {
            if (o == this) {
                return true;
            } else if (!(o instanceof BusinessData)) {
                return false;
            } else {
                BusinessData other = (BusinessData)o;
                Object this$key = this.getKey();
                Object other$key = other.getKey();
                if (this$key == null) {
                    if (other$key != null) {
                        return false;
                    }
                } else if (!this$key.equals(other$key)) {
                    return false;
                }

                Object this$data = this.getData();
                Object other$data = other.getData();
                if (this$data == null) {
                    if (other$data != null) {
                        return false;
                    }
                } else if (!this$data.equals(other$data)) {
                    return false;
                }

                return true;
            }
        }

        @Generated
        public int hashCode() {
            boolean PRIME = true;
            int result = 1;
            Object $key = this.getKey();
            result = result * 59 + ($key == null ? 43 : $key.hashCode());
            Object $data = this.getData();
            result = result * 59 + ($data == null ? 43 : $data.hashCode());
            return result;
        }

        @Generated
        public String toString() {
            BusinessEntityKey var10000 = this.getKey();
            return "BusinessEntities.BusinessData(key=" + var10000 + ", data=" + this.getData() + ")";
        }

        @Generated
        public static class BusinessDataBuilder {
            @Generated
            private BusinessEntityKey key;
            @Generated
            private String data;

            @Generated
            BusinessDataBuilder() {
            }

            @Generated
            public BusinessDataBuilder key(BusinessEntityKey key) {
                this.key = key;
                return this;
            }

            @Generated
            public BusinessDataBuilder data(String data) {
                this.data = data;
                return this;
            }

            @Generated
            public BusinessData build() {
                return new BusinessData(this.key, this.data);
            }

            @Generated
            public String toString() {
                return "BusinessEntities.BusinessData.BusinessDataBuilder(key=" + this.key + ", data=" + this.data + ")";
            }
        }
    }

    public static final class BusinessEntityKey {
        private final String name;
        private final String id;

        public static BusinessEntityKey of(Object obj) {
            return new BusinessEntityKey(BusinessEntities.businessEntityName(obj), BusinessIdentifiers.valueOf(obj));
        }

        @Generated
        public BusinessEntityKey(String name, String id) {
            this.name = name;
            this.id = id;
        }

        @Generated
        public String getName() {
            return this.name;
        }

        @Generated
        public String getId() {
            return this.id;
        }

        @Generated
        public boolean equals(Object o) {
            if (o == this) {
                return true;
            } else if (!(o instanceof BusinessEntityKey)) {
                return false;
            } else {
                BusinessEntityKey other = (BusinessEntityKey)o;
                Object this$name = this.getName();
                Object other$name = other.getName();
                if (this$name == null) {
                    if (other$name != null) {
                        return false;
                    }
                } else if (!this$name.equals(other$name)) {
                    return false;
                }

                Object this$id = this.getId();
                Object other$id = other.getId();
                if (this$id == null) {
                    if (other$id != null) {
                        return false;
                    }
                } else if (!this$id.equals(other$id)) {
                    return false;
                }

                return true;
            }
        }

        @Generated
        public int hashCode() {
            boolean PRIME = true;
            int result = 1;
            Object $name = this.getName();
            result = result * 59 + ($name == null ? 43 : $name.hashCode());
            Object $id = this.getId();
            result = result * 59 + ($id == null ? 43 : $id.hashCode());
            return result;
        }

        @Generated
        public String toString() {
            String var10000 = this.getName();
            return "BusinessEntities.BusinessEntityKey(name=" + var10000 + ", id=" + this.getId() + ")";
        }
    }
}


