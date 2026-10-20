package com.vito.akunkeuangan.jpa.user;

import com.vito.akunkeuangan.jpa.security.PermissionProfilePO;
import com.vito.akunkeuangan.jpa.security.UserAccountPermissionProfilePO;
import com.vito.akunkeuangan.jpa.security.UserRolePO;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

class UserPOPermissionProfileTest {
    @Test
    void sameIdUsesIncomingRolesWithoutReplacingAssignmentOrMutatingOriginalProfile() {
        UserPO user = new UserPO(152L);
        PermissionProfilePO original = profile(95L, "AKN/CUSTOMER2", 125L);
        UserAccountPermissionProfilePO assignment = assign(user, original, 301L);
        Set<UserAccountPermissionProfilePO> collection = user.getUserAccountPermissionProfileSet();
        PermissionProfilePO incoming = profile(95L, "AKN/CUSTOMER2", 125L, 12L);

        user.setPermissionProfileSet(set(incoming));

        assertSame(collection, user.getUserAccountPermissionProfileSet());
        assertSame(assignment, user.getUserAccountPermissionProfileSet().iterator().next());
        assertEquals(301L, assignment.getEntityIdent());
        assertSame(incoming, assignment.getPermissionProfile());
        assertEquals(set(125L, 12L), roleIds(assignment.getPermissionProfile()));
        assertEquals(set(125L), roleIds(original), "Profile attached to another revision must remain unchanged");
    }

    @Test
    void sameIdCanExplicitlyRemoveAllRoles() {
        UserPO user = new UserPO(152L);
        assign(user, profile(95L, "Individual", 125L), 301L);
        user.setPermissionProfileSet(set(profile(95L, "Individual")));
        assertTrue(roleIds(user.getPermissionProfiles()[0]).isEmpty());
    }

    @Test
    void removesAbsentAssignmentsAddsNewOnesAndKeepsExistingAssignmentIdentity() {
        UserPO user = new UserPO(152L);
        UserAccountPermissionProfilePO retained = assign(user, profile(95L, "Keep", 125L), 301L);
        UserAccountPermissionProfilePO removed = assign(user, profile(96L, "Remove", 12L), 302L);
        PermissionProfilePO incoming = profile(95L, "Keep updated", 125L, 12L);
        PermissionProfilePO added = profile(97L, "Added", 125L);

        user.setPermissionProfileSet(set(incoming, added));

        assertEquals(2, user.getUserAccountPermissionProfileSet().size());
        assertTrue(user.getUserAccountPermissionProfileSet().contains(retained));
        assertFalse(user.getUserAccountPermissionProfileSet().contains(removed));
        assertSame(incoming, retained.getPermissionProfile());
        UserAccountPermissionProfilePO created = user.getUserAccountPermissionProfileSet().stream()
                .filter(link -> link.getPermissionProfile() == added).findFirst().orElseThrow();
        assertSame(user, created.getUserAccount());
    }

    @Test
    void anUnchangedResolvedSharedProfileKeepsItsRoles() {
        UserPO user = new UserPO(152L);
        PermissionProfilePO shared = profile(60L, "Shared", 125L, 12L);
        UserAccountPermissionProfilePO assignment = assign(user, shared, 301L);
        user.setPermissionProfileSet(set(shared));
        assertSame(shared, assignment.getPermissionProfile());
        assertEquals(set(125L, 12L), roleIds(shared));
    }

    @Test
    void distinctUnsavedProfilesAreNotMatchedByTheirZeroIds() {
        UserPO user = new UserPO(152L);
        PermissionProfilePO first = profile(0L, "First", 125L);
        PermissionProfilePO second = profile(0L, "Second", 12L);
        UserAccountPermissionProfilePO original = assign(user, first, 301L);

        user.setPermissionProfileSet(set(second));

        assertEquals(1, user.getUserAccountPermissionProfileSet().size());
        assertNotSame(original, user.getUserAccountPermissionProfileSet().iterator().next());
        assertSame(second, user.getPermissionProfiles()[0]);
    }

    @Test
    void clearingProfilesKeepsTheCollectionAndRemovesAllAssignments() {
        UserPO user = new UserPO(152L);
        assign(user, profile(95L, "Individual", 125L), 301L);
        Set<UserAccountPermissionProfilePO> collection = user.getUserAccountPermissionProfileSet();
        user.setPermissionProfileSet(new HashSet<>());
        assertSame(collection, user.getUserAccountPermissionProfileSet());
        assertTrue(collection.isEmpty());
    }

    private static PermissionProfilePO profile(long id, String name, Long... roleIds) {
        PermissionProfilePO profile = new PermissionProfilePO();
        profile.setIdentPermissionProfile(id);
        profile.setName(name);
        profile.setUserRoleSet(Arrays.stream(roleIds).map(roleId -> {
            UserRolePO role = new UserRolePO();
            role.setIdentUserRole(roleId);
            return role;
        }).collect(Collectors.toSet()));
        return profile;
    }

    private static UserAccountPermissionProfilePO assign(UserPO user, PermissionProfilePO profile, long id) {
        UserAccountPermissionProfilePO assignment = UserAccountPermissionProfilePO.builder()
                .id(id).userAccount(user).permissionProfile(profile).build();
        user.getUserAccountPermissionProfileSet().add(assignment);
        return assignment;
    }

    private static Set<Long> roleIds(PermissionProfilePO profile) {
        return profile.getUserRoleSet().stream().map(UserRolePO::getIdentUserRole).collect(Collectors.toSet());
    }

    @SafeVarargs
    private static <T> Set<T> set(T... values) {
        return new HashSet<>(Arrays.asList(values));
    }
}
