package com.vito.akunkeuangan.controller;

import com.sun.istack.NotNull;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.vito.akunkeuangan.convert.users.PermissionProfileConverter;
import com.vito.akunkeuangan.convert.users.UsersConverter;
import com.vito.akunkeuangan.jpa.AbstractEntityJPAPersister;
import com.vito.akunkeuangan.jpa.akunkeuangan.AkunKeuanganPO;
import com.vito.akunkeuangan.jpa.user.UserPO;
import com.vito.akunkeuangan.jpa.user.UserPersister;
import com.vito.akunkeuangan.model.akunkeuangan.AkunKeuangan;
import com.vito.akunkeuangan.model.resolvers.BeanAssemblerFactory;
import com.vito.akunkeuangan.model.security.*;
import com.vito.akunkeuangan.model.users.ChangePassword;
import com.vito.akunkeuangan.model.users.Users;
import com.vito.akunkeuangan.model.util.assembler.IBeanAssembler;
import com.vito.akunkeuangan.service.security.PermissionProfileService;
import com.vito.akunkeuangan.service.user.IUserService;
import com.vito.akunkeuangan.service.user.UserService;
import com.vito.akunkeuangan.token.SecurityUtil;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.security.Key;
import java.security.Principal;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v2/user")
@Tag(name = "Pengguna dan hak akses", description = "User, profile individual/shared, role, function, dan access level")
public class UserController {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(UserController.class);
    @Autowired
    private UserService userService;
    @Autowired
    private UsersConverter usersConverter;
    @Autowired
    private UserPersister userPersister;
    @Autowired
    private BeanAssemblerFactory beanAssemblerFactory;
    @Autowired
    private PermissionProfileService permissionProfileService;
    @Autowired
    private PermissionProfileConverter converter;
    @GetMapping
    @Operation(summary = "Daftar pengguna", description = "Response berupa array Users, bukan wrapper data.")
    public Users[] getAll() {
        UserPO[] userPO = userService.fetchAllUsers();
        Users[] res = new Users[userPO.length];
        IBeanAssembler assembler = this.beanAssemblerFactory.newInstance(4);
        for(int i = 0; i < userPO.length; ++i) {
            UserPO userAccount = userPO[i];
            res[i] = (Users)assembler.assemble(userAccount, 0);
        }
        return res;
    }
    @GetMapping(value = "/{id}")
    @Operation(summary = "Detail pengguna beserta permission profile dan role")
    public Users getById(@PathVariable Long id) {
        UserPO userPO = userPersister.findById(id);
        return (Users)this.beanAssemblerFactory.newInstance(4).assemble(userPO, 0);
    }
    @PostMapping
    @Operation(summary = "Buat user beserta profile individual dan role existing",
            description = "Profile individual baru: kirim identPermissionProfile=0 dan userRoles berisi ID role existing. "
                    + "Backend mengisi nama profile dan pemiliknya; tidak perlu membuat profile terlebih dahulu. "
                    + "Profile shared existing: cukup kirim identPermissionProfile yang valid. "
                    + "Role dipilih dari fetchUserRoles; ID 12 hanya contoh Administration pada database pengujian. "
                    + "Gunakan username baru saat Execute untuk menghindari duplikasi.",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true,
                    content = @Content(mediaType = "application/json", examples = {
                            @ExampleObject(name = "Individual + Administration", value = "{\"name\":\"GANTENG_BARU\",\"email\":\"GANTENG_BARU\",\"username\":\"GANTENG_BARU\",\"password\":\"ganti-password-awal\",\"lifecycleEntity\":{\"activationType\":{\"identActivationType\":1}},\"permissionProfiles\":[{\"identPermissionProfile\":0,\"userRoles\":[{\"identUserRole\":12,\"shortname\":\"Administration\",\"name\":\"Administration\",\"activationStatus\":\"Active\"}]}]}"),
                            @ExampleObject(name = "Profile shared existing", value = "{\"name\":\"USER_BARU\",\"email\":\"USER_BARU\",\"username\":\"USER_BARU\",\"password\":\"ganti-password-awal\",\"lifecycleEntity\":{\"activationType\":{\"identActivationType\":1}},\"permissionProfiles\":[{\"identPermissionProfile\":74}]}" )
                    })))
    public  Users saveUser(@RequestBody Users user) {
        UserPO userPO = this.userService.createUser(this.usersConverter.convert(user));
        return (Users)this.beanAssemblerFactory.newInstance(4).assemble(userPO, 0);
    }
    @PutMapping
    @Operation(summary = "Update user atau status lifecycle", description = "Sertakan lifecycleEntity.identEntity (ID user), "
            + "field user dan permissionProfiles yang ingin dipertahankan. Activation type: Active=1, Deactivated=2, Suspended=4, Inactive=5. "
            + "Perubahan membuat revision. Jangan mengirim pwdHash/salt; penggantian password mengikuti implementasi backend.")
    public Users update(@RequestBody Users request) {
        UserPO userPO = usersConverter.convert(request);
        userPO = userService.updateUser(userPO);;
        return (Users)this.beanAssemblerFactory.newInstance(4).assemble(userPO, 0);
    }
    @DeleteMapping(value = "/{id}")
    @Operation(summary = "Hapus revision user yang diizinkan lifecycle", description = "User Deactivated belum tentu boleh dihapus. "
            + "Backend memeriksa revision state serta tanggal efektivitas; kondisi yang tidak diizinkan dapat menghasilkan error.")
    public ResponseEntity<Object> delete(@PathVariable Long id) {
        boolean hasil =userPersister.deleteUsers(id);
        if (hasil){
            return ResponseEntity.ok(hasil);
        }else{
            return ResponseEntity.internalServerError().build();
        }
    }
    @PostMapping("/create-permission-profile")
    @Operation(summary = "Buat permission profile terpisah", description = "Parameter form/query, bukan JSON. "
            + "Contoh: name=PROFILE_BARU dan userRoles[0].identUserRole=12. Tanpa userAccount menjadi profile shared. "
            + "Untuk profile individual baru gunakan POST /api/v2/user.")
    public PermissionProfile createPermissionProfile(PermissionProfile permissionProfile)  {
        return this.permissionProfileService.createPermissionProfile(this.converter.convert(permissionProfile));
    }
    @PutMapping("/update-permission-profile")
    @Operation(summary = "Update permission profile", description = "Parameter form/query: identPermissionProfile, name, userRoles[0].identUserRole, dst. Bukan JSON.")
    public PermissionProfile updatePermissionProfile(PermissionProfile permissionProfile)  {
        return this.permissionProfileService.updatePermissionProfile(this.converter.convert(permissionProfile));
    }
    @PostMapping("/deactivate-permission-profile")
    @Operation(summary = "Nonaktifkan permission profile", description = "Parameter form/query, bukan JSON. Sertakan identPermissionProfile serta field profile/role yang dipertahankan.")
    public PermissionProfile deactivatePermissionProfile(PermissionProfile permissionProfile) {
        return this.permissionProfileService.deactivatePermissionProfile(this.converter.convert(permissionProfile));
    }
    @GetMapping("/getUserRoles/{shortName}")
    @Operation(summary = "Cari role berdasarkan shortname", description = "Pencarian pattern tanpa membedakan huruf besar/kecil; role internal dikecualikan.")
    public UserRole[] fetchUserRoles(@PathVariable String shortName)  {
        return this.userService.fetchUserRoles(shortName);
    }

    @GetMapping("/getAllPermissionFunctions")
    @Operation(summary = "Daftar function untuk konfigurasi role")
    public UserRoleFunction[] getAllPermissionFunctions() {
        return this.userService.getAllPermissionFunctions();
    }
    @GetMapping("/fetchPoAUserRoles")
    @Operation(summary = "Daftar role dengan applicableForPOA=true")
    public UserRole[] fetchPoAUserRoles() {
        return this.userService.fetchPoAUserRoles();
    }

    @GetMapping("/fetchUserRoles")
    @Operation(summary = "Daftar role existing untuk pilihan pada profile individual")
    public UserRole[] fetchUserRoles() {
        return this.userService.fetchUserRoles();
    }
    @PostMapping("/create-user-role")
    @Operation(summary = "Buat definisi role baru", description = "Parameter form/query, bukan JSON: shortname, name, activationStatus=Active, "
            + "internal=false, applicableForPOA, userRoleFunctions[0].function.identFunction dan userRoleFunctions[0].accessLevel.identAccessLevel. "
            + "Pilih function/access level dari endpoint metadata. Tidak perlu dipanggil saat hanya memilih role existing pada create user.")
    public UserRole createUserRole(UserRole userRole)  {
        return this.userService.createUserRole(userRole);
    }
    @PutMapping("/update-user-role")
    @Operation(summary = "Update definisi role", description = "Menggunakan PUT. Parameter form/query, bukan JSON; sertakan identUserRole dan field/functions yang dipertahankan.")
    public UserRole updateUserRole(UserRole userRole) {
        return this.userService.updateUserRole(userRole);
    }
    @DeleteMapping("/delete-user-role")
    @Operation(summary = "Hapus role non-internal", description = "Kirim identUserRole sebagai parameter query. Role yang masih dipakai permission profile dapat ditolak oleh constraint database.")
    public void deleteUserRole(UserRole userRole)  {
        this.userService.deleteUserRole(userRole);
    }

    @GetMapping("/getAuthLevels")
    @Operation(summary = "Daftar authorization level", description = "Berbeda dari access level function.")
    public AuthLevel[] getAuthLevels() {
        return this.userService.getAuthLevels();
    }
    @GetMapping("/getAccessLevels")
    @Operation(summary = "Daftar access level function")
    public AccessLevel[] getAccessLevels()  {
        return this.userService.getAccessLevels();
    }
    @GetMapping("/fetchAuthorizedPermissionProfiles")
    @Operation(summary = "Permission profile milik user yang sedang login", description = "Bukan daftar seluruh permission profile dalam database.")
    public PermissionProfile[] fetchAuthorizedPermissionProfiles() {
        return this.userService.fetchPermissionProfilesFromAuthorizedUser();
    }
}
