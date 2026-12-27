package com.hubspeedy.aetheriaforest;
import android.service.wallpaper.WallpaperService;
import android.view.*;import android.graphics.*;
import android.content.*;import android.os.*;import java.util.*;
public class ForestWallpaperService extends WallpaperService{
public Engine onCreateEngine(){return new E();}
class E extends Engine{
Handler h=new Handler(Looper.getMainLooper());
boolean vis=true;long t=0,eventT=-9999;String event="";
BroadcastReceiver rx=new BroadcastReceiver(){
public void onReceive(Context c,Intent i){
if(Intent.ACTION_USER_PRESENT.equals(i.getAction())){event="unlock";eventT=t;}
if(Intent.ACTION_POWER_CONNECTED.equals(i.getAction())){event="charge";eventT=t;}}};
Runnable loop=new Runnable(){public void run(){draw();if(vis)h.postDelayed(this,50);}};
public void onCreate(SurfaceHolder s){super.onCreate(s);setTouchEventsEnabled(true);
IntentFilter f=new IntentFilter();f.addAction(Intent.ACTION_USER_PRESENT);
f.addAction(Intent.ACTION_POWER_CONNECTED);registerReceiver(rx,f);}
public void onTouchEvent(MotionEvent e){if(e.getAction()==MotionEvent.ACTION_DOWN){event="unlock";eventT=t;}}
public void onVisibilityChanged(boolean v){vis=v;if(v)h.post(loop);else h.removeCallbacks(loop);}
public void onDestroy(){try{unregisterReceiver(rx);}catch(Exception e){}h.removeCallbacks(loop);}
float S,OX,OY;Canvas C;Paint P=new Paint();boolean AOD;
int col(int colour){return AOD?0xFFFFFFFF:colour;}
void px(float x,float y,float w,float hh,int colour){P.setColor(col(colour));C.drawRect(OX+x*S,OY+y*S,OX+(x+w)*S,OY+(y+hh)*S,P);}
void tree(float x,float y){px(x+6,y+14,4,14,0xFF6B3A1F);px(x,y,16,16,0xFF1E7A34);px(x+3,y-6,10,8,0xFF2FA84F);}
void deer(float x,float y){px(x,y,22,10,0xFFB07A45);px(x+18,y-8,8,9,0xFFB07A45);px(x+22,y-14,2,7,0xFFE8D8A8);px(x+26,y-14,2,7,0xFFE8D8A8);
int leg=(int)((t/4)%2)*4;px(x+2,y+10,3,9,0xFF8A5A30);px(x+16,y+10,3,9-leg,0xFF8A5A30);px(x-4,y,5,4,0xFFFFFFFF);}
void wolf(float x,float y){px(x,y,24,9,0xFF777777);px(x-8,y-5,9,8,0xFF888888);px(x-12,y-2,5,3,0xFF555555);px(x+22,y-4,8,3,0xFF666666);
int leg=(int)((t/4)%2)*4;px(x+3,y+9,3,8,0xFF555555);px(x+17,y+9,3,8-leg,0xFF555555);}
void man(float x,float y,boolean arms,boolean shoot){
int bob=(int)((t/5)%2)*2;px(x+4,y+bob,8,8,0xFFFFCC99);px(x+3,y+bob-3,10,4,0xFF224422);
px(x+3,y+8+bob,10,12,0xFF2E7D32);px(x+3,y+20,4,10-bob,0xFF334455);px(x+9,y+20+bob,4,10-bob,0xFF334455);
if(arms){px(x-4,y+2,4,10,0xFFFFCC99);px(x+16,y+2,4,10,0xFFFFCC99);}
else if(shoot){px(x+12,y+9,16,3,0xFF222222);px(x+28,y+7,6,6,0xFFFFFF00);}
else{px(x-2,y+9,4,10,0xFFFFCC99);px(x+14,y+9,4,10,0xFFFFCC99);px(x+15,y+6,3,14,0xFF222222);}}
void draw(){SurfaceHolder holder=getSurfaceHolder();Canvas c=null;
try{c=holder.lockCanvas();if(c==null)return;C=c;t++;
AOD="aod".equals(getSharedPreferences("a",0).getString("mode","colour"));
int W=c.getWidth(),H=c.getHeight();S=Math.min(W/180f,H/320f);OX=(W-180*S)/2;OY=(H-320*S)/2;
c.drawColor(AOD?Color.BLACK:0xFF0B3D1E);
if(!AOD){px(65,0,50,320,0xFF8A6B42);px(83,0,14,320,0xFFA07B4F);}
for(int i=0;i<8;i++){float y=((i*53+(int)(t*2))%360)-40;tree(8,y);tree(150,y+24);}
long age=t-eventT;boolean unlock="unlock".equals(event)&&age<90;
boolean shoot=unlock&&age<25;boolean praised=unlock&&age>=45;
float run=unlock?age*2.2f:0;
deer(((t*1.4f)%260)-40+run,120);
wolf(220-((t*1.1f)%260)-run,185);
if(unlock&&age>=15&&age<75)for(int i=0;i<6;i++){float bx=30+i*22,by=55-((age-15)+i*3)%45;int flap=(int)((t/3)%2)*4;px(bx,by,5,3,0xFFFFFFFF);px(bx-5,by-flap,5,2,0xFFDDDDDD);px(bx+5,by-flap,5,2,0xFFDDDDDD);}
if("charge".equals(event)&&age<120){px(72,272,20,5,0xFF6B3A1F);px(78,258-((int)t%4),8,14,0xFFFF7722);px(81,252-((int)t%3),3,8,0xFFFFFF00);}
man(82,252,praised,shoot);
if(praised){px(62,232,4,4,0xFFFFFF00);px(112,232,4,4,0xFFFFFF00);px(87,222,4,4,0xFFFFFF00);}
if(AOD){P.setColor(Color.WHITE);P.setTextSize(16*S);P.setTextAlign(Paint.Align.CENTER);
Calendar cal=Calendar.getInstance();String time=String.format("%02d:%02d",cal.get(Calendar.HOUR_OF_DAY),cal.get(Calendar.MINUTE));
c.drawText(time,W/2,OY+28*S,P);}
}catch(Exception e){}finally{if(c!=null)try{holder.unlockCanvasAndPost(c);}catch(Exception e){}}}
}}
