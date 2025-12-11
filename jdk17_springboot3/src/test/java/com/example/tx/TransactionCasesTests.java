package com.example.tx;

import static org.assertj.core.api.Assertions.assertThat;
import static com.example.tx.jooq.TxTables.TX_LOG;

import org.jooq.DSLContext;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class TransactionCasesTests {

    private static final Logger log = LoggerFactory.getLogger(TransactionCasesTests.class);

    @Autowired
    private DSLContext dsl;
    @Autowired
    private ParentService1 parentService1;
    @Autowired
    private ParentService2 parentService2;
    @Autowired
    private ParentService3 parentService3;
    @Autowired
    private ParentService4 parentService4;

    @BeforeEach
    void reset() {
        dsl.deleteFrom(TX_LOG).execute();
    }

    @AfterEach
    void logState() {
        long total = countFor(null);
        log.info("tx_log rows after test: {}", total);
        dsl.select(TX_LOG.TEST_CASE, TX_LOG.STEP, TX_LOG.DETAIL)
                .from(TX_LOG)
                .orderBy(TX_LOG.CREATED_AT, TX_LOG.ID)
                .fetch()
                .forEach(r -> log.info("row test_case={}, step={}, detail={}", r.get(TX_LOG.TEST_CASE), r.get(TX_LOG.STEP), r.get(TX_LOG.DETAIL)));
    }

    @Test
    void test1_parentAndChildTransactional_sameTxRollsBack() {
        parentService1.parent();
        assertThat(countFor("test1")).isZero();
    }

    @Test
    void test2_childWithoutAnnotation_stillRollsBackBecauseParentMarkedRollbackOnly() {
        parentService2.parent();
        assertThat(countFor("test2")).isZero();
    }

    @Test
    void test3_internalCall_noChildProxyStillRollback() {
        parentService3.parent();
        assertThat(countFor("test3")).isZero();
    }

    @Test
    void test4_internalCallWithAnnotation_annotationIgnoredWithoutProxy() {
        parentService4.parent();
        assertThat(countFor("test4")).isZero();
    }

    private long countFor(String testCase) {
        if (testCase == null) {
            Integer c = dsl.selectCount().from(TX_LOG).fetchOne(0, Integer.class);
            return c == null ? 0 : c.longValue();
        }
        Integer c = dsl.selectCount()
                .from(TX_LOG)
                .where(TX_LOG.TEST_CASE.eq(testCase))
                .fetchOne(0, Integer.class);
        return c == null ? 0 : c.longValue();
    }
}
