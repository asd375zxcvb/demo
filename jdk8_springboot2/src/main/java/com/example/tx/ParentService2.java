package com.example.tx;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.jooq.DSLContext;
import static com.example.tx.jooq.TxTables.TX_LOG;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ParentService2 {
    private static final Logger log = LoggerFactory.getLogger(ParentService2.class);
    private final DSLContext dsl;
    private final ChildService2 childService2;

    public ParentService2(DSLContext dsl, ChildService2 childService2) {
        this.dsl = dsl;
        this.childService2 = childService2;
    }

    @Transactional
    public void parent() {
        dsl.insertInto(TX_LOG)
                .columns(TX_LOG.ID, TX_LOG.TEST_CASE, TX_LOG.STEP, TX_LOG.DETAIL)
                .values(UUID.randomUUID().toString(), "test2", "A", "parent started")
                .execute();
        try {
            childService2.child();
        } catch (Exception e) {
            log.warn("[test2] child exception swallowed", e);
        }
        dsl.insertInto(TX_LOG)
                .columns(TX_LOG.ID, TX_LOG.TEST_CASE, TX_LOG.STEP, TX_LOG.DETAIL)
                .values(UUID.randomUUID().toString(), "test2", "B", "parent finished")
                .execute();
    }
}
