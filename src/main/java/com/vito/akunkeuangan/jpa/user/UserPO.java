package com.vito.akunkeuangan.jpa.user;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.sun.istack.NotNull;
import com.vito.akunkeuangan.common.util.JpaUtil;
import com.vito.akunkeuangan.common.util.execption.AkunValidationException;
import com.vito.akunkeuangan.jpa.akunkeuangan.AkunKeuanganPO;
import com.vito.akunkeuangan.jpa.security.PermissionProfilePO;
import com.vito.akunkeuangan.jpa.security.UserAccountPermissionProfilePO;
import com.vito.akunkeuangan.jpa.system.EntityObject;
import com.vito.akunkeuangan.jpa.system.ILifecycleEntity;
import com.vito.akunkeuangan.jpa.system.LifecycleEntityPO;
import com.vito.akunkeuangan.model.business.BusinessEntity;
import com.vito.akunkeuangan.model.business.BusinessProperty;
import com.vito.akunkeuangan.util.DateUtil;
import lombok.Generated;

import java.io.Serializable;
import javax.persistence.*;
import java.sql.Timestamp;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@BusinessEntity("User")
@Entity(name = "User")
@Table(name = "users")
@Access(AccessType.FIELD)
@NamedQuery(name = UserPO.FIND_USER_BY_EMAIL,query = "select u from User u where u.email=:email and u.identMaster is " +
        "null")
@NamedQuery(name = UserPO.FIND_ALL_USER,query = "select u from User u where u.identMaster is null")
@NamedQuery(name = UserPO.FIND_USER_BY_ID,query = "select u from User u where u.id=:id")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class UserPO extends LifecycleEntityPO<UserPO> {
    public static final String FIND_USER_BY_EMAIL = "user.findUserByEmail";

    public static final String FIND_ALL_USER = "user.findAllUser";
    public static final String FIND_USER_BY_ID = "user.findUserById";

    @Id
    @GeneratedValue(
            generator = "user_seq",
            strategy = GenerationType.SEQUENCE
    )
    @SequenceGenerator(
            name = "user_seq",
            sequenceName = "USERS_SEQUENCE",
            allocationSize = 1
    )
    @Access(AccessType.PROPERTY)
    @Column(
            name = "ID",
            nullable = false,
            precision = 15
    )
    public long getId() {
        return this.getEntityIdent();
    }

    public UserPO(long identUser) {
        super(identUser);
    }

    public void setId(long id) {
        this.setEntityIdent(id);
    }
    @BusinessProperty
    private String name;
    @NotNull
    @BusinessProperty
    private String email;
    @BusinessProperty
    private String username;
    @Column(
            name = "PWD",
            nullable = false,
            length = 120
    )
    private String pwdHash;
    private String password;

    @Column(
            name = "salt",
            columnDefinition = "varchar(64)",
            nullable = false
    )
    private String salt;

    @BusinessProperty
    @OneToMany(
            fetch = FetchType.LAZY,
            cascade = {CascadeType.ALL},
            orphanRemoval = true
    )
    @JoinColumn(
            name = "IDENT_USERACCOUNT"
    )
    private Set<UserAccountPermissionProfilePO> userAccountPermissionProfileSet = new HashSet();
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private Timestamp createdDate;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private Timestamp updatedDate;

    @PrePersist
    private void init() {
        setCreatedDate(DateUtil.convertToSqlTimestamp(DateUtil.getTime()));
    }
    public void setUserAccountPermissionProfileSet(Set<UserAccountPermissionProfilePO> permissionProfileSet) {
        this.userAccountPermissionProfileSet = JpaUtil.persistentSetOf(this.userAccountPermissionProfileSet, permissionProfileSet);
    }

    @Transient
    public Set<PermissionProfilePO> getPermissionProfileSet() {
        return (Set)this.userAccountPermissionProfileSet.stream().map(UserAccountPermissionProfilePO::getPermissionProfile).collect(Collectors.toSet());
    }
    public UserPO() {

    }
    public String getFullName() {
        return "AKN/" + this.getUsername().toUpperCase();
    }
    public void setPermissionProfileSet(Set<PermissionProfilePO> newProfiles) {
        Set<PermissionProfilePO> profilesToAssign = new HashSet<>(newProfiles);
        Iterator<UserAccountPermissionProfilePO> assignments =
                this.userAccountPermissionProfileSet.iterator();

        while (assignments.hasNext()) {
            UserAccountPermissionProfilePO assignment = assignments.next();
            PermissionProfilePO current = assignment.getPermissionProfile();
            PermissionProfilePO incoming = newProfiles.stream()
                    .filter(profile -> profile == current
                            || (current.getIdentPermissionProfile() > 0L
                            && profile.getIdentPermissionProfile() == current.getIdentPermissionProfile()))
                    .findFirst().orElse(null);
            if (incoming == null) {
                assignments.remove();
            } else {
                // Keep the assignment/collection identity for Hibernate, but use
                // the incoming profile so lifecycle processing sees updated roles.
                // Do not mutate the original profile shared with other revisions.
                assignment.setPermissionProfile(incoming);
                profilesToAssign.remove(incoming);
            }
        }

        for (PermissionProfilePO profile : profilesToAssign) {
            this.userAccountPermissionProfileSet.add(
                    UserAccountPermissionProfilePO.builder()
                            .userAccount(this)
                            .permissionProfile(profile)
                            .build());
        }
    }


    public PermissionProfilePO[] getPermissionProfiles() {
        PermissionProfilePO[] result = new PermissionProfilePO[this.userAccountPermissionProfileSet.size()];
        this.getPermissionProfileSet().toArray(result);
        return result;
    }

    @Generated
    public Set<UserAccountPermissionProfilePO> getUserAccountPermissionProfileSet() {
        return this.userAccountPermissionProfileSet;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public Timestamp getCreatedDate() {
        return createdDate;
    }
    public void setCreatedDate(Timestamp createdDate) {
        this.createdDate = createdDate;
    }
    public Timestamp getUpdatedDate() {
        return updatedDate;
    }
    public void setUpdatedDate(Timestamp updatedDate) {
        this.updatedDate = updatedDate;
    }
    public String getPwdHash() {
        return pwdHash;
    }
    public void setPwdHash(String pwdHash) {
        this.pwdHash = pwdHash;
    }

    public String getSalt() {
        return salt;
    }

    public void setSalt(String salt) {
        this.salt = salt;
    }

    @Override
    public Object naturalKey() {
        return null;
    }

    @Override
    public UserPO cloneEntity() {
        UserPO clone = new UserPO(this.getEntityIdent());
        clone.setEmail(this.getEmail());
        clone.setName(this.getName());
        clone.setUsername(this.getUsername());
        clone.setPassword(this.getPassword());
        clone.setPwdHash(this.getPwdHash());
        clone.setSalt(this.getSalt());
        clone.setUserAccountPermissionProfileSet((Set)this.userAccountPermissionProfileSet.stream().map((s) -> {
            return s.copyEntity(clone);
        }).collect(Collectors.toSet()));
        return clone;
    }

    @Override
    public UserPO cloneWithLifecycle() {
        return (UserPO)super.cloneWithLifecycle(this::cloneEntity);
    }
}
