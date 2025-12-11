package com.example.tx;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ParentService3 {
    private static final Logger log = LoggerFactory.getLogger(ParentService3.class);
    private final TxLogRepository txLogRepository;

    public ParentService3(TxLogRepository txLogRepository) {
        this.txLogRepository = txLogRepository;
    }

    @Transactional
    public void parent() {
        txLogRepository.log("test3", "A", "parent started");
        try {
            child();
        } catch (Exception e) {
            log.warn("[test3] child exception swallowed", e);
            txLogRepository.log("test3", "catch", "caught: " + e.getMessage());
        }
        txLogRepository.log("test3", "B", "parent finished");
    }

    public void child() {
        txLogRepository.log("test3", "C", "child called inside same class, no @Transactional on child");
        throw new RuntimeException("[test3] child failed");
    }
}
