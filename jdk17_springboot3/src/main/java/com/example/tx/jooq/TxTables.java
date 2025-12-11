package com.example.tx.jooq;

import java.sql.Timestamp;
import org.jooq.Record;
import org.jooq.TableField;
import org.jooq.impl.DSL;
import org.jooq.impl.SQLDataType;
import org.jooq.impl.TableImpl;

public final class TxTables {
    public static final TxLogTable TX_LOG = new TxLogTable();

    private TxTables() {
    }

    public static final class TxLogTable extends TableImpl<Record> {
        public final TableField<Record, String> ID = createField(DSL.name("id"), SQLDataType.VARCHAR(40), this);
        public final TableField<Record, String> TEST_CASE = createField(DSL.name("test_case"), SQLDataType.VARCHAR(32), this);
        public final TableField<Record, String> STEP = createField(DSL.name("step"), SQLDataType.VARCHAR(32), this);
        public final TableField<Record, String> DETAIL = createField(DSL.name("detail"), SQLDataType.VARCHAR(255), this);
        public final TableField<Record, Timestamp> CREATED_AT = createField(DSL.name("created_at"), SQLDataType.TIMESTAMP.nullable(false), this);

        public TxLogTable() {
            super(DSL.name("tx_log"));
        }
    }
}
