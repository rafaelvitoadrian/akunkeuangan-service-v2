package com.vito.akunkeuangan.messaging.outgoing.replication.replicators;

import com.vito.akun.messages.CategoryAkunMsg;
import com.vito.akun.xemp.generated.akunkeuangan.AkunKeuangan;
import com.vito.akun.xemp.generated.akunkeuangan.AkunKeuanganCreatedOrUpdated;
import com.vito.akun.xemp.generated.base.CRUDAction;
import com.vito.akun.xemp.generated.category.Category;
import com.vito.akun.xemp.generated.category.CategoryCreatedOrUpdated;
import com.vito.akun.xemp.generated.category.CategoryDirection;
import com.vito.akun.xemp.utilis.XempUtils;
import com.vito.akunkeuangan.jpa.akunkeuangan.AkunKeuanganPO;
import com.vito.akunkeuangan.jpa.akunkeuangan.AkunKeuanganPersister;
import com.vito.akunkeuangan.jpa.cateogry.CategoryPO;
import com.vito.akunkeuangan.jpa.cateogry.CategoryPersister;
import com.vito.akunkeuangan.jpa.replication.BusinessEntityReplicationRequest;
import com.vito.akunkeuangan.messaging.outgoing.OutgoingMessageSender;
import com.vito.akunkeuangan.persistence.crud.Crud;
import com.vito.vcip.messages.RefDataObjectMsg;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class CategoryReplicator extends DeleteNcipReplicator{
    @Generated
    private static final Logger log = LoggerFactory.getLogger(CategoryReplicator.class);
    @Autowired
    private CategoryPersister persister;
    @Autowired
    private OutgoingMessageSender outgoingMessageSender;
    @EventListener
    public void replicate(BusinessEntityReplicationRequest request) {
        if (!request.getEntityClass().equals(CategoryPO.class)) {
            return;
        }

        if (request.getAction() == Crud.DELETE) {
            this.handleDelete(request);
        } else {
            CategoryPO categoryPO = (CategoryPO) this.persister.findByPrimaryKey(request.getId());
            if(categoryPO != null){
                Category categoryXemp = this.toCategoryXemp(categoryPO);
                CategoryCreatedOrUpdated categoryCreatedOrUpdated = new CategoryCreatedOrUpdated();
                categoryCreatedOrUpdated.setCategory(categoryXemp);
                categoryCreatedOrUpdated.setAction(CRUDAction.CREATE);
                categoryCreatedOrUpdated.setHeader(this.getHeaderGenerator().generate());
                this.outgoingMessageSender.encodeAndSendRefData(categoryCreatedOrUpdated);
            }
        }
    }

    protected Category toCategoryXemp(CategoryPO categoryPO) {
        Category category = new Category();
        if (categoryPO.getCategory_type().equals(BigDecimal.ONE)){
            category.setCategoryDirection(CategoryDirection.CREDIT);
        }else{
            category.setCategoryDirection(CategoryDirection.DEBIT);
        }
        category.setCategoryName(categoryPO.getCategory_name());
        category.setAccountNumber(categoryPO.getAkunKeuangan().getAccountNumber());
        return category;
    }
    public Class<? extends RefDataObjectMsg> handles() {
        return CategoryAkunMsg.class;
    }
}
