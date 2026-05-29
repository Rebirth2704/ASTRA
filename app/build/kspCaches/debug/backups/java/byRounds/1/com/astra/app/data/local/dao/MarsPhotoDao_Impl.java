package com.astra.app.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.astra.app.data.local.entities.FavoriteMarsPhotoEntity;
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
public final class MarsPhotoDao_Impl implements MarsPhotoDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<FavoriteMarsPhotoEntity> __insertionAdapterOfFavoriteMarsPhotoEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteFavoriteById;

  public MarsPhotoDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfFavoriteMarsPhotoEntity = new EntityInsertionAdapter<FavoriteMarsPhotoEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `favorite_mars_photos` (`id`,`sol`,`imageUrl`,`earthDate`,`rover`,`camera`,`cameraFullName`,`savedAt`) VALUES (?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final FavoriteMarsPhotoEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getSol());
        statement.bindString(3, entity.getImageUrl());
        statement.bindString(4, entity.getEarthDate());
        statement.bindString(5, entity.getRover());
        statement.bindString(6, entity.getCamera());
        statement.bindString(7, entity.getCameraFullName());
        statement.bindLong(8, entity.getSavedAt());
      }
    };
    this.__preparedStmtOfDeleteFavoriteById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM favorite_mars_photos WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertFavorite(final FavoriteMarsPhotoEntity photo,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfFavoriteMarsPhotoEntity.insert(photo);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteFavoriteById(final int id, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteFavoriteById.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, id);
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
          __preparedStmtOfDeleteFavoriteById.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<FavoriteMarsPhotoEntity>> getAllFavoriteMarsPhotos() {
    final String _sql = "SELECT * FROM favorite_mars_photos ORDER BY savedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"favorite_mars_photos"}, new Callable<List<FavoriteMarsPhotoEntity>>() {
      @Override
      @NonNull
      public List<FavoriteMarsPhotoEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSol = CursorUtil.getColumnIndexOrThrow(_cursor, "sol");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfEarthDate = CursorUtil.getColumnIndexOrThrow(_cursor, "earthDate");
          final int _cursorIndexOfRover = CursorUtil.getColumnIndexOrThrow(_cursor, "rover");
          final int _cursorIndexOfCamera = CursorUtil.getColumnIndexOrThrow(_cursor, "camera");
          final int _cursorIndexOfCameraFullName = CursorUtil.getColumnIndexOrThrow(_cursor, "cameraFullName");
          final int _cursorIndexOfSavedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "savedAt");
          final List<FavoriteMarsPhotoEntity> _result = new ArrayList<FavoriteMarsPhotoEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final FavoriteMarsPhotoEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpSol;
            _tmpSol = _cursor.getInt(_cursorIndexOfSol);
            final String _tmpImageUrl;
            _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            final String _tmpEarthDate;
            _tmpEarthDate = _cursor.getString(_cursorIndexOfEarthDate);
            final String _tmpRover;
            _tmpRover = _cursor.getString(_cursorIndexOfRover);
            final String _tmpCamera;
            _tmpCamera = _cursor.getString(_cursorIndexOfCamera);
            final String _tmpCameraFullName;
            _tmpCameraFullName = _cursor.getString(_cursorIndexOfCameraFullName);
            final long _tmpSavedAt;
            _tmpSavedAt = _cursor.getLong(_cursorIndexOfSavedAt);
            _item = new FavoriteMarsPhotoEntity(_tmpId,_tmpSol,_tmpImageUrl,_tmpEarthDate,_tmpRover,_tmpCamera,_tmpCameraFullName,_tmpSavedAt);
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
  public Object isFavorite(final int id, final Continuation<? super Boolean> $completion) {
    final String _sql = "SELECT EXISTS(SELECT 1 FROM favorite_mars_photos WHERE id = ?)";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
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
