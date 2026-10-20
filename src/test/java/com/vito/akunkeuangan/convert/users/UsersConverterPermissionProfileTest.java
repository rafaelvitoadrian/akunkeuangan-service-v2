package com.vito.akunkeuangan.convert.users;

import com.vito.akunkeuangan.convert.LifecycleEntityConverter;
import com.vito.akunkeuangan.jpa.security.PermissionProfilePO;
import com.vito.akunkeuangan.jpa.security.UserAccountPermissionProfilePO;
import com.vito.akunkeuangan.jpa.security.UserRolePO;
import com.vito.akunkeuangan.jpa.user.UserPO;
import com.vito.akunkeuangan.jpa.user.UserPersister;
import com.vito.akunkeuangan.model.resolvers.PersistenceResolver;
import com.vito.akunkeuangan.model.security.PermissionProfile;
import com.vito.akunkeuangan.model.users.Users;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UsersConverterPermissionProfileTest {
    @Test
    void individualProfileEditsReachLifecycleCopyWithoutChangingTheOriginalRevision() {
        UserPO original = user(profile(95L, 125L));
        UserPO revision = original.cloneEntity();
        UserAccountPermissionProfilePO assignment = revision.getUserAccountPermissionProfileSet().iterator().next();
        Users request = request();
        PermissionProfile profile = new PermissionProfile();
        profile.setIdentPermissionProfile(95L);
        profile.setUserAccount(new Users(152L));
        request.setPermissionProfiles(new PermissionProfile[] {profile});
        PermissionProfilePO incoming = profile(95L, 125L, 12L);
        incoming.setUserAccount(original);
        PermissionProfileConverter profileConverter = mock(PermissionProfileConverter.class);
        when(profileConverter.convert(profile)).thenReturn(incoming);

        UsersConverter converter = converter(request, revision, mock(PersistenceResolver.class), profileConverter);
        UserPO converted = converter.convert(request);

        assertSame(assignment, converted.getUserAccountPermissionProfileSet().iterator().next());
        assertSame(incoming, assignment.getPermissionProfile());
        assertEquals(ids(125L, 12L), roles(assignment.getPermissionProfile().copyEntity()));
        assertEquals(ids(125L), roles(original.getPermissionProfiles()[0]));
        verify(profileConverter).convert(profile);
    }

    @Test
    void idOnlySharedProfileReferencesResolveStoredRolesWithoutClearingThem() {
        PermissionProfilePO shared = profile(60L, 125L, 12L);
        UserPO revision = user(shared).cloneEntity();
        Users request = request();
        PermissionProfile reference = new PermissionProfile();
        reference.setIdentPermissionProfile(60L);
        request.setPermissionProfiles(new PermissionProfile[] {reference});
        PersistenceResolver resolver = mock(PersistenceResolver.class);
        when(resolver.friendlyResolve(PermissionProfilePO.class, reference)).thenReturn(shared);
        PermissionProfileConverter profileConverter = mock(PermissionProfileConverter.class);

        UserPO converted = converter(request, revision, resolver, profileConverter).convert(request);

        assertSame(shared, converted.getPermissionProfiles()[0]);
        assertEquals(ids(125L, 12L), roles(shared));
        verifyNoInteractions(profileConverter);
    }

    private static UsersConverter converter(Users request, UserPO revision,
            PersistenceResolver resolver, PermissionProfileConverter profileConverter) {
        UsersConverter converter = new UsersConverter();
        UserPersister persister = mock(UserPersister.class);
        LifecycleEntityConverter lifecycle = mock(LifecycleEntityConverter.class);
        when(lifecycle.mergeWithPersistentOrNew(UserPO.class, request, persister)).thenReturn(revision);
        ReflectionTestUtils.setField(converter, "lifecycleEntityConverter", lifecycle);
        ReflectionTestUtils.setField(converter, "userPersister", persister);
        ReflectionTestUtils.setField(converter, "persistenceResolver", resolver);
        ReflectionTestUtils.setField(converter, "permissionProfileConverter", profileConverter);
        return converter;
    }

    private static Users request() {
        Users request = new Users();
        request.setName("CUSTOMER2");
        request.setUsername("CUSTOMER2");
        request.setEmail("CUSTOMER2");
        return request;
    }

    private static UserPO user(PermissionProfilePO profile) {
        UserPO user = new UserPO(152L);
        user.setUsername("CUSTOMER2");
        user.getUserAccountPermissionProfileSet().add(UserAccountPermissionProfilePO.builder()
                .id(301L).userAccount(user).permissionProfile(profile).build());
        return user;
    }

    private static PermissionProfilePO profile(long id, Long... roleIds) {
        PermissionProfilePO profile = new PermissionProfilePO();
        profile.setIdentPermissionProfile(id);
        profile.setName("AKN/CUSTOMER2");
        profile.setUserRoleSet(Arrays.stream(roleIds).map(roleId -> {
            UserRolePO role = new UserRolePO();
            role.setIdentUserRole(roleId);
            return role;
        }).collect(Collectors.toSet()));
        return profile;
    }

    private static Set<Long> roles(PermissionProfilePO profile) {
        return profile.getUserRoleSet().stream().map(UserRolePO::getIdentUserRole).collect(Collectors.toSet());
    }

    private static Set<Long> ids(Long... ids) {
        return new HashSet<>(Arrays.asList(ids));
    }
}
