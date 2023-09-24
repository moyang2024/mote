package com.moyang.mote.db.modao;

import static com.moyang.mote.db.modao.AppDataBase.DATABASE_VERSION;

import android.content.Context;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.moyang.mote.MoteApplication;
import com.moyang.mote.db.modao.dao.AttachmentDao;
import com.moyang.mote.db.modao.dao.FolderDao;
import com.moyang.mote.db.modao.dao.NoteDao;
import com.moyang.mote.db.modao.entity.EntityAttachment;
import com.moyang.mote.db.modao.entity.EntityFolder;
import com.moyang.mote.db.modao.entity.EntityNote;

/**
 * @Description: room数据库
 * @author: moyang
 * @date: 2022/8/13 2:07
 */
@Database(entities = {EntityNote.class, EntityAttachment.class, EntityFolder.class}, version = DATABASE_VERSION, exportSchema = false)
public abstract class AppDataBase extends RoomDatabase {

    private final static String DATABASE_NAME = "mote";
    /**
     * 更新为新的版本号
     */
    public static final int DATABASE_VERSION = 5;

    private static final String TAG = "AppDataBase";

    private volatile static AppDataBase instance;

    /**
     * 双重校验锁,单例模式获取db实例化对象
     * @return 实例化数据库对象
     */
    public static AppDataBase getInstance() {
        Context context = MoteApplication.getContext();
        if (instance == null) {
            synchronized (AppDataBase.class) {
                if (instance == null) {
                    instance = buildDataBase(context);
                }
            }
        }
        return instance;
    }

    private static AppDataBase buildDataBase(Context context) {
        return Room.databaseBuilder(context, AppDataBase.class, DATABASE_NAME)
                .addMigrations(MoMigration.MIGRATION_3_4)
                .addMigrations(MoMigration.MIGRATION_4_5)
                .addCallback(new Callback() {
                    @Override
                    public void onCreate(@NonNull SupportSQLiteDatabase db) {
                        Log.d(TAG, "DataBase onCreate init ...... ");
                        super.onCreate(db);
                    }

                    @Override
                    public void onDestructiveMigration(@NonNull SupportSQLiteDatabase db) {
                        Log.i(TAG, "DataBase onDestructiveMigration init ...... ");
                        super.onDestructiveMigration(db);
                    }
                })
                .build();
    }

    /**
     * 获取笔记表dao
     * @return 笔记表dao
     */
    public abstract NoteDao noteDao();

    /**
     * 获取文件夹表dao
     * @return 文件夹表dao
     */
    public abstract FolderDao folderDao();


    /**
     * 获取笔记附件表dao
     * @return 笔记附件表dao
     */
    public abstract AttachmentDao attachmentDao();
}
