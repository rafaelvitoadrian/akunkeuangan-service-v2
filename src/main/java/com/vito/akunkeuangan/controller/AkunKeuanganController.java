package com.vito.akunkeuangan.controller;

import com.vito.akunkeuangan.jpa.akunkeuangan.AkunKeuanganPO;
import com.vito.akunkeuangan.convert.akunkeuangan.AkunKeuanganConverter;
import com.vito.akunkeuangan.jpa.akunkeuangan.AkunKeuanganPersister;
import com.vito.akunkeuangan.kernel.validation.Validate;
import com.vito.akunkeuangan.model.akunkeuangan.AkunKeuangan;
import com.vito.akunkeuangan.service.akunkeuangan.AccountIdentifierGenerator;
import com.vito.akunkeuangan.service.akunkeuangan.AkunKeuanganCreatePreValidator;
import com.vito.akunkeuangan.service.akunkeuangan.AkunKeuanganService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/akunkeuangan")
public class AkunKeuanganController {

    @Autowired
    private AkunKeuanganPersister akunKeuanganPersister;
    @Autowired
    private AkunKeuanganConverter akunKeuanganConverter;
    @Autowired
    private AccountIdentifierGenerator accountIdentifierGenerator;
    @Autowired
    private AkunKeuanganService akunKeuanganService;
    public AkunKeuanganController() {

    }

//    @GetMapping
//    public Object[] getAll(Principal principal) {
//        return new List[]{akunKeuanganPersister.fetchAkunKeuangans(principal.getName())};
//    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> getAll(Principal principal) {
        Map<String, Object> response = new HashMap<>();
        response.put("data", akunKeuanganPersister.fetchAkunKeuangans(principal.getName()));

        return ResponseEntity.ok(response);
//        return new List[]{akunKeuanganPersister.fetchAkunKeuangans(principal.getName())};
    }


    @GetMapping(value = "/{id}")
    public AkunKeuanganPO getById(@PathVariable Long id, Principal principal) {
        return akunKeuanganPersister.findById(id);
    }

    @GetMapping(value = "/test",produces = "application/xml")
    public String test(Principal principal) {
        return principal.getName();
    }

    @PostMapping
    public ResponseEntity<Object> create(@RequestBody AkunKeuangan request, Principal principal) {
        request.setAccountNumber(accountIdentifierGenerator.createAccountNumber(request));
        AkunKeuanganPO hasil = akunKeuanganConverter.convert(request);
//        hasil = akunKeuanganPersister.createAkunKeuangan(hasil);
        hasil = akunKeuanganService.createAkun(hasil);
        return ResponseEntity.ok(hasil);
    }

    @PutMapping
    public ResponseEntity<Object> update(@RequestBody AkunKeuangan request) {
        AkunKeuanganPO hasil = akunKeuanganConverter.convert(request);
        hasil = akunKeuanganConverter.resolveAccountNumber(hasil);
        hasil = akunKeuanganPersister.updateAkunKeuangan(hasil);
        return ResponseEntity.ok(hasil);
    }


}
