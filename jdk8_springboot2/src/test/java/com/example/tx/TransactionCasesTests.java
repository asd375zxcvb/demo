package com.example.tx;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class TransactionCasesTests {

    @Autowired
    private TxLogRepository txLogRepository;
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
        txLogRepository.clear();
    }

    @Test
    void test1_parentAndChildTransactional_sameTxRollsBack() {
        parentService1.parent();
        assertThat(txLogRepository.countFor("test1")).isZero();
    }

    @Test
    void test2_childWithoutAnnotation_stillRollsBackBecauseParentMarkedRollbackOnly() {
        parentService2.parent();
        assertThat(txLogRepository.countFor("test2")).isZero();
    }

    @Test
    void test3_internalCall_noChildProxyStillRollback() {
        parentService3.parent();
        assertThat(txLogRepository.countFor("test3")).isZero();
    }

    @Test
    void test4_internalCallWithAnnotation_annotationIgnoredWithoutProxy() {
        parentService4.parent();
        assertThat(txLogRepository.countFor("test4")).isZero();
    }
}
