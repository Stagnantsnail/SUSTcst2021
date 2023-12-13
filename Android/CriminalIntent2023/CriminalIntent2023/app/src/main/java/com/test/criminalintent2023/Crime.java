package com.test.criminalintent2023;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.util.Date;
import java.util.UUID;

//默认情况下，Room 将类名称用作数据库表名称
@Entity(tableName = "tbl_crime")
public class Crime {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    private int rowid;
    @ColumnInfo(name = "uuid")
    private UUID mId;
    @ColumnInfo(name = "title")
    private String mTitle;
    @ColumnInfo(name = "date")
    private Date mDate;
    @ColumnInfo(name = "solved")
    private boolean mSolved;

    public Crime() {
        mId = UUID.randomUUID();
        mDate = new Date();
        mSolved = true;
        mTitle = "CrimeTitle";
    }

    public String getTitle() {
        return mTitle;
    }

    public void setTitle(String title) {
        mTitle = title;
    }

    public Date getDate() {
        return mDate;
    }

    public void setDate(Date date) {
        mDate = date;
    }

    public boolean isSolved() {
        return mSolved;
    }

    public void setSolved(boolean solved) {
        mSolved = solved;
    }

    public UUID getId() {
        return mId;
    }

    public int getRowid() {return rowid;}
    public void setRowid(int rowid) {this.rowid = rowid;}
    public void setId(UUID id) {mId = id;}
}
