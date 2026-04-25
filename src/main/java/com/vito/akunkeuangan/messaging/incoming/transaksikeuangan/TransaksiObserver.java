package com.vito.akunkeuangan.messaging.incoming.transaksikeuangan;

import com.vito.akun.xemp.generated.category.CategoryCreate;
import com.vito.akun.xemp.generated.transaksikeuangan.TransaksiDirection;
import com.vito.akun.xemp.generated.transaksikeuangan.TransaksiKeuanganCreate;
import com.vito.akun.xemp.utilis.XempUtils;
import com.vito.akunkeuangan.common.util.execption.AkunValidationException;
import com.vito.akunkeuangan.jpa.akunkeuangan.AkunKeuanganPO;
import com.vito.akunkeuangan.jpa.akunkeuangan.AkunKeuanganPersister;
import com.vito.akunkeuangan.jpa.cateogry.CategoryPO;
import com.vito.akunkeuangan.jpa.cateogry.CategoryPersister;
import com.vito.akunkeuangan.jpa.transaksikeuangan.TransaksiKeuanganPO;
import com.vito.akunkeuangan.kernel.resolver.MessageExtensionHelper;
import com.vito.akunkeuangan.messaging.incoming.AbstractXempMessageObserver;
import com.vito.akunkeuangan.messaging.incoming.XempMessageObserver;
import com.vito.akunkeuangan.messaging.incoming.xemp.IMessageRejectHandler;
import com.vito.akunkeuangan.persistence.audit.AkunLogger;
import com.vito.akunkeuangan.persistence.audit.DualLogger;
import com.vito.akunkeuangan.service.transaksikeuangan.TransaksiKeuanganService;
import com.vito.akunkeuangan.util.XcsdXempUtils;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.List;

@Component
public class TransaksiObserver extends AbstractXempMessageObserver<TransaksiKeuanganCreate> implements XempMessageObserver<TransaksiKeuanganCreate> {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(TransaksiObserver.class);
    @Autowired
    AkunKeuanganPersister akunKeuanganPersister;
    @Autowired
    CategoryPersister categoryPersister;
    @Autowired
    TransaksiKeuanganService transaksiKeuanganService;
    List<CategoryPO> categoryTemp;
    @Autowired
    private AkunLogger akunLogger;
    @Autowired
    private IMessageRejectHandler<TransaksiKeuanganCreate> messageRejectHandler;
    @Autowired
    private MessageExtensionHelper messageExtensionHelper;
    public void observe(TransaksiKeuanganCreate msg) {
        log.debug("TransaksiKeuangan {}", msg.toString());
        AkunKeuanganPO akun = akunKeuanganPersister.fetchAkunKeuangansByAccountIdentifiers(msg.getTransaksiKeuangan().getAccountNumber());
        Long idCategory;
        if (akun != null) {
            idCategory = findCategory(msg, akun.getEntityIdent(),akun);
            if (idCategory != null) {
                TransaksiKeuanganPO transaksiKeuanganPO = new TransaksiKeuanganPO();
                transaksiKeuanganPO.setIdAkunKeuangan(akun.getId());
                transaksiKeuanganPO.setName(msg.getTransaksiKeuangan().getName());
                transaksiKeuanganPO.setDescription(msg.getTransaksiKeuangan().getDescription());
                transaksiKeuanganPO.setJenis(msg.getTransaksiKeuangan().getTransaksiDirection() == TransaksiDirection.CREDIT ? BigDecimal.ONE : BigDecimal.valueOf(2));
                transaksiKeuanganPO.setCategory(createCategoryRequest(idCategory));
                LocalDate transactionDate = XcsdXempUtils.toLocalDate(msg.getTransaksiKeuangan().getTransactionDate());
                transaksiKeuanganPO.setTransactionDate(Timestamp.valueOf(transactionDate.atStartOfDay()));
                transaksiKeuanganPO.setExternalreference(msg.getTransaksiKeuangan().getExternalReference());
                transaksiKeuanganPO.setNominal(XempUtils.toBigDecimal(msg.getTransaksiKeuangan().getAmmount()));
                this.transaksiKeuanganService.createTransaksi(transaksiKeuanganPO);
                log.debug("Finished Add TransaksiKeuangan");
                this.messageExtensionHelper.processExtensionInformation(msg.getFileUploadDetails());
            } else {
                log.warn("Didnt Found any Category {} for AccountNumber {}", msg.getTransaksiKeuangan().getCategoryName(), msg.getTransaksiKeuangan().getAccountNumber());
                this.assertNotNull(idCategory,
                        "Expected to find Catgory but was not found! Cannot create Transaksi " + msg.getTransaksiKeuangan().getCategoryName());
            }
        } else {
            log.warn("Didnt Found any AccountNumber {}", msg.getTransaksiKeuangan().getAccountNumber());
            this.assertNotNull(akun,
                    "Expected to find AccountNumber but was not found! Cannot create Transaksi " + msg.getTransaksiKeuangan().getAccountNumber());
        }
    }

    private CategoryPO addNewCategory(String CategoryName, int Direction, Long idAkun,AkunKeuanganPO akunKeuanganPO) {
        CategoryPO newCategory = new CategoryPO();
        newCategory.setCategory_name(CategoryName);
        newCategory.setCategory_type(BigDecimal.valueOf((long) Direction));
        newCategory.setAkunKeuangan(akunKeuanganPO);
        return categoryPersister.create(newCategory);
    }

    private Long findCategory(TransaksiKeuanganCreate msg, Long idAkun,AkunKeuanganPO akunKeuanganPO) {
        this.categoryTemp = categoryPersister.findCategoryKeuanganByAkunKeuanganBypass(idAkun);
        String targetCategoryName = msg.getTransaksiKeuangan().getCategoryName();
        int targetDirectionCategory = msg.getTransaksiKeuangan().getTransaksiDirection() == TransaksiDirection.CREDIT ? 1 : 2;
        boolean exists = this.categoryTemp.stream()
                .anyMatch(c -> c.getCategory_type() != null
                        && (c.getCategory_type().intValue() == targetDirectionCategory)
                        && targetCategoryName.equalsIgnoreCase(c.getCategory_name()));
        if (!exists) {
            log.info("Add New Category");
            addNewCategory(targetCategoryName, targetDirectionCategory, idAkun,akunKeuanganPO);
            log.info("Refresh CategoryTemp");
            this.categoryTemp = categoryPersister.findCategoryKeuanganByAkunKeuanganBypass(idAkun);
        }
        return this.categoryTemp.stream()
                .filter(c -> c.getCategory_type() != null
                        && c.getCategory_type().intValue() == targetDirectionCategory
                        && targetCategoryName.equalsIgnoreCase(c.getCategory_name()))
                .map(CategoryPO::getId)
                .findFirst()
                .orElse(null);
    }

    private CategoryPO createCategoryRequest(Long idCategory) {
        CategoryPO newCategory = new CategoryPO();
        newCategory.setId(idCategory);
        return newCategory;
    }

    private void assertNotNull(Object object, String message) {
        if (object == null) {
            throw new AkunValidationException(message);
        }
    }

    public boolean shouldRetryBeforeHandlingError(TransaksiKeuanganCreate observable, Exception exception) {
        return true;
    }

    public void handleError(TransaksiKeuanganCreate message, Exception e) {
        try {
            if (message.hasFileUploadDetails()) {
                this.messageRejectHandler.rejectMessage(message, e);
            }
        } catch (Exception var4) {
            DualLogger.of(this.akunLogger, log).logError("rejected.incoming.message.response.failed",var4);
        }

    }
}
