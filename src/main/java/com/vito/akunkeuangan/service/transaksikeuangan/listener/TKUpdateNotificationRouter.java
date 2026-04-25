package com.vito.akunkeuangan.service.transaksikeuangan.listener;

import java.util.Arrays;
import java.util.Arrays;
import java.util.stream.Stream;
import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
//import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;

import com.vito.akunkeuangan.jpa.transaksikeuangan.TransaksiKeuanganPO;
import com.vito.akunkeuangan.persistence.audit.AkunLogger;
import com.vito.akunkeuangan.server.asynchronous.AsyncExecutor;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class TKUpdateNotificationRouter {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(TKUpdateNotificationRouter.class);
    private int noOfWorkers = 10 + 1;
    private final SettlementInstructionToDistributionMapper settlementInstructionToDistributionMapper;
    private final SIUpdateWorker[] workers;
    @Autowired
    private AsyncExecutor executor;
    @Autowired
    private AkunLogger akunLogger;
    SIUpdateWorkerFactory workerFactory;

    public TKUpdateNotificationRouter() {
        this.settlementInstructionToDistributionMapper = new SettlementInstructionToDistributionMapper(this.noOfWorkers);
        this.workers = new SIUpdateWorker[this.noOfWorkers];
        this.workerFactory = new SIUpdateWorkerFactory();
    }

    @PostConstruct
    public void init() {
        this.workerFactory.init(this.akunLogger);

        for(int idx = 0; idx < this.noOfWorkers; ++idx) {
            this.workers[idx] = this.workerFactory.create(idx);
            this.executor.runInNewThread(this.workers[idx], this.workers[idx].getName());
        }

    }

    @PreDestroy
    public void destroy() {
        Stream.of(this.workers).forEach(SIUpdateWorker::shutDown);
    }

    public void route(TransaksiKeuanganPO transaksiKeuanganPO) {
        this.getWorker(transaksiKeuanganPO).enqueue(transaksiKeuanganPO);
    }

    private SIUpdateWorker getWorker(TransaksiKeuanganPO si) {
        return this.workers[this.settlementInstructionToDistributionMapper.map(si)];
    }

    public void clearWorkersQueue() {
        Stream.of(this.workers).forEach(SIUpdateWorker::clearQueue);
    }

//    public long getTotalFailedNotifications() {
//        return (Long) Arrays.stream(this.workers).map(SIUpdateWorker::getFailedNotifications).reduce(0L, Long::sum);
//    }

    @Generated
    public int getNoOfWorkers() {
        return this.noOfWorkers;
    }

    public static class SIUpdateWorkerFactory {
        private AkunLogger akunLogger;

        public SIUpdateWorkerFactory() {
        }

        public SIUpdateWorker create(int index) {
            return new SIUpdateWorker(index, this.akunLogger);
        }

        public void init(AkunLogger akunLogger) {
            this.akunLogger = akunLogger;
        }
    }
}
