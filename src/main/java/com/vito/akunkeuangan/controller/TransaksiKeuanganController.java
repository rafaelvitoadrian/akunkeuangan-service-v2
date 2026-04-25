package com.vito.akunkeuangan.controller;

import com.vito.akunkeuangan.jpa.transaksikeuangan.TransaksiKeuanganPO;
import com.vito.akunkeuangan.service.transaksikeuangan.TransaksiKeuanganService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/transaksikeuangan")
public class TransaksiKeuanganController {
    @Autowired
    private TransaksiKeuanganService transaksiKeuanganService;
//    @GetMapping("/lists")
//    public List<TransaksiKeuanganPO> getAllCategoryByAkun(@RequestParam("idAkun") Long idAkunKeuangan, Principal principal) {
//        return transaksiKeuanganService.fetchTransaksiKeuanganByIdAkun(idAkunKeuangan, principal);
//    }

    @GetMapping("/lists")
    public ResponseEntity<Map<String, Object>> getAllCategoryByAkun(@RequestParam("idAkun") Long idAkunKeuangan, Principal principal) {
        Map<String, Object> response = new HashMap<>();
        response.put("IdAkun",idAkunKeuangan);
        response.put("data", transaksiKeuanganService.fetchTransaksiKeuanganByIdAkun(idAkunKeuangan, principal));

        return ResponseEntity.ok(response);
    }
//    @GetMapping("/detail")
//    public TransaksiKeuanganPO getTransaksiByIdCategory(@RequestParam("idAkun") Long idAkunKeuangan,
//                                              @RequestParam("idTk") Long idTk,Principal principal) {
//        return transaksiKeuanganService.fetchTransaksiKeuanganByIdTransaksi(idAkunKeuangan, idTk,principal);
//    }

    @GetMapping("/detail")
    public ResponseEntity<Map<String, Object>> getTransaksiByIdCategory(@RequestParam("idAkun") Long idAkunKeuangan,
                                                        @RequestParam("idTk") Long idTk,Principal principal) {
        Map<String, Object> response = new HashMap<>();
        response.put("IdAkun",idAkunKeuangan);
        response.put("data", transaksiKeuanganService.fetchTransaksiKeuanganByIdTransaksi(idAkunKeuangan, idTk,principal));

        return ResponseEntity.ok(response);
    }

    @PostMapping
    public TransaksiKeuanganPO createTransaksi(@RequestBody TransaksiKeuanganPO transaksiKeuanganPO,Principal principal) {
        return transaksiKeuanganService.createTransaksi(transaksiKeuanganPO);
    }

    @PutMapping
    public TransaksiKeuanganPO updateTransaksi(@RequestBody TransaksiKeuanganPO transaksiKeuanganPO) {
        return transaksiKeuanganService.updateTransaksi(transaksiKeuanganPO);
    }
}
