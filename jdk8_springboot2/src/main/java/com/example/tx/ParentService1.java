package com.example.tx;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ParentService1 {
    private static final Logger log = LoggerFactory.getLogger(ParentService1.class);
    private final TxLogRepository txLogRepository;
    private final ChildService1 childService1;

    public ParentService1(TxLogRepository txLogRepository, ChildService1 childService1) {
        this.txLogRepository = txLogRepository;
        this.childService1 = childService1;
    }

    @Transactional
    public void parent() {
        txLogRepository.log("test1", "A", "parent started");
        try {
            childService1.child();
        } catch (Exception e) {
            log.warn("[test1] child exception swallowed", e);
            txLogRepository.log("test1", "catch", "caught: " + e.getMessage());
        }
        txLogRepository.log("test1", "B", "parent finished");
    }
}
