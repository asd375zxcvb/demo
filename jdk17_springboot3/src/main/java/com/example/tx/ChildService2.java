package com.example.tx;

import org.springframework.stereotype.Service;
import org.jooq.DSLContext;
import static com.example.tx.jooq.TxTables.TX_LOG;
import java.util.UUID;

@Service
public class ChildService2 {
    private final DSLContext dsl;

    public ChildService2(DSLContext dsl) {
        this.dsl = dsl;
    }

    public void child() {
        dsl.insertInto(TX_LOG)
                .columns(TX_LOG.ID, TX_LOG.TEST_CASE, TX_LOG.STEP, TX_LOG.DETAIL)
                .values(UUID.randomUUID().toString(), "test2", "C", "child without @Transactional")
                .execute();
        throw new RuntimeException("[test2] child failed");
    }
}
