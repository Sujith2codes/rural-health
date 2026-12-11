package com.ruralhealthconnect;

import android.content.*;
import android.database.Cursor;
import android.database.sqlite.*;
import java.util.*;

public class HealthDb extends SQLiteOpenHelper {
    public HealthDb(Context c) { super(c, "rural_health.db", null, 1); }
    @Override public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE readings(id INTEGER PRIMARY KEY AUTOINCREMENT, kind TEXT, v1 REAL, v2 REAL, pulse INTEGER, note TEXT, ts INTEGER)");
        db.execSQL("CREATE TABLE reports(id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, path TEXT, ts INTEGER)");
        long now=System.currentTimeMillis();
        db.execSQL("INSERT INTO readings(kind,v1,v2,pulse,note,ts) VALUES('BP',122,78,72,'Sample BP record',"+(now-86400000)+")");
        db.execSQL("INSERT INTO readings(kind,v1,v2,pulse,note,ts) VALUES('BP',128,82,76,'Sample BP record',"+(now-3600000)+")");
        db.execSQL("INSERT INTO readings(kind,v1,v2,pulse,note,ts) VALUES('SUGAR_FASTING',96,0,0,'Sample fasting sugar',"+(now-7200000)+")");
        db.execSQL("INSERT INTO readings(kind,v1,v2,pulse,note,ts) VALUES('SUGAR_POST',142,0,0,'Sample post-meal sugar',"+(now-1800000)+")");
    }
    @Override public void onUpgrade(SQLiteDatabase db,int oldV,int newV) {}
    public void add(String kind,double v1,double v2,int pulse,String note) {
        ContentValues v=new ContentValues(); v.put("kind",kind); v.put("v1",v1); v.put("v2",v2);
        v.put("pulse",pulse); v.put("note",note); v.put("ts",System.currentTimeMillis());
        getWritableDatabase().insert("readings",null,v);
    }
    public List<Reading> readings(String kind) {
        List<Reading> out=new ArrayList<>();
        Cursor c=getReadableDatabase().rawQuery("SELECT id,kind,v1,v2,pulse,note,ts FROM readings WHERE kind=? ORDER BY ts DESC",new String[]{kind});
        try { while(c.moveToNext()) out.add(new Reading(c.getLong(0),c.getString(1),c.getDouble(2),c.getDouble(3),c.getInt(4),c.getString(5),c.getLong(6))); } finally { c.close(); }
        return out;
    }
    public List<Reading> allReadings() {
        List<Reading> out=new ArrayList<>();
        Cursor c=getReadableDatabase().rawQuery("SELECT id,kind,v1,v2,pulse,note,ts FROM readings ORDER BY ts DESC",null);
        try { while(c.moveToNext()) out.add(new Reading(c.getLong(0),c.getString(1),c.getDouble(2),c.getDouble(3),c.getInt(4),c.getString(5),c.getLong(6))); } finally { c.close(); }
        return out;
    }
    public void addReport(String name,String path) {
        ContentValues v=new ContentValues(); v.put("name",name); v.put("path",path); v.put("ts",System.currentTimeMillis());
        getWritableDatabase().insert("reports",null,v);
    }
    public List<String[]> reports() {
        List<String[]> out=new ArrayList<>(); Cursor c=getReadableDatabase().rawQuery("SELECT name,path,ts FROM reports ORDER BY ts DESC",null);
        try { while(c.moveToNext()) out.add(new String[]{c.getString(0),c.getString(1),String.valueOf(c.getLong(2))}); } finally { c.close(); }
        return out;
    }
    public static class Reading {
        public long id,ts; public String kind,note; public double v1,v2; public int pulse;
        Reading(long id,String kind,double v1,double v2,int pulse,String note,long ts) {
            this.id=id; this.kind=kind; this.v1=v1; this.v2=v2; this.pulse=pulse; this.note=note; this.ts=ts;
        }
    }
}
