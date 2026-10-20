# Swagger user dan hak akses

Swagger UI: http://localhost:9090/swagger-ui.html
OpenAPI JSON: http://localhost:9090/v3/api-docs

Login melalui POST /api/v1/user/loginv2 dengan parameter email dan password, lalu masukkan token ke Authorize (tanpa awalan Bearer).

## Create user dengan profile individual

1. GET /api/v2/user/fetchUserRoles untuk memilih role existing.
2. POST /api/v2/user, pilih contoh `Individual + Administration` di Swagger.
3. Ganti username/email/nama/password contoh; ID role harus sesuai database Anda.
4. Kirim permissionProfiles ber-ID 0 beserta userRoles. Backend membuat profile individual, mengisi pemilik, lalu menyimpan assignment dalam transaksi create user.
5. Verifikasi GET /api/v2/user/{id}: profile, owner, dan role harus sesuai.

```json
{
  "name": "GANTENG_BARU",
  "email": "GANTENG_BARU",
  "username": "GANTENG_BARU",
  "password": "ganti-password-awal",
  "lifecycleEntity": {"activationType": {"identActivationType": 1}},
  "permissionProfiles": [{
    "identPermissionProfile": 0,
    "userRoles": [{
      "identUserRole": 12,
      "shortname": "Administration",
      "name": "Administration",
      "activationStatus": "Active"
    }]
  }]
}
```

Tidak perlu POST create-permission-profile atau create-user-role untuk alur ini. Role 12 adalah contoh Administration di database pengujian. Nama profile diisi backend, mengikuti implementasi createIndividualProfile; bukan field bebas yang dijamin dipertahankan dari request.

Untuk profile shared existing, kirim permissionProfiles dengan ID profile yang sudah ada. ID 74 pada contoh Swagger perlu diganti sesuai database.

## Binding dan lifecycle

POST/PUT user menerima JSON. Endpoint write role/profile terpisah menggunakan parameter form/query, bukan JSON. Update role sekarang memakai PUT /api/v2/user/update-user-role; delete role memakai DELETE /api/v2/user/delete-user-role?identUserRole=ID.

Status user: Active=1, Deactivated=2, Suspended=4, Inactive=5. Update memerlukan lifecycleEntity.identEntity. Deactivated tidak otomatis memenuhi syarat delete: DELETE user mengikuti aturan revision state dan tanggal efektivitas. Change-password tidak tersedia di UserController saat dokumentasi ini diperbarui.

GET getAuthLevels berbeda dari GET getAccessLevels. GET fetchPoAUserRoles hanya role PoA. GET fetchAuthorizedPermissionProfiles hanya profile user login, bukan seluruh profile.

Build dan restart backend diperlukan setelah menambahkan dependency/config Swagger. Halaman dokumentasi diizinkan tanpa JWT; endpoint bisnis tetap mengikuti autentikasi yang ada.
