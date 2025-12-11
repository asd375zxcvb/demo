package com.example.tx;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ParentService2 {
    private static final Logger log = LoggerFactory.getLogger(ParentService2.class);
    private final TxLogRepository txLogRepository;
    private final ChildService2 childService2;

    public ParentService2(TxLogRepository txLogRepository, ChildService2 childService2) {
        this.txLogRepository = txLogRepository;
        this.childService2 = childService2;
    }

    @Transactional
    public void parent() {
        txLogRepository.log("test2", "A", "parent started");
        try {
            childService2.child();
        } catch (Exception e) {
            log.warn("[test2] child exception swallowed", e);
            txLogRepository.log("test2", "catch", "caught: " + e.getMessage());
        }
        txLogRepository.log("test2", "B", "parent finished");
    }
}
