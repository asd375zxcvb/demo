package com.example.tx;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.jooq.DSLContext;
import static com.example.tx.jooq.TxTables.TX_LOG;
import java.util.UUID;

@Service
public class ChildService1 {
    private final DSLContext dsl;

    public ChildService1(DSLContext dsl) {
        this.dsl = dsl;
    }

    @Transactional
    public void child() {
        dsl.insertInto(TX_LOG)
                .columns(TX_LOG.ID, TX_LOG.TEST_CASE, TX_LOG.STEP, TX_LOG.DETAIL)
                .values(UUID.randomUUID().toString(), "test1", "C", "child in its own @Transactional")
                .execute();
        throw new RuntimeException("[test1] child failed");
    }
}
