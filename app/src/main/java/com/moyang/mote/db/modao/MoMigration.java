package com.moyang.mote.db.modao;

import androidx.annotation.NonNull;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;

/**
 * @Description:
 * @author: moyang
 * @date: 2023/9/23 20:07
 */
public class MoMigration {

    private static final String SQL_ADD_COLUMN_TYPE = "ALTER TABLE folder ADD COLUMN type INTEGER NOT NULL DEFAULT 0";
    private static final String SQL_ADD_COLUMN_SORT_INDEX = "ALTER TABLE folder ADD COLUMN sort_index INTEGER NOT NULL DEFAULT 0";

    private static final String SQL_ADD_COLUMN_FOLDER_UUID = "ALTER TABLE folder ADD COLUMN uuid TEXT";

    private static final String SQL_ADD_COLUMN_ATTACH_UUID = "ALTER TABLE attachment ADD COLUMN uuid TEXT";

    static final Migration MIGRATION_3_4 = new Migration(3, 4)
    {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database)
        {
            //执行升级相关操作
            database.execSQL(SQL_ADD_COLUMN_TYPE);
            database.execSQL(SQL_ADD_COLUMN_SORT_INDEX);
        }
    };

    static final Migration MIGRATION_4_5 = new Migration(4, 5)
    {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database)
        {
            //执行升级相关操作
            database.execSQL(SQL_ADD_COLUMN_FOLDER_UUID);
            database.execSQL(SQL_ADD_COLUMN_ATTACH_UUID);
        }
    };
}
