package com.astra.app.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.astra.app.data.local.entities.FavoriteApodEntity;
import java.lang.Boolean;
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
public final class ApodDao_Impl implements ApodDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<FavoriteApodEntity> __insertionAdapterOfFavoriteApodEntity;

  private final EntityDeletionOrUpdateAdapter<FavoriteApodEntity> __deletionAdapterOfFavoriteApodEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteFavoriteByDate;

  public ApodDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfFavoriteApodEntity = new EntityInsertionAdapter<FavoriteApodEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `favorite_apods` (`date`,`title`,`explanation`,`url`,`hdUrl`,`mediaType`,`copyright`,`savedAt`) VALUES (?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final FavoriteApodEntity entity) {
        statement.bindString(1, entity.getDate());
        statement.bindString(2, entity.getTitle());
        statement.bindString(3, entity.getExplanation());
        statement.bindString(4, entity.getUrl());
        if (entity.getHdUrl() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getHdUrl());
        }
        statement.bindString(6, entity.getMediaType());
        if (entity.getCopyright() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getCopyright());
        }
        statement.bindLong(8, entity.getSavedAt());
      }
    };
    this.__deletionAdapterOfFavoriteApodEntity = new EntityDeletionOrUpdateAdapter<FavoriteApodEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `favorite_apods` WHERE `date` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final FavoriteApodEntity entity) {
        statement.bindString(1, entity.getDate());
      }
    };
    this.__preparedStmtOfDeleteFavoriteByDate = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM favorite_apods WHERE date = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertFavoriteApod(final FavoriteApodEntity apod,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfFavoriteApodEntity.insert(apod);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteFavoriteApod(final FavoriteApodEntity apod,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfFavoriteApodEntity.handle(apod);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteFavoriteByDate(final String date,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteFavoriteByDate.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, date);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDeleteFavoriteByDate.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<FavoriteApodEntity>> getAllFavoriteApods() {
    final String _sql = "SELECT * FROM favorite_apods ORDER BY savedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"favorite_apods"}, new Callable<List<FavoriteApodEntity>>() {
      @Override
      @NonNull
      public List<FavoriteApodEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfExplanation = CursorUtil.getColumnIndexOrThrow(_cursor, "explanation");
          final int _cursorIndexOfUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "url");
          final int _cursorIndexOfHdUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "hdUrl");
          final int _cursorIndexOfMediaType = CursorUtil.getColumnIndexOrThrow(_cursor, "mediaType");
          final int _cursorIndexOfCopyright = CursorUtil.getColumnIndexOrThrow(_cursor, "copyright");
          final int _cursorIndexOfSavedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "savedAt");
          final List<FavoriteApodEntity> _result = new ArrayList<FavoriteApodEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final FavoriteApodEntity _item;
            final String _tmpDate;
            _tmpDate = _cursor.getString(_cursorIndexOfDate);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpExplanation;
            _tmpExplanation = _cursor.getString(_cursorIndexOfExplanation);
            final String _tmpUrl;
            _tmpUrl = _cursor.getString(_cursorIndexOfUrl);
            final String _tmpHdUrl;
            if (_cursor.isNull(_cursorIndexOfHdUrl)) {
              _tmpHdUrl = null;
            } else {
              _tmpHdUrl = _cursor.getString(_cursorIndexOfHdUrl);
            }
            final String _tmpMediaType;
            _tmpMediaType = _cursor.getString(_cursorIndexOfMediaType);
            final String _tmpCopyright;
            if (_cursor.isNull(_cursorIndexOfCopyright)) {
              _tmpCopyright = null;
            } else {
              _tmpCopyright = _cursor.getString(_cursorIndexOfCopyright);
            }
            final long _tmpSavedAt;
            _tmpSavedAt = _cursor.getLong(_cursorIndexOfSavedAt);
            _item = new FavoriteApodEntity(_tmpDate,_tmpTitle,_tmpExplanation,_tmpUrl,_tmpHdUrl,_tmpMediaType,_tmpCopyright,_tmpSavedAt);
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

  @Override
  public Object isFavorite(final String date, final Continuation<? super Boolean> $completion) {
    final String _sql = "SELECT EXISTS(SELECT 1 FROM favorite_apods WHERE date = ?)";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, date);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Boolean>() {
      @Override
      @NonNull
      public Boolean call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Boolean _result;
          if (_cursor.moveToFirst()) {
            final int _tmp;
            _tmp = _cursor.getInt(0);
            _result = _tmp != 0;
          } else {
            _result = false;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
