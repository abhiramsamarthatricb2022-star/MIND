package com.farmfeed.pro.data;

import android.database.Cursor;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.farmfeed.pro.data.model.AnimalProfile;
import com.farmfeed.pro.data.model.AnimalType;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AnimalProfileDao_Impl implements AnimalProfileDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<AnimalProfile> __insertionAdapterOfAnimalProfile;

  private final Converters __converters = new Converters();

  private final SharedSQLiteStatement __preparedStmtOfDeleteProfile;

  public AnimalProfileDao_Impl(RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfAnimalProfile = new EntityInsertionAdapter<AnimalProfile>(__db) {
      @Override
      public String createQuery() {
        return "INSERT OR REPLACE INTO `animal_profiles` (`id`,`name`,`type`,`weight`,`milkYield`,`fatPercentage`,`lactationStage`,`breed`,`healthStatus`,`lastVaccinationDate`,`nextCheckupDate`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      public void bind(SupportSQLiteStatement stmt, AnimalProfile value) {
        stmt.bindLong(1, value.getId());
        if (value.getName() == null) {
          stmt.bindNull(2);
        } else {
          stmt.bindString(2, value.getName());
        }
        final String _tmp = __converters.fromAnimalType(value.getType());
        if (_tmp == null) {
          stmt.bindNull(3);
        } else {
          stmt.bindString(3, _tmp);
        }
        stmt.bindDouble(4, value.getWeight());
        stmt.bindDouble(5, value.getMilkYield());
        stmt.bindDouble(6, value.getFatPercentage());
        if (value.getLactationStage() == null) {
          stmt.bindNull(7);
        } else {
          stmt.bindString(7, value.getLactationStage());
        }
        if (value.getBreed() == null) {
          stmt.bindNull(8);
        } else {
          stmt.bindString(8, value.getBreed());
        }
        if (value.getHealthStatus() == null) {
          stmt.bindNull(9);
        } else {
          stmt.bindString(9, value.getHealthStatus());
        }
        if (value.getLastVaccinationDate() == null) {
          stmt.bindNull(10);
        } else {
          stmt.bindString(10, value.getLastVaccinationDate());
        }
        if (value.getNextCheckupDate() == null) {
          stmt.bindNull(11);
        } else {
          stmt.bindString(11, value.getNextCheckupDate());
        }
      }
    };
    this.__preparedStmtOfDeleteProfile = new SharedSQLiteStatement(__db) {
      @Override
      public String createQuery() {
        final String _query = "DELETE FROM animal_profiles WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertProfile(final AnimalProfile profile, final Continuation<? super Unit> arg1) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfAnimalProfile.insert(profile);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, arg1);
  }

  @Override
  public Object deleteProfile(final long id, final Continuation<? super Unit> arg1) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteProfile.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, id);
        __db.beginTransaction();
        try {
          _stmt.executeUpdateDelete();
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
          __preparedStmtOfDeleteProfile.release(_stmt);
        }
      }
    }, arg1);
  }

  @Override
  public Flow<List<AnimalProfile>> getAllProfiles() {
    final String _sql = "SELECT * FROM animal_profiles";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[]{"animal_profiles"}, new Callable<List<AnimalProfile>>() {
      @Override
      public List<AnimalProfile> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfType = CursorUtil.getColumnIndexOrThrow(_cursor, "type");
          final int _cursorIndexOfWeight = CursorUtil.getColumnIndexOrThrow(_cursor, "weight");
          final int _cursorIndexOfMilkYield = CursorUtil.getColumnIndexOrThrow(_cursor, "milkYield");
          final int _cursorIndexOfFatPercentage = CursorUtil.getColumnIndexOrThrow(_cursor, "fatPercentage");
          final int _cursorIndexOfLactationStage = CursorUtil.getColumnIndexOrThrow(_cursor, "lactationStage");
          final int _cursorIndexOfBreed = CursorUtil.getColumnIndexOrThrow(_cursor, "breed");
          final int _cursorIndexOfHealthStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "healthStatus");
          final int _cursorIndexOfLastVaccinationDate = CursorUtil.getColumnIndexOrThrow(_cursor, "lastVaccinationDate");
          final int _cursorIndexOfNextCheckupDate = CursorUtil.getColumnIndexOrThrow(_cursor, "nextCheckupDate");
          final List<AnimalProfile> _result = new ArrayList<AnimalProfile>(_cursor.getCount());
          while(_cursor.moveToNext()) {
            final AnimalProfile _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final AnimalType _tmpType;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfType)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfType);
            }
            _tmpType = __converters.toAnimalType(_tmp);
            final float _tmpWeight;
            _tmpWeight = _cursor.getFloat(_cursorIndexOfWeight);
            final float _tmpMilkYield;
            _tmpMilkYield = _cursor.getFloat(_cursorIndexOfMilkYield);
            final float _tmpFatPercentage;
            _tmpFatPercentage = _cursor.getFloat(_cursorIndexOfFatPercentage);
            final String _tmpLactationStage;
            if (_cursor.isNull(_cursorIndexOfLactationStage)) {
              _tmpLactationStage = null;
            } else {
              _tmpLactationStage = _cursor.getString(_cursorIndexOfLactationStage);
            }
            final String _tmpBreed;
            if (_cursor.isNull(_cursorIndexOfBreed)) {
              _tmpBreed = null;
            } else {
              _tmpBreed = _cursor.getString(_cursorIndexOfBreed);
            }
            final String _tmpHealthStatus;
            if (_cursor.isNull(_cursorIndexOfHealthStatus)) {
              _tmpHealthStatus = null;
            } else {
              _tmpHealthStatus = _cursor.getString(_cursorIndexOfHealthStatus);
            }
            final String _tmpLastVaccinationDate;
            if (_cursor.isNull(_cursorIndexOfLastVaccinationDate)) {
              _tmpLastVaccinationDate = null;
            } else {
              _tmpLastVaccinationDate = _cursor.getString(_cursorIndexOfLastVaccinationDate);
            }
            final String _tmpNextCheckupDate;
            if (_cursor.isNull(_cursorIndexOfNextCheckupDate)) {
              _tmpNextCheckupDate = null;
            } else {
              _tmpNextCheckupDate = _cursor.getString(_cursorIndexOfNextCheckupDate);
            }
            _item = new AnimalProfile(_tmpId,_tmpName,_tmpType,_tmpWeight,_tmpMilkYield,_tmpFatPercentage,_tmpLactationStage,_tmpBreed,_tmpHealthStatus,_tmpLastVaccinationDate,_tmpNextCheckupDate);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
