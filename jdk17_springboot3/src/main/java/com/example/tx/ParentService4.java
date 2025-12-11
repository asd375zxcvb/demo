package com.example.tx;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.jooq.DSLContext;
import static com.example.tx.jooq.TxTables.TX_LOG;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ParentService4 {
    private static final Logger log = LoggerFactory.getLogger(ParentService4.class);
    private final DSLContext dsl;

    public ParentService4(DSLContext dsl) {
        this.dsl = dsl;
    }

    @Transactional
    public void parent() {
        dsl.insertInto(TX_LOG)
                .columns(TX_LOG.ID, TX_LOG.TEST_CASE, TX_LOG.STEP, TX_LOG.DETAIL)
                .values(UUID.randomUUID().toString(), "test4", "A", "parent started")
                .execute();
        try {
            child();
        } catch (Exception e) {
            log.warn("[test4] child exception swallowed", e);
        }
        dsl.insertInto(TX_LOG)
                .columns(TX_LOG.ID, TX_LOG.TEST_CASE, TX_LOG.STEP, TX_LOG.DETAIL)
                .values(UUID.randomUUID().toString(), "test4", "B", "parent finished")
                .execute();
    }

    @Transactional
    public void child() {
        dsl.insertInto(TX_LOG)
                .columns(TX_LOG.ID, TX_LOG.TEST_CASE, TX_LOG.STEP, TX_LOG.DETAIL)
                .values(UUID.randomUUID().toString(), "test4", "C", "child annotated but called internally (proxy not used)")
                .execute();
        throw new RuntimeException("[test4] child failed");
    }
}
