package com.vito.akunkeuangan.messaging.incoming.category;

import com.vito.akun.xemp.generated.akunkeuangan.AkunKeuanganCreate;
import com.vito.akun.xemp.generated.category.CategoryCreate;
import com.vito.akun.xemp.generated.category.CategoryDirection;
import com.vito.akunkeuangan.common.util.execption.AkunValidationException;
import com.vito.akunkeuangan.jpa.akunkeuangan.AkunKeuanganPO;
import com.vito.akunkeuangan.jpa.akunkeuangan.AkunKeuanganPersister;
import com.vito.akunkeuangan.jpa.cateogry.CategoryPO;
import com.vito.akunkeuangan.kernel.resolver.MessageExtensionHelper;
import com.vito.akunkeuangan.messaging.incoming.AbstractXempMessageObserver;
import com.vito.akunkeuangan.messaging.incoming.XempMessageObserver;
import com.vito.akunkeuangan.messaging.incoming.xemp.IMessageRejectHandler;
import com.vito.akunkeuangan.persistence.audit.AkunLogger;
import com.vito.akunkeuangan.persistence.audit.DualLogger;
import com.vito.akunkeuangan.service.category.CategoryService;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
@Component
public class CategoryObserver extends AbstractXempMessageObserver<CategoryCreate> implements XempMessageObserver<CategoryCreate> {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(CategoryObserver.class);
    @Autowired
    private MessageExtensionHelper messageExtensionHelper;
    @Autowired
    private CategoryService categoryService;
    @Autowired
    private AkunKeuanganPersister akunKeuanganPersister;
    @Autowired
    private AkunLogger akunLogger;
    @Autowired
    private IMessageRejectHandler<CategoryCreate> messageRejectHandler;
    @Override
    public void observe(CategoryCreate msg) {
        CategoryPO categoryPO = new CategoryPO();
        categoryPO.setCategory_name(msg.getCategory().getCategoryName());
        if (msg.getCategory().getCategoryDirection() == CategoryDirection.CREDIT){
            categoryPO.setCategory_type(BigDecimal.ONE);
        }else{
            categoryPO.setCategory_type(BigDecimal.valueOf(2));
        }

        AkunKeuanganPO akunKeuanganPO = akunKeuanganPersister.fetchAkunKeuangansByAccountIdentifiers(msg.getCategory().getAccountNumber());
        if (akunKeuanganPO != null){
            categoryPO.setAkunKeuangan(akunKeuanganPO);
        }else{
            this.assertNotNull(akunKeuanganPO,
                    "Expected to find AccountNumber but was not found! Cannot create Category " + msg.getCategory().getAccountNumber());
        }

        categoryService.createCategory(categoryPO);
        log.debug("{} Become Effective {}",msg.toString(), LocalDate.now());
        this.messageExtensionHelper.processExtensionInformation(msg.getFileUploadDetails());
    }

    private void assertNotNull(Object object, String message) {
        if (object == null) {
            throw new AkunValidationException(message);
        }
    }

    public void handleError(CategoryCreate message, Exception e) {
        try {
            if (message.hasFileUploadDetails()) {
                this.messageRejectHandler.rejectMessage(message, e);
            }
        } catch (Exception var4) {
            DualLogger.of(this.akunLogger, log).logError("rejected.incoming.message.response.failed",var4);
        }

    }

}