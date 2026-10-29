package com.vito.akunkeuangan.controller;

import com.vito.akunkeuangan.jpa.akunkeuangan.AkunKeuanganPO;
import com.vito.akunkeuangan.convert.akunkeuangan.AkunKeuanganConverter;
import com.vito.akunkeuangan.jpa.akunkeuangan.AkunKeuanganPersister;
import com.vito.akunkeuangan.jpa.user.UserPO;
import com.vito.akunkeuangan.kernel.validation.Validate;
import com.vito.akunkeuangan.model.akunkeuangan.AkunKeuangan;
import com.vito.akunkeuangan.model.resolvers.BeanAssemblerFactory;
import com.vito.akunkeuangan.model.users.Users;
import com.vito.akunkeuangan.model.util.assembler.IBeanAssembler;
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
    @Autowired
    private BeanAssemblerFactory beanAssemblerFactory;
    public AkunKeuanganController() {

    }

//    @GetMapping
//    public Object[] getAll(Principal principal) {
//        return new List[]{akunKeuanganPersister.fetchAkunKeuangans(principal.getName())};
//    }
//
//    @GetMapping
//    public ResponseEntity<Map<String, Object>> getAll(Principal principal) {
//        Map<String, Object> response = new HashMap<>();
//        response.put("data", akunKeuanganPersister.fetchAkunKeuangans(principal.getName()));
//
//        return ResponseEntity.ok(response);
////        return new List[]{akunKeuanganPersister.fetchAkunKeuangans(principal.getName())};
//    }

    @GetMapping
    public AkunKeuangan[] getAll(Principal principal) {
        AkunKeuanganPO[] akunKeuanganPO = akunKeuanganPersister.fetchAkunKeuangans(principal.getName());
        AkunKeuangan[] res = new AkunKeuangan[akunKeuanganPO.length];
        IBeanAssembler assembler = this.beanAssemblerFactory.newInstance(4);
        for(int i = 0; i < akunKeuanganPO.length; ++i) {
            AkunKeuanganPO akunKeuangan = akunKeuanganPO[i];
            res[i] = (AkunKeuangan)assembler.assemble(akunKeuangan, 0);
        }
        return res;
    }


    @GetMapping(value = "/{id}")
    public AkunKeuangan getById(@PathVariable Long id, Principal principal) {
        return (AkunKeuangan)this.beanAssemblerFactory.newInstance(4).assemble(akunKeuanganPersister.findById(id), 0);
    }

    @GetMapping(value = "/test",produces = "application/xml")
    public String test(Principal principal) {
        return principal.getName();
    }

    @PostMapping
    public AkunKeuangan create(@RequestBody AkunKeuangan request, Principal principal) {
        request.setAccountNumber(accountIdentifierGenerator.createAccountNumber(request));
        AkunKeuanganPO hasil = akunKeuanganConverter.convert(request);
//        hasil = akunKeuanganPersister.createAkunKeuangan(hasil);
//        hasil = akunKeuanganService.createAkun(hasil);
//        return ResponseEntity.ok(hasil);
        return (AkunKeuangan)this.beanAssemblerFactory.newInstance(4).assemble( akunKeuanganService.createAkun(hasil), 0);
    }

    @PutMapping
    public AkunKeuangan update(@RequestBody AkunKeuangan request) {
        AkunKeuanganPO hasil = akunKeuanganConverter.convert(request);
        hasil = akunKeuanganConverter.resolveAccountNumber(hasil);
        hasil = akunKeuanganPersister.updateAkunKeuangan(hasil);
        return (AkunKeuangan)this.beanAssemblerFactory.newInstance(4).assemble(hasil, 0);
    }


}
