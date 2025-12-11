package com.example.tx;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ChildService1 {
    private final TxLogRepository txLogRepository;

    public ChildService1(TxLogRepository txLogRepository) {
        this.txLogRepository = txLogRepository;
    }

    @Transactional
    public void child() {
        txLogRepository.log("test1", "C", "child in its own @Transactional");
        throw new RuntimeException("[test1] child failed");
    }
}
