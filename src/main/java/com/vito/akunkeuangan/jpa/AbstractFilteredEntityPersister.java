package com.vito.akunkeuangan.jpa;

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;

import com.vito.akunkeuangan.jpa.query.QueryWithParameters;
import com.vito.akunkeuangan.jpa.system.EntityObject;
import org.hibernate.Criteria;

public abstract class AbstractFilteredEntityPersister<C extends EntityObject> extends AbstractEntityJPAPersister<C> {
    public static final String IDENT_AUTH_STAKEHOLDER = "identAuthStakeholder";
    public static final String IDENT_AUTH_STAKEHOLDER_PARAM = ":identAuthStakeholder";
    public static final String IDENT_AUTH_PARTICIPANTINVESTOR = "identAuthParticipantInvestor";
    public static final String IDENT_AUTH_PARTICIPANTINVESTOR_PARAM = ":identAuthParticipantInvestor";

    public AbstractFilteredEntityPersister(EntityManager em) {
        super(em);
    }

    public TypedQuery<C> createFilteredQuery(String s) {
//        if (ExecutingContext.get() != null && !this.runningAsCSD()) {
//            TypedQuery<C> query = this.createDynamicQuery(this.addFilterQuery(s));
//            this.setFilterParameters(query);
//            return query;
//        } else {
            return this.createDynamicQuery(s);
//        }
    }

    public TypedQuery<C> createFilteredQuery(QueryWithParameters queryWithParameters) {
//        if (this.runningAsCSD()) {
            return this.createDynamicQuery(queryWithParameters);
//        } else {
//            TypedQuery<C> query = this.createDynamicQuery(this.addFilterQuery(queryWithParameters.getQuery().toString()));
//            Iterator var3 = queryWithParameters.getParameters().iterator();
//
//            while(var3.hasNext()) {
//                Parameter p = (Parameter)var3.next();
//                query.setParameter(p.getName(), p.getValue());
//            }

//            this.setFilterParameters(query);
//            return query;
//        }
    }

    protected void setFilterParameters(TypedQuery<C> query) {
//        this.setParticipantParameter(query);
//        this.setInvestorParameter(query);
    }

//    public void setInvestorParameter(TypedQuery<C> query) {
//        query.setParameter("identAuthParticipantInvestor", ExecutingContext.get().runningAs().effectiveStakeholder().getParticipantInvestor() != null ? ExecutingContext.get().runningAs().effectiveStakeholder().getParticipantInvestor().getIdentStakeholder() : null);
//    }
//
//    public void setParticipantParameter(TypedQuery<C> query) {
//        query.setParameter("identAuthStakeholder", ExecutingContext.get().runningAs().effectiveStakeholder().getIdentStakeholder());
//    }
//
//    private boolean runningAsCSD() {
//        return ExecutingContext.get().isRunningAsSystem() || ExecutingContext.get().runningAs().effectiveStakeholder().isCsd();
//    }

    protected abstract String addFilterQuery(String var1);

    protected List<C> executeCritera(Criteria criteria) {
        return criteria.list();
    }
}
