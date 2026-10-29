package com.vito.akunkeuangan.controller;

import com.vito.akunkeuangan.convert.transaksikeuangan.TransaksiKeuanganConverter;
import com.vito.akunkeuangan.jpa.transaksikeuangan.TransaksiKeuanganPO;
import com.vito.akunkeuangan.model.transaksikeuangan.TransaksiKeuangan;
import com.vito.akunkeuangan.model.resolvers.BeanAssemblerFactory;
import com.vito.akunkeuangan.model.util.assembler.IBeanAssembler;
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
    @Autowired
    private TransaksiKeuanganConverter transaksiKeuanganConverter;
    @Autowired
    private BeanAssemblerFactory beanAssemblerFactory;

    @GetMapping("/lists")
    public ResponseEntity<Map<String, Object>> getAllCategoryByAkun(@RequestParam("idAkun") Long idAkunKeuangan, Principal principal) {
        List<TransaksiKeuanganPO> records = transaksiKeuanganService.fetchTransaksiKeuanganByIdAkun(idAkunKeuangan, principal);
        TransaksiKeuangan[] data = new TransaksiKeuangan[records.size()];
        IBeanAssembler assembler = beanAssemblerFactory.newInstance(4);
        for (int i = 0; i < records.size(); i++) {
            data[i] = (TransaksiKeuangan) assembler.assemble(records.get(i), 0);
        }
        Map<String, Object> response = new HashMap<>();
        response.put("IdAkun", idAkunKeuangan);
        response.put("data", data);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/detail")
    public ResponseEntity<Map<String, Object>> getTransaksiByIdCategory(@RequestParam("idAkun") Long idAkunKeuangan,
                                                                     @RequestParam("idTk") Long idTk, Principal principal) {
        Map<String, Object> response = new HashMap<>();
        response.put("IdAkun", idAkunKeuangan);
        response.put("data", toModel(transaksiKeuanganService.fetchTransaksiKeuanganByIdTransaksi(idAkunKeuangan, idTk, principal)));
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public TransaksiKeuangan createTransaksi(@RequestBody TransaksiKeuangan request, Principal principal) {
        return toModel(transaksiKeuanganService.createTransaksi(transaksiKeuanganConverter.convert(request)));
    }

    @PutMapping
    public TransaksiKeuangan updateTransaksi(@RequestBody TransaksiKeuangan request) {
        return toModel(transaksiKeuanganService.updateTransaksi(transaksiKeuanganConverter.convert(request)));
    }

    private TransaksiKeuangan toModel(TransaksiKeuanganPO record) {
        return (TransaksiKeuangan) beanAssemblerFactory.newInstance(4).assemble(record, 0);
    }
}
