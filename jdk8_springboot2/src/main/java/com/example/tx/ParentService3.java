package com.example.tx;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.jooq.DSLContext;
import static com.example.tx.jooq.TxTables.TX_LOG;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ParentService3 {
    private static final Logger log = LoggerFactory.getLogger(ParentService3.class);
    private final DSLContext dsl;

    public ParentService3(DSLContext dsl) {
        this.dsl = dsl;
    }

    @Transactional
    public void parent() {
        dsl.insertInto(TX_LOG)
                .columns(TX_LOG.ID, TX_LOG.TEST_CASE, TX_LOG.STEP, TX_LOG.DETAIL)
                .values(UUID.randomUUID().toString(), "test3", "A", "parent started")
                .execute();
        try {
            child();
        } catch (Exception e) {
            log.warn("[test3] child exception swallowed", e);
        }
        dsl.insertInto(TX_LOG)
                .columns(TX_LOG.ID, TX_LOG.TEST_CASE, TX_LOG.STEP, TX_LOG.DETAIL)
                .values(UUID.randomUUID().toString(), "test3", "B", "parent finished")
                .execute();
    }

    public void child() {
        dsl.insertInto(TX_LOG)
                .columns(TX_LOG.ID, TX_LOG.TEST_CASE, TX_LOG.STEP, TX_LOG.DETAIL)
                .values(UUID.randomUUID().toString(), "test3", "C", "child called inside same class, no @Transactional on child")
                .execute();
        throw new RuntimeException("[test3] child failed");
    }
}
