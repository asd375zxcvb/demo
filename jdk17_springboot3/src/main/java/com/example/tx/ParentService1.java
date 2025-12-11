package com.example.tx;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.jooq.DSLContext;
import static com.example.tx.jooq.TxTables.TX_LOG;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
public class ParentService1 {
    private static final Logger log = LoggerFactory.getLogger(ParentService1.class);
    private final DSLContext dsl;
    private final ChildService1 childService1;

    public ParentService1(DSLContext dsl, ChildService1 childService1) {
        this.dsl = dsl;
        this.childService1 = childService1;
    }

    @Transactional
    public void parent() {
        dsl.insertInto(TX_LOG)
                .columns(TX_LOG.ID, TX_LOG.TEST_CASE, TX_LOG.STEP, TX_LOG.DETAIL)
                .values(UUID.randomUUID().toString(), "test1", "A", "parent started")
                .execute();
        try {
            childService1.child();
        } catch (Exception e) {
            log.warn("[test1] child exception swallowed", e);
        }
        dsl.insertInto(TX_LOG)
                .columns(TX_LOG.ID, TX_LOG.TEST_CASE, TX_LOG.STEP, TX_LOG.DETAIL)
                .values(UUID.randomUUID().toString(), "test1", "B", "parent finished")
                .execute();
    }
}
