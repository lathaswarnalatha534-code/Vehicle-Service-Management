package com.example.service;
import com.example.model.ServiceRecord; import java.util.*; import java.util.concurrent.atomic.AtomicInteger; import java.time.LocalDate;
public final class ServiceStore {
 private static final List<ServiceRecord> RECORDS=Collections.synchronizedList(new ArrayList<>()); private static final AtomicInteger IDS=new AtomicInteger(1);
 private ServiceStore(){}
 public static void add(String n,String p,String v,String m,String t,LocalDate d){RECORDS.add(new ServiceRecord(IDS.getAndIncrement(),n,p,v,m,t,d));}
 public static List<ServiceRecord> all(){synchronized(RECORDS){return new ArrayList<>(RECORDS);}}
 public static ServiceRecord find(int id){synchronized(RECORDS){return RECORDS.stream().filter(r->r.getId()==id).findFirst().orElse(null);}}
}