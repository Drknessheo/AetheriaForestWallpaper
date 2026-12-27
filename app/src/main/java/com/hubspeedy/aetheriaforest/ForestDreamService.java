package com.hubspeedy.aetheriaforest;
import android.service.dreams.DreamService;
import android.view.*;import android.graphics.*;import android.os.*;import java.util.*;
public class ForestDreamService extends DreamService{
Handler h=new Handler(Looper.getMainLooper());long t=0;DreamView v;
Runnable loop=new Runnable(){public void run(){t++;if(v!=null)v.invalidate();h.postDelayed(this,50);}};
public void onDreamingStarted(){super.onDreamingStarted();setInteractive(true);setFullscreen(true);v=new DreamView();setContentView(v);h.post(loop);}
public void onDreamingStopped(){h.removeCallbacks(loop);super.onDreamingStopped();}
class DreamView extends View{
DreamView(){super(ForestDreamService.this);}
float S,OX,OY;Canvas C;Paint P=new Paint();boolean AOD;
int col(int c){return AOD?0xFFFFFFFF:c;}
void px(float x,float y,float w,float hh,int colour){P.setColor(col(colour));C.drawRect(OX+x*S,OY+y*S,OX+(x+w)*S,OY+(y+hh)*S,P);}
void tree(float x,float y){px(x+6,y+14,4,14,0xFF6B3A1F);px(x,y,16,16,0xFF1E7A34);px(x+3,y-6,10,8,0xFF2FA84F);}
protected void onDraw(Canvas c){C=c;AOD="aod".equals(getSharedPreferences("a",0).getString("mode","colour"));
int W=getWidth(),H=getHeight();S=Math.min(W/180f,H/320f);OX=(W-180*S)/2;OY=(H-320*S)/2;
c.drawColor(AOD?Color.BLACK:0xFF0B3D1E);
if(!AOD){px(65,0,50,320,0xFF8A6B42);px(83,0,14,320,0xFFA07B4F);}
for(int i=0;i<8;i++){float y=((i*53+(int)(t*2))%360)-40;tree(8,y);tree(150,y+24);}
// deer
float dx=((t*1.4f)%260)-40;px(dx,120,22,10,0xFFB07A45);px(dx+18,112,8,9,0xFFB07A45);px(dx+22,106,2,7,0xFFE8D8A8);px(dx+2,130,3,9,0xFF8A5A30);px(dx+16,130,3,9,0xFF8A5A30);
// wolf
float wx=220-((t*1.1f)%260);px(wx,185,24,9,0xFF777777);px(wx-8,180,9,8,0xFF888888);px(wx+3,194,3,8,0xFF555555);px(wx+17,194,3,8,0xFF555555);
// man
int bob=(int)((t/5)%2)*2;px(86,252+bob,8,8,0xFFFFCC99);px(85,249+bob,10,4,0xFF224422);px(85,260+bob,10,12,0xFF2E7D32);px(85,272,4,10-bob,0xFF334455);px(91,272+bob,4,10-bob,0xFF334455);px(97,258,3,14,0xFF222222);
if(AOD){P.setColor(Color.WHITE);P.setTextSize(16*S);P.setTextAlign(Paint.Align.CENTER);
Calendar cal=Calendar.getInstance();c.drawText(String.format("%02d:%02d",cal.get(Calendar.HOUR_OF_DAY),cal.get(Calendar.MINUTE)),W/2,OY+28*S,P);}
}}}
