package com.example.tx;

import org.springframework.stereotype.Service;

@Service
public class ChildService2 {
    private final TxLogRepository txLogRepository;

    public ChildService2(TxLogRepository txLogRepository) {
        this.txLogRepository = txLogRepository;
    }

    public void child() {
        txLogRepository.log("test2", "C", "child without @Transactional");
        throw new RuntimeException("[test2] child failed");
    }
}
