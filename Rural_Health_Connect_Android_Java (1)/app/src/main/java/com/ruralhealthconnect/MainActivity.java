package com.ruralhealthconnect;

import android.app.*;
import android.os.*;
import android.content.*;
import android.database.Cursor;
import android.net.Uri;\nimport androidx.core.content.FileProvider;
import android.graphics.*;
import android.view.*;
import android.widget.*;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class MainActivity extends Activity {
    private HealthDb db;
    private LinearLayout root, body;
    private String lang="en";
    private final String[] langs={"English","ಕನ್ನಡ","हिन्दी","తెలుగు","தமிழ்"};
    private final String[] codes={"en","kn","hi","te","ta"};
    private static final int PICK_REPORT=41;

    @Override public void onCreate(Bundle b) {
        super.onCreate(b); db=new HealthDb(this); showDashboard();
    }
    private String t(String key) {
        String[][] words={
            {"Rural Health Connect","Your health overview","Blood pressure","Blood sugar","Add BP reading","Add sugar reading","Upload report","History","Graphs","Language","Latest reading","No records","Save","Cancel","Systolic (mmHg)","Diastolic (mmHg)","Pulse (bpm)","Sugar (mg/dL)","Fasting","After meal","Note (optional)","Uploaded reports","Open report","Sample records are included. Add your own readings to demonstrate.","Health record saved.","Select a PDF or image report."},
            {"ಗ್ರಾಮೀಣ ಆರೋಗ್ಯ ಸಂಪರ್ಕ","ನಿಮ್ಮ ಆರೋಗ್ಯ ಮಾಹಿತಿ","ರಕ್ತದೊತ್ತಡ","ರಕ್ತದ ಸಕ್ಕರೆ","ಬಿಪಿ ದಾಖಲಿಸಿ","ಸಕ್ಕರೆ ದಾಖಲಿಸಿ","ವರದಿ ಅಪ್‌ಲೋಡ್","ಇತಿಹಾಸ","ಗ್ರಾಫ್‌ಗಳು","ಭಾಷೆ","ಇತ್ತೀಚಿನ ಅಳತೆ","ದಾಖಲೆಗಳಿಲ್ಲ","ಉಳಿಸಿ","ರದ್ದು","ಸಿಸ್ಟೋಲಿಕ್ (mmHg)","ಡಯಾಸ್ಟೋಲಿಕ್ (mmHg)","ನಾಡಿ (bpm)","ಸಕ್ಕರೆ (mg/dL)","ಉಪವಾಸ","ಊಟದ ನಂತರ","ಟಿಪ್ಪಣಿ (ಐಚ್ಛಿಕ)","ಅಪ್‌ಲೋಡ್ ಮಾಡಿದ ವರದಿಗಳು","ವರದಿ ತೆರೆಯಿರಿ","ಮಾದರಿ ದಾಖಲೆಗಳನ್ನು ಸೇರಿಸಲಾಗಿದೆ. ನಿಮ್ಮ ಅಳತೆಗಳನ್ನು ಸೇರಿಸಿ.","ಆರೋಗ್ಯ ದಾಖಲೆ ಉಳಿಸಲಾಗಿದೆ.","PDF ಅಥವಾ ಚಿತ್ರ ವರದಿಯನ್ನು ಆಯ್ಕೆಮಾಡಿ."},
            {"ग्रामीण स्वास्थ्य संपर्क","आपका स्वास्थ्य विवरण","रक्तचाप","रक्त शर्करा","BP रीडिंग जोड़ें","शुगर रीडिंग जोड़ें","रिपोर्ट अपलोड करें","इतिहास","ग्राफ़","भाषा","नवीनतम रीडिंग","कोई रिकॉर्ड नहीं","सहेजें","रद्द करें","सिस्टोलिक (mmHg)","डायस्टोलिक (mmHg)","नाड़ी (bpm)","शुगर (mg/dL)","खाली पेट","खाने के बाद","नोट (वैकल्पिक)","अपलोड की गई रिपोर्ट","रिपोर्ट खोलें","डेमो रिकॉर्ड शामिल हैं। अपने रीडिंग जोड़ें।","स्वास्थ्य रिकॉर्ड सहेजा गया।","PDF या इमेज रिपोर्ट चुनें।"},
            {"గ్రామీణ ఆరోగ్య అనుసంధానం","మీ ఆరోగ్య వివరాలు","రక్తపోటు","రక్త చక్కెర","బీపీ నమోదు","షుగర్ నమోదు","రిపోర్ట్ అప్‌లోడ్","చరిత్ర","గ్రాఫ్‌లు","భాష","తాజా రీడింగ్","రికార్డులు లేవు","సేవ్","రద్దు","సిస్టోలిక్ (mmHg)","డయాస్టోలిక్ (mmHg)","పల్స్ (bpm)","షుగర్ (mg/dL)","ఉపవాసం","భోజనం తర్వాత","గమనిక (ఐచ్ఛికం)","అప్‌లోడ్ చేసిన నివేదికలు","నివేదిక తెరవండి","డెమో రికార్డులు ఉన్నాయి. మీ రీడింగ్‌లను జోడించండి.","ఆరోగ్య రికార్డు సేవ్ అయింది.","PDF లేదా చిత్రం నివేదికను ఎంచుకోండి."},
            {"கிராமப்புற சுகாதார இணைப்பு","உங்கள் உடல்நல விவரம்","இரத்த அழுத்தம்","இரத்த சர்க்கரை","BP அளவைச் சேர்","சர்க்கரை அளவைச் சேர்","அறிக்கையைப் பதிவேற்று","வரலாறு","வரைபடங்கள்","மொழி","சமீபத்திய அளவு","பதிவுகள் இல்லை","சேமி","ரத்து","சிஸ்டாலிக் (mmHg)","டயஸ்டாலிக் (mmHg)","நாடித்துடிப்பு (bpm)","சர்க்கரை (mg/dL)","வெறும் வயிற்றில்","உணவுக்குப் பிறகு","குறிப்பு (விருப்பம்)","பதிவேற்றிய அறிக்கைகள்","அறிக்கையைத் திற","மாதிரி பதிவுகள் சேர்க்கப்பட்டுள்ளன. உங்கள் அளவுகளைச் சேர்க்கவும்.","உடல்நலப் பதிவு சேமிக்கப்பட்டது.","PDF அல்லது பட அறிக்கையைத் தேர்ந்தெடுக்கவும்."}
        };
        String[] keys={"brand","overview","bp","sugar","addbp","addsugar","upload","history","graphs","language","latest","none","save","cancel","sys","dia","pulse","sugarval","fasting","post","note","reports","open","hint","saved","pick"};
        int idx=Arrays.asList(keys).indexOf(key); if(idx<0)return key;
        int li=Arrays.asList(codes).indexOf(lang); if(li<0)li=0; return words[li][idx];
    }
    private int dp(int x){return (int)(x*getResources().getDisplayMetrics().density+0.5f);}
    private TextView txt(String s,int size,boolean bold){
        TextView v=new TextView(this); v.setText(s); v.setTextSize(size); v.setTextColor(Color.rgb(30,48,70));
        if(bold)v.setTypeface(null,1); return v;
    }
    private Button btn(String s,Runnable r){
        Button b=new Button(this); b.setText(s); b.setAllCaps(false); b.setTextColor(Color.WHITE);
        b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.rgb(35,105,190)));
        b.setOnClickListener(v->r.run()); return b;
    }
    private void init(String title){
        root=new LinearLayout(this); root.setOrientation(1); root.setBackgroundColor(Color.rgb(246,249,253));
        LinearLayout header=new LinearLayout(this); header.setPadding(dp(18),dp(18),dp(18),dp(12)); header.setOrientation(1); header.setBackgroundColor(Color.WHITE);
        header.addView(txt("✚ "+t("brand"),22,true)); header.addView(txt(title,14,false)); root.addView(header);
        ScrollView sc=new ScrollView(this); body=new LinearLayout(this); body.setPadding(dp(16),dp(16),dp(16),dp(28)); body.setOrientation(1); sc.addView(body);
        root.addView(sc,new LinearLayout.LayoutParams(-1,0,1));
        setContentView(root);
    }
    private void gap(){ View v=new View(this); body.addView(v,new LinearLayout.LayoutParams(1,dp(12))); }
    private void card(String title,String value){
        LinearLayout c=new LinearLayout(this); c.setOrientation(1); c.setPadding(dp(14),dp(14),dp(14),dp(14)); c.setBackgroundColor(Color.WHITE);
        c.addView(txt(title,13,false)); c.addView(txt(value,23,true));
        LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2); p.bottomMargin=dp(10); body.addView(c,p);
    }
    private void showDashboard(){
        init(t("overview"));
        Spinner language=new Spinner(this); language.setAdapter(new ArrayAdapter<>(this,android.R.layout.simple_spinner_dropdown_item,langs));
        language.setSelection(Math.max(0,Arrays.asList(codes).indexOf(lang)));
        language.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener(){
            public void onNothingSelected(android.widget.AdapterView<?> p){}
            public void onItemSelected(android.widget.AdapterView<?> p,View v,int pos,long id){
                if(!lang.equals(codes[pos])){lang=codes[pos];showDashboard();}
            }});
        body.addView(txt(t("language"),13,true)); body.addView(language); gap();
        List<HealthDb.Reading> bp=db.readings("BP"), sugar=db.readings("SUGAR_FASTING");
        card(t("bp"),bp.isEmpty()?t("none"):(int)bp.get(0).v1+"/"+(int)bp.get(0).v2+" mmHg");
        card(t("sugar")+" ("+t("fasting")+")",sugar.isEmpty()?t("none"):(int)sugar.get(0).v1+" mg/dL");
        body.addView(btn("+ "+t("addbp"),()->showBPForm())); gap();
        body.addView(btn("+ "+t("addsugar"),()->showSugarForm())); gap();
        body.addView(btn("↑ "+t("upload"),()->pickReport())); gap();
        body.addView(btn("▤ "+t("history"),()->showHistory())); gap();
        body.addView(btn("▥ "+t("graphs"),()->showGraphs())); gap();
        body.addView(txt(t("hint"),12,false));
        gap(); body.addView(txt(t("latest"),17,true));
        List<HealthDb.Reading> all=db.allReadings();
        if(all.isEmpty())body.addView(txt(t("none"),14,false));
        for(int i=0;i<Math.min(4,all.size());i++) body.addView(txt(format(all.get(i)),13,false));
    }
    private String format(HealthDb.Reading r){
        String date=new SimpleDateFormat("dd MMM yyyy, hh:mm a",Locale.getDefault()).format(new Date(r.ts));
        if(r.kind.equals("BP"))return date+"  • BP "+(int)r.v1+"/"+(int)r.v2+" mmHg • Pulse "+r.pulse;
        return date+"  • "+(r.kind.equals("SUGAR_FASTING")?"Fasting":"After meal")+" sugar "+(int)r.v1+" mg/dL";
    }
    private EditText field(String hint){EditText e=new EditText(this);e.setSingleLine(true);e.setHint(hint);e.setInputType(2);return e;}
    private void showBPForm(){
        LinearLayout f=new LinearLayout(this);f.setPadding(dp(16),0,dp(16),0);f.setOrientation(1);
        EditText sys=field(t("sys")),dia=field(t("dia")),pulse=field(t("pulse")); EditText note=new EditText(this);note.setHint(t("note"));
        f.addView(sys);f.addView(dia);f.addView(pulse);f.addView(note);
        new AlertDialog.Builder(this).setTitle(t("addbp")).setView(f).setNegativeButton(t("cancel"),null).setPositiveButton(t("save"),(d,w)->{
            try{
                int a=Integer.parseInt(sys.getText().toString().trim()),b=Integer.parseInt(dia.getText().toString().trim()),p=Integer.parseInt(pulse.getText().toString().trim());
                if(a<50||a>300||b<30||b>200||p<25||p>250)throw new Exception();
                db.add("BP",a,b,p,note.getText().toString()); showDashboard(); Toast.makeText(this,t("saved"),0).show();
                if(a>=180||b>=120)new AlertDialog.Builder(this).setTitle("Urgent reading notice").setMessage("This is a very high BP reading. Repeat the measurement after resting and seek urgent medical guidance. If severe symptoms occur, contact emergency services.").setPositiveButton("OK",null).show();
            }catch(Exception ex){Toast.makeText(this,"Enter valid BP and pulse values.",1).show();}
        }).show();
    }
    private void showSugarForm(){
        LinearLayout f=new LinearLayout(this);f.setPadding(dp(16),0,dp(16),0);f.setOrientation(1);
        EditText val=field(t("sugarval")); Spinner type=new Spinner(this);
        type.setAdapter(new ArrayAdapter<>(this,android.R.layout.simple_spinner_dropdown_item,new String[]{t("fasting"),t("post")}));
        EditText note=new EditText(this);note.setHint(t("note")); f.addView(val);f.addView(type);f.addView(note);
        new AlertDialog.Builder(this).setTitle(t("addsugar")).setView(f).setNegativeButton(t("cancel"),null).setPositiveButton(t("save"),(d,w)->{
            try{double x=Double.parseDouble(val.getText().toString().trim());if(x<20||x>800)throw new Exception();
                db.add(type.getSelectedItemPosition()==0?"SUGAR_FASTING":"SUGAR_POST",x,0,0,note.getText().toString());showDashboard();Toast.makeText(this,t("saved"),0).show();
            }catch(Exception ex){Toast.makeText(this,"Enter a valid sugar value in mg/dL.",1).show();}
        }).show();
    }
    private void pickReport(){
        Intent i=new Intent(Intent.ACTION_OPEN_DOCUMENT);i.addCategory(Intent.CATEGORY_OPENABLE);i.setType("*/*");
        i.putExtra(Intent.EXTRA_MIME_TYPES,new String[]{"application/pdf","image/jpeg","image/png"});
        startActivityForResult(i,PICK_REPORT);
    }
    @Override protected void onActivityResult(int requestCode,int resultCode,Intent data){
        super.onActivityResult(requestCode,resultCode,data);
        if(requestCode==PICK_REPORT&&resultCode==RESULT_OK&&data!=null&&data.getData()!=null){
            Uri uri=data.getData(); String name="medical_report";
            try{
                Cursor c=getContentResolver().query(uri,null,null,null,null);
                if(c!=null){int ix=c.getColumnIndex(android.provider.OpenableColumns.DISPLAY_NAME);if(c.moveToFirst()&&ix>=0)name=c.getString(ix);c.close();}
                String safe=System.currentTimeMillis()+"_"+name.replaceAll("[^a-zA-Z0-9._-]","_");
                File dest=new File(getFilesDir(),"reports");if(!dest.exists())dest.mkdirs();
                File out=new File(dest,safe);
                InputStream in=getContentResolver().openInputStream(uri);FileOutputStream os=new FileOutputStream(out);
                byte[] buf=new byte[8192];int n;while((n=in.read(buf))>0)os.write(buf,0,n);in.close();os.close();
                db.addReport(name,out.getAbsolutePath());Toast.makeText(this,"Report saved on this device.",0).show();showDashboard();
            }catch(Exception e){Toast.makeText(this,"Could not save this report.",1).show();}
        }
    }
    private void showHistory(){
        init(t("history")); body.addView(btn("← "+t("overview"),()->showDashboard()));gap();
        for(HealthDb.Reading r:db.allReadings()){
            card(r.kind.equals("BP")?t("bp"):t("sugar"),format(r)+(r.note.isEmpty()?"":"\n"+r.note));
        }
        body.addView(txt(t("reports"),18,true));
        for(String[] r:db.reports()){
            body.addView(btn("📄 "+r[0],()->openReport(r[1])));
        }
    }
    private void openReport(String path){
        try{File f=new File(path);String mime=path.toLowerCase().endsWith(".pdf")?"application/pdf":"image/*";
            Uri contentUri=FileProvider.getUriForFile(MainActivity.this,
                    getPackageName()+".provider",f);
            Intent i=new Intent(Intent.ACTION_VIEW);i.setDataAndType(contentUri,mime);
            i.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);startActivity(i);
        }catch(Exception e){Toast.makeText(this,"No compatible viewer found.",0).show();}
    }
    private void showGraphs(){
        init(t("graphs"));body.addView(btn("← "+t("overview"),()->showDashboard()));gap();
        body.addView(txt(t("bp")+" • Systolic / diastolic",16,true));
        body.addView(new MiniChart(db.readings("BP"),true),new LinearLayout.LayoutParams(-1,dp(210)));gap();
        body.addView(txt(t("sugar")+" • mg/dL",16,true));
        List<HealthDb.Reading> sugars=new ArrayList<>();sugars.addAll(db.readings("SUGAR_FASTING"));sugars.addAll(db.readings("SUGAR_POST"));
        Collections.sort(sugars,(a,b)->Long.compare(a.ts,b.ts));
        body.addView(new MiniChart(sugars,false),new LinearLayout.LayoutParams(-1,dp(210)));
        gap();body.addView(txt("Graphs show recorded values only; they are not a diagnosis.",12,false));
    }
    private class MiniChart extends View{
        Paint p=new Paint(3);List<HealthDb.Reading> data;boolean bp;
        MiniChart(List<HealthDb.Reading>d,boolean isBp){super(MainActivity.this);data=d;bp=isBp;setBackgroundColor(Color.WHITE);}
        @Override protected void onDraw(Canvas c){super.onDraw(c);float left=dp(38),right=getWidth()-dp(12),top=dp(18),bottom=getHeight()-dp(30);
            p.setColor(Color.LTGRAY);p.setStrokeWidth(dp(1));c.drawLine(left,top,left,bottom,p);c.drawLine(left,bottom,right,bottom,p);
            if(data.size()==0){p.setColor(Color.DKGRAY);p.setTextSize(dp(13));c.drawText("No data",left+10,top+30,p);return;}
            int n=data.size();double max=bp?200:400,min=0;
            if(bp){max=200;} else {max=400;}
            for(int j=0;j<2;j++){p.setColor(j==0?Color.rgb(30,110,200):Color.rgb(230,120,50));p.setStrokeWidth(dp(2));float prevX=0,prevY=0;
                for(int i=0;i<n;i++){HealthDb.Reading r=data.get(i);double value=bp?(j==0?r.v1:r.v2):r.v1;
                    float x=left+(n==1?(right-left)/2:(right-left)*i/(n-1));float y=(float)(bottom-(value-min)/(max-min)*(bottom-top));
                    if(i>0)c.drawLine(prevX,prevY,x,y,p);c.drawCircle(x,y,dp(3),p);prevX=x;prevY=y;
                }
            }
            p.setColor(Color.DKGRAY);p.setTextSize(dp(10));c.drawText("Oldest",left,bottom+dp(18),p);c.drawText("Latest",right-dp(38),bottom+dp(18),p);
        }
    }
}
