package com.example.tx;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ParentService4 {
    private static final Logger log = LoggerFactory.getLogger(ParentService4.class);
    private final TxLogRepository txLogRepository;

    public ParentService4(TxLogRepository txLogRepository) {
        this.txLogRepository = txLogRepository;
    }

    @Transactional
    public void parent() {
        txLogRepository.log("test4", "A", "parent started");
        try {
            child();
        } catch (Exception e) {
            log.warn("[test4] child exception swallowed", e);
            txLogRepository.log("test4", "catch", "caught: " + e.getMessage());
        }
        txLogRepository.log("test4", "B", "parent finished");
    }

    @Transactional
    public void child() {
        txLogRepository.log("test4", "C", "child annotated but called internally (proxy not used)");
        throw new RuntimeException("[test4] child failed");
    }
}
