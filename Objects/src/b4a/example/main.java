package b4a.example;


import anywheresoftware.b4a.B4AMenuItem;
import android.app.Activity;
import android.os.Bundle;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.B4AActivity;
import anywheresoftware.b4a.ObjectWrapper;
import anywheresoftware.b4a.objects.ActivityWrapper;
import java.lang.reflect.InvocationTargetException;
import anywheresoftware.b4a.B4AUncaughtException;
import anywheresoftware.b4a.debug.*;
import java.lang.ref.WeakReference;

public class main extends Activity implements B4AActivity{
	public static main mostCurrent;
	static boolean afterFirstLayout;
	static boolean isFirst = true;
    private static boolean processGlobalsRun = false;
	BALayout layout;
	public static BA processBA;
	BA activityBA;
    ActivityWrapper _activity;
    java.util.ArrayList<B4AMenuItem> menuItems;
	public static final boolean fullScreen = false;
	public static final boolean includeTitle = true;
    public static WeakReference<Activity> previousOne;
    public static boolean dontPause;

	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
        mostCurrent = this;
		if (processBA == null) {
			processBA = new anywheresoftware.b4a.ShellBA(this.getApplicationContext(), null, null, "b4a.example", "b4a.example.main");
			processBA.loadHtSubs(this.getClass());
	        float deviceScale = getApplicationContext().getResources().getDisplayMetrics().density;
	        BALayout.setDeviceScale(deviceScale);
            
		}
		else if (previousOne != null) {
			Activity p = previousOne.get();
			if (p != null && p != this) {
                BA.LogInfo("Killing previous instance (main).");
				p.finish();
			}
		}
        processBA.setActivityPaused(true);
        processBA.runHook("oncreate", this, null);
		if (!includeTitle) {
        	this.getWindow().requestFeature(android.view.Window.FEATURE_NO_TITLE);
        }
        if (fullScreen) {
        	getWindow().setFlags(android.view.WindowManager.LayoutParams.FLAG_FULLSCREEN,   
        			android.view.WindowManager.LayoutParams.FLAG_FULLSCREEN);
        }
		
        processBA.sharedProcessBA.activityBA = null;
		layout = new BALayout(this);
		setContentView(layout);
		afterFirstLayout = false;
        WaitForLayout wl = new WaitForLayout();
        if (anywheresoftware.b4a.objects.ServiceHelper.StarterHelper.startFromActivity(this, processBA, wl, false))
		    BA.handler.postDelayed(wl, 5);

	}
	static class WaitForLayout implements Runnable {
		public void run() {
			if (afterFirstLayout)
				return;
			if (mostCurrent == null)
				return;
            
			if (mostCurrent.layout.getWidth() == 0) {
				BA.handler.postDelayed(this, 5);
				return;
			}
			mostCurrent.layout.getLayoutParams().height = mostCurrent.layout.getHeight();
			mostCurrent.layout.getLayoutParams().width = mostCurrent.layout.getWidth();
			afterFirstLayout = true;
			mostCurrent.afterFirstLayout();
		}
	}
	private void afterFirstLayout() {
        if (this != mostCurrent)
			return;
		activityBA = new BA(this, layout, processBA, "b4a.example", "b4a.example.main");
        
        processBA.sharedProcessBA.activityBA = new java.lang.ref.WeakReference<BA>(activityBA);
        anywheresoftware.b4a.objects.ViewWrapper.lastId = 0;
        _activity = new ActivityWrapper(activityBA, "activity");
        anywheresoftware.b4a.Msgbox.isDismissing = false;
        if (BA.isShellModeRuntimeCheck(processBA)) {
			if (isFirst)
				processBA.raiseEvent2(null, true, "SHELL", false);
			processBA.raiseEvent2(null, true, "CREATE", true, "b4a.example.main", processBA, activityBA, _activity, anywheresoftware.b4a.keywords.Common.Density, mostCurrent);
			_activity.reinitializeForShell(activityBA, "activity");
		}
        initializeProcessGlobals();		
        initializeGlobals();
        
        BA.LogInfo("** Activity (main) Create " + (isFirst ? "(first time)" : "") + " **");
        processBA.raiseEvent2(null, true, "activity_create", false, isFirst);
		isFirst = false;
		if (this != mostCurrent)
			return;
        processBA.setActivityPaused(false);
        BA.LogInfo("** Activity (main) Resume **");
        processBA.raiseEvent(null, "activity_resume");
        if (android.os.Build.VERSION.SDK_INT >= 11) {
			try {
				android.app.Activity.class.getMethod("invalidateOptionsMenu").invoke(this,(Object[]) null);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

	}
	public void addMenuItem(B4AMenuItem item) {
		if (menuItems == null)
			menuItems = new java.util.ArrayList<B4AMenuItem>();
		menuItems.add(item);
	}
	@Override
	public boolean onCreateOptionsMenu(android.view.Menu menu) {
		super.onCreateOptionsMenu(menu);
        try {
            if (processBA.subExists("activity_actionbarhomeclick")) {
                Class.forName("android.app.ActionBar").getMethod("setHomeButtonEnabled", boolean.class).invoke(
                    getClass().getMethod("getActionBar").invoke(this), true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (processBA.runHook("oncreateoptionsmenu", this, new Object[] {menu}))
            return true;
		if (menuItems == null)
			return false;
		for (B4AMenuItem bmi : menuItems) {
			android.view.MenuItem mi = menu.add(bmi.title);
			if (bmi.drawable != null)
				mi.setIcon(bmi.drawable);
            if (android.os.Build.VERSION.SDK_INT >= 11) {
				try {
                    if (bmi.addToBar) {
				        android.view.MenuItem.class.getMethod("setShowAsAction", int.class).invoke(mi, 1);
                    }
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			mi.setOnMenuItemClickListener(new B4AMenuItemsClickListener(bmi.eventName.toLowerCase(BA.cul)));
		}
        
		return true;
	}   
 @Override
 public boolean onOptionsItemSelected(android.view.MenuItem item) {
    if (item.getItemId() == 16908332) {
        processBA.raiseEvent(null, "activity_actionbarhomeclick");
        return true;
    }
    else
        return super.onOptionsItemSelected(item); 
}
@Override
 public boolean onPrepareOptionsMenu(android.view.Menu menu) {
    super.onPrepareOptionsMenu(menu);
    processBA.runHook("onprepareoptionsmenu", this, new Object[] {menu});
    return true;
    
 }
 protected void onStart() {
    super.onStart();
    processBA.runHook("onstart", this, null);
}
 protected void onStop() {
    super.onStop();
    processBA.runHook("onstop", this, null);
}
    public void onWindowFocusChanged(boolean hasFocus) {
       super.onWindowFocusChanged(hasFocus);
       if (processBA.subExists("activity_windowfocuschanged"))
           processBA.raiseEvent2(null, true, "activity_windowfocuschanged", false, hasFocus);
    }
	private class B4AMenuItemsClickListener implements android.view.MenuItem.OnMenuItemClickListener {
		private final String eventName;
		public B4AMenuItemsClickListener(String eventName) {
			this.eventName = eventName;
		}
		public boolean onMenuItemClick(android.view.MenuItem item) {
			processBA.raiseEventFromUI(item.getTitle(), eventName + "_click");
			return true;
		}
	}
    public static Class<?> getObject() {
		return main.class;
	}
    private Boolean onKeySubExist = null;
    private Boolean onKeyUpSubExist = null;
	@Override
	public boolean onKeyDown(int keyCode, android.view.KeyEvent event) {
        if (processBA.runHook("onkeydown", this, new Object[] {keyCode, event}))
            return true;
		if (onKeySubExist == null)
			onKeySubExist = processBA.subExists("activity_keypress");
		if (onKeySubExist) {
			if (keyCode == anywheresoftware.b4a.keywords.constants.KeyCodes.KEYCODE_BACK &&
					android.os.Build.VERSION.SDK_INT >= 18) {
				HandleKeyDelayed hk = new HandleKeyDelayed();
				hk.kc = keyCode;
				BA.handler.post(hk);
				return true;
			}
			else {
				boolean res = new HandleKeyDelayed().runDirectly(keyCode);
				if (res)
					return true;
			}
		}
		return super.onKeyDown(keyCode, event);
	}
	private class HandleKeyDelayed implements Runnable {
		int kc;
		public void run() {
			runDirectly(kc);
		}
		public boolean runDirectly(int keyCode) {
			Boolean res =  (Boolean)processBA.raiseEvent2(_activity, false, "activity_keypress", false, keyCode);
			if (res == null || res == true) {
                return true;
            }
            else if (keyCode == anywheresoftware.b4a.keywords.constants.KeyCodes.KEYCODE_BACK) {
				finish();
				return true;
			}
            return false;
		}
		
	}
    @Override
	public boolean onKeyUp(int keyCode, android.view.KeyEvent event) {
        if (processBA.runHook("onkeyup", this, new Object[] {keyCode, event}))
            return true;
		if (onKeyUpSubExist == null)
			onKeyUpSubExist = processBA.subExists("activity_keyup");
		if (onKeyUpSubExist) {
			Boolean res =  (Boolean)processBA.raiseEvent2(_activity, false, "activity_keyup", false, keyCode);
			if (res == null || res == true)
				return true;
		}
		return super.onKeyUp(keyCode, event);
	}
	@Override
	public void onNewIntent(android.content.Intent intent) {
        super.onNewIntent(intent);
		this.setIntent(intent);
        processBA.runHook("onnewintent", this, new Object[] {intent});
	}
    @Override 
	public void onPause() {
		super.onPause();
        if (_activity == null)
            return;
        if (this != mostCurrent)
			return;
		anywheresoftware.b4a.Msgbox.dismiss(true);
        if (!dontPause)
            BA.LogInfo("** Activity (main) Pause, UserClosed = " + activityBA.activity.isFinishing() + " **");
        else
            BA.LogInfo("** Activity (main) Pause event (activity is not paused). **");
        if (mostCurrent != null)
            processBA.raiseEvent2(_activity, true, "activity_pause", false, activityBA.activity.isFinishing());		
        if (!dontPause) {
            processBA.setActivityPaused(true);
            mostCurrent = null;
        }

        if (!activityBA.activity.isFinishing())
			previousOne = new WeakReference<Activity>(this);
        anywheresoftware.b4a.Msgbox.isDismissing = false;
        processBA.runHook("onpause", this, null);
	}

	@Override
	public void onDestroy() {
        super.onDestroy();
		previousOne = null;
        processBA.runHook("ondestroy", this, null);
	}
    @Override 
	public void onResume() {
		super.onResume();
        mostCurrent = this;
        anywheresoftware.b4a.Msgbox.isDismissing = false;
        if (activityBA != null) { //will be null during activity create (which waits for AfterLayout).
        	ResumeMessage rm = new ResumeMessage(mostCurrent);
        	BA.handler.post(rm);
        }
        processBA.runHook("onresume", this, null);
	}
    private static class ResumeMessage implements Runnable {
    	private final WeakReference<Activity> activity;
    	public ResumeMessage(Activity activity) {
    		this.activity = new WeakReference<Activity>(activity);
    	}
		public void run() {
            main mc = mostCurrent;
			if (mc == null || mc != activity.get())
				return;
			processBA.setActivityPaused(false);
            BA.LogInfo("** Activity (main) Resume **");
            if (mc != mostCurrent)
                return;
		    processBA.raiseEvent(mc._activity, "activity_resume", (Object[])null);
		}
    }
	@Override
	protected void onActivityResult(int requestCode, int resultCode,
	      android.content.Intent data) {
		processBA.onActivityResult(requestCode, resultCode, data);
        processBA.runHook("onactivityresult", this, new Object[] {requestCode, resultCode});
	}
	private static void initializeGlobals() {
		processBA.raiseEvent2(null, true, "globals", false, (Object[])null);
	}
    public void onRequestPermissionsResult(int requestCode,
        String permissions[], int[] grantResults) {
        for (int i = 0;i < permissions.length;i++) {
            Object[] o = new Object[] {permissions[i], grantResults[i] == 0};
            processBA.raiseEventFromDifferentThread(null,null, 0, "activity_permissionresult", true, o);
        }
            
    }



public static void initializeProcessGlobals() {
    
    if (main.processGlobalsRun == false) {
	    main.processGlobalsRun = true;
		try {
		        		
        } catch (Exception e) {
			throw new RuntimeException(e);
		}
    }
}
public static boolean isAnyActivityVisible() {
    boolean vis = false;
vis = vis | (main.mostCurrent != null);
return vis;}

private static BA killProgramHelper(BA ba) {
    if (ba == null)
        return null;
    anywheresoftware.b4a.BA.SharedProcessBA sharedProcessBA = ba.sharedProcessBA;
    if (sharedProcessBA == null || sharedProcessBA.activityBA == null)
        return null;
    return sharedProcessBA.activityBA.get();
}
public static void killProgram() {
     {
            Activity __a = null;
            if (main.previousOne != null) {
				__a = main.previousOne.get();
			}
            else {
                BA ba = killProgramHelper(main.mostCurrent == null ? null : main.mostCurrent.processBA);
                if (ba != null) __a = ba.activity;
            }
            if (__a != null)
				__a.finish();}

BA.applicationContext.stopService(new android.content.Intent(BA.applicationContext, starter.class));
}
public anywheresoftware.b4a.keywords.Common __c = null;
public static anywheresoftware.b4a.objects.B4XViewWrapper.XUI _xui = null;
public anywheresoftware.b4a.objects.EditTextWrapper _txtid = null;
public anywheresoftware.b4a.objects.EditTextWrapper _txtname = null;
public anywheresoftware.b4a.objects.EditTextWrapper _txtemail = null;
public b4a.example.starter _starter = null;
public b4a.example.httputils2service _httputils2service = null;
public static String  _activity_create(boolean _firsttime) throws Exception{
RDebugUtils.currentModule="main";
if (Debug.shouldDelegate(mostCurrent.activityBA, "activity_create", false))
	 {return ((String) Debug.delegate(mostCurrent.activityBA, "activity_create", new Object[] {_firsttime}));}
RDebugUtils.currentLine=131072;
 //BA.debugLineNum = 131072;BA.debugLine="Sub Activity_Create(FirstTime As Boolean)";
RDebugUtils.currentLine=131073;
 //BA.debugLineNum = 131073;BA.debugLine="Activity.LoadLayout(\"Layout\")";
mostCurrent._activity.LoadLayout("Layout",mostCurrent.activityBA);
RDebugUtils.currentLine=131074;
 //BA.debugLineNum = 131074;BA.debugLine="End Sub";
return "";
}
public static String  _activity_pause(boolean _userclosed) throws Exception{
RDebugUtils.currentModule="main";
RDebugUtils.currentLine=262144;
 //BA.debugLineNum = 262144;BA.debugLine="Sub Activity_Pause (UserClosed As Boolean)";
RDebugUtils.currentLine=262146;
 //BA.debugLineNum = 262146;BA.debugLine="End Sub";
return "";
}
public static String  _activity_resume() throws Exception{
RDebugUtils.currentModule="main";
if (Debug.shouldDelegate(mostCurrent.activityBA, "activity_resume", false))
	 {return ((String) Debug.delegate(mostCurrent.activityBA, "activity_resume", null));}
RDebugUtils.currentLine=196608;
 //BA.debugLineNum = 196608;BA.debugLine="Sub Activity_Resume";
RDebugUtils.currentLine=196610;
 //BA.debugLineNum = 196610;BA.debugLine="End Sub";
return "";
}
public static void  _button1_click() throws Exception{
RDebugUtils.currentModule="main";
if (Debug.shouldDelegate(mostCurrent.activityBA, "button1_click", false))
	 {Debug.delegate(mostCurrent.activityBA, "button1_click", null); return;}
ResumableSub_Button1_Click rsub = new ResumableSub_Button1_Click(null);
rsub.resume(processBA, null);
}
public static class ResumableSub_Button1_Click extends BA.ResumableSub {
public ResumableSub_Button1_Click(b4a.example.main parent) {
this.parent = parent;
}
b4a.example.main parent;
b4a.example.httpjob _j = null;
b4a.example.httpjob _j2 = null;
String _json = "";
anywheresoftware.b4a.objects.collections.JSONParser _jsondeserializer = null;
anywheresoftware.b4a.objects.collections.List _lista = null;
anywheresoftware.b4a.objects.collections.List _listausuarios = null;
int _i = 0;
anywheresoftware.b4a.objects.collections.Map _mapa = null;
b4a.example.usuario _user = null;
b4a.example.usuario _usr = null;
int step12;
int limit12;
int step23;
int limit23;

@Override
public void resume(BA ba, Object[] result) throws Exception{
RDebugUtils.currentModule="main";

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
RDebugUtils.currentLine=327686;
 //BA.debugLineNum = 327686;BA.debugLine="Dim j As HttpJob";
_j = new b4a.example.httpjob();
RDebugUtils.currentLine=327687;
 //BA.debugLineNum = 327687;BA.debugLine="j.Initialize(\"\", Me)";
_j._initialize /*String*/ (null,processBA,"",main.getObject());
RDebugUtils.currentLine=327688;
 //BA.debugLineNum = 327688;BA.debugLine="j.Download(\"https://webapplication1-cy9n.onrender";
_j._download /*String*/ (null,"https://webapplication1-cy9n.onrender.com/api/Users");
RDebugUtils.currentLine=327689;
 //BA.debugLineNum = 327689;BA.debugLine="Wait For (j) JobDone(j2 As HttpJob)";
anywheresoftware.b4a.keywords.Common.WaitFor("jobdone", processBA, new anywheresoftware.b4a.shell.DebugResumableSub.DelegatableResumableSub(this, "main", "button1_click"), (Object)(_j));
this.state = 13;
return;
case 13:
//C
this.state = 1;
_j2 = (b4a.example.httpjob) result[0];
;
RDebugUtils.currentLine=327690;
 //BA.debugLineNum = 327690;BA.debugLine="If j2.Success Then";
if (true) break;

case 1:
//if
this.state = 8;
if (_j2._success /*boolean*/ ) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
RDebugUtils.currentLine=327691;
 //BA.debugLineNum = 327691;BA.debugLine="Dim json As String = j2.GetString";
_json = _j2._getstring /*String*/ (null);
RDebugUtils.currentLine=327692;
 //BA.debugLineNum = 327692;BA.debugLine="Dim jsonDeserializer As JSONParser";
_jsondeserializer = new anywheresoftware.b4a.objects.collections.JSONParser();
RDebugUtils.currentLine=327693;
 //BA.debugLineNum = 327693;BA.debugLine="jsonDeserializer.Initialize( json )";
_jsondeserializer.Initialize(_json);
RDebugUtils.currentLine=327694;
 //BA.debugLineNum = 327694;BA.debugLine="Dim lista As List = jsonDeserializer.NextArray";
_lista = new anywheresoftware.b4a.objects.collections.List();
_lista = _jsondeserializer.NextArray();
RDebugUtils.currentLine=327695;
 //BA.debugLineNum = 327695;BA.debugLine="Dim listaUsuarios As List";
_listausuarios = new anywheresoftware.b4a.objects.collections.List();
RDebugUtils.currentLine=327696;
 //BA.debugLineNum = 327696;BA.debugLine="listaUsuarios.Initialize";
_listausuarios.Initialize();
RDebugUtils.currentLine=327697;
 //BA.debugLineNum = 327697;BA.debugLine="For i = 0 To lista.Size -1";
if (true) break;

case 4:
//for
this.state = 7;
step12 = 1;
limit12 = (int) (_lista.getSize()-1);
_i = (int) (0) ;
this.state = 14;
if (true) break;

case 14:
//C
this.state = 7;
if ((step12 > 0 && _i <= limit12) || (step12 < 0 && _i >= limit12)) this.state = 6;
if (true) break;

case 15:
//C
this.state = 14;
_i = ((int)(0 + _i + step12)) ;
if (true) break;

case 6:
//C
this.state = 15;
RDebugUtils.currentLine=327698;
 //BA.debugLineNum = 327698;BA.debugLine="Dim mapa As Map = lista.Get(i)";
_mapa = new anywheresoftware.b4a.objects.collections.Map();
_mapa = (anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(_lista.Get(_i)));
RDebugUtils.currentLine=327699;
 //BA.debugLineNum = 327699;BA.debugLine="Dim user As Usuario";
_user = new b4a.example.usuario();
RDebugUtils.currentLine=327700;
 //BA.debugLineNum = 327700;BA.debugLine="user.Initialize";
_user._initialize /*String*/ (null,processBA);
RDebugUtils.currentLine=327701;
 //BA.debugLineNum = 327701;BA.debugLine="user.Id = mapa.Get(\"id\")";
_user._id /*int*/  = (int)(BA.ObjectToNumber(_mapa.Get((Object)("id"))));
RDebugUtils.currentLine=327702;
 //BA.debugLineNum = 327702;BA.debugLine="user.Name = mapa.Get(\"name\")";
_user._name /*String*/  = BA.ObjectToString(_mapa.Get((Object)("name")));
RDebugUtils.currentLine=327703;
 //BA.debugLineNum = 327703;BA.debugLine="user.Email = mapa.Get(\"email\")";
_user._email /*String*/  = BA.ObjectToString(_mapa.Get((Object)("email")));
RDebugUtils.currentLine=327704;
 //BA.debugLineNum = 327704;BA.debugLine="listaUsuarios.Add(user)";
_listausuarios.Add((Object)(_user));
 if (true) break;
if (true) break;

case 7:
//C
this.state = 8;
;
 if (true) break;

case 8:
//C
this.state = 9;
;
RDebugUtils.currentLine=327707;
 //BA.debugLineNum = 327707;BA.debugLine="j.Release";
_j._release /*String*/ (null);
RDebugUtils.currentLine=327710;
 //BA.debugLineNum = 327710;BA.debugLine="For i = 0 To listaUsuarios.Size - 1";
if (true) break;

case 9:
//for
this.state = 12;
step23 = 1;
limit23 = (int) (_listausuarios.getSize()-1);
_i = (int) (0) ;
this.state = 16;
if (true) break;

case 16:
//C
this.state = 12;
if ((step23 > 0 && _i <= limit23) || (step23 < 0 && _i >= limit23)) this.state = 11;
if (true) break;

case 17:
//C
this.state = 16;
_i = ((int)(0 + _i + step23)) ;
if (true) break;

case 11:
//C
this.state = 17;
RDebugUtils.currentLine=327711;
 //BA.debugLineNum = 327711;BA.debugLine="Dim usr As Usuario = listaUsuarios.Get(i)";
_usr = (b4a.example.usuario)(_listausuarios.Get(_i));
RDebugUtils.currentLine=327712;
 //BA.debugLineNum = 327712;BA.debugLine="Log( usr.Id )";
anywheresoftware.b4a.keywords.Common.LogImpl("2327712",BA.NumberToString(_usr._id /*int*/ ),0);
RDebugUtils.currentLine=327713;
 //BA.debugLineNum = 327713;BA.debugLine="Log( usr.Name )";
anywheresoftware.b4a.keywords.Common.LogImpl("2327713",_usr._name /*String*/ ,0);
RDebugUtils.currentLine=327714;
 //BA.debugLineNum = 327714;BA.debugLine="Log( usr.Email )";
anywheresoftware.b4a.keywords.Common.LogImpl("2327714",_usr._email /*String*/ ,0);
RDebugUtils.currentLine=327715;
 //BA.debugLineNum = 327715;BA.debugLine="Log( \"-------------------------------\")";
anywheresoftware.b4a.keywords.Common.LogImpl("2327715","-------------------------------",0);
 if (true) break;
if (true) break;

case 12:
//C
this.state = -1;
;
RDebugUtils.currentLine=327718;
 //BA.debugLineNum = 327718;BA.debugLine="xui.MsgboxAsync(\"Hello world!\", \"B4X\")";
parent._xui.MsgboxAsync(processBA,BA.ObjectToCharSequence("Hello world!"),BA.ObjectToCharSequence("B4X"));
RDebugUtils.currentLine=327719;
 //BA.debugLineNum = 327719;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public static void  _cmdcreate_click() throws Exception{
RDebugUtils.currentModule="main";
if (Debug.shouldDelegate(mostCurrent.activityBA, "cmdcreate_click", false))
	 {Debug.delegate(mostCurrent.activityBA, "cmdcreate_click", null); return;}
ResumableSub_cmdCreate_Click rsub = new ResumableSub_cmdCreate_Click(null);
rsub.resume(processBA, null);
}
public static class ResumableSub_cmdCreate_Click extends BA.ResumableSub {
public ResumableSub_cmdCreate_Click(b4a.example.main parent) {
this.parent = parent;
}
b4a.example.main parent;
b4a.example.usuario _user = null;
String _json = "";
b4a.example.httpjob _api = null;
b4a.example.httpjob _result = null;
anywheresoftware.b4a.objects.collections.JSONParser _jsondeserializer = null;
anywheresoftware.b4a.objects.collections.Map _usermap = null;

@Override
public void resume(BA ba, Object[] result) throws Exception{
RDebugUtils.currentModule="main";

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
RDebugUtils.currentLine=3538945;
 //BA.debugLineNum = 3538945;BA.debugLine="Dim user As Usuario";
_user = new b4a.example.usuario();
RDebugUtils.currentLine=3538948;
 //BA.debugLineNum = 3538948;BA.debugLine="Dim json As String = File.ReadString( File.DirAss";
_json = anywheresoftware.b4a.keywords.Common.File.ReadString(anywheresoftware.b4a.keywords.Common.File.getDirAssets(),"user.json");
RDebugUtils.currentLine=3538949;
 //BA.debugLineNum = 3538949;BA.debugLine="json = json.Replace(\"[name]\", txtName.Text )";
_json = _json.replace("[name]",parent.mostCurrent._txtname.getText());
RDebugUtils.currentLine=3538950;
 //BA.debugLineNum = 3538950;BA.debugLine="json = json.Replace(\"[email]\", txtEmail.Text )";
_json = _json.replace("[email]",parent.mostCurrent._txtemail.getText());
RDebugUtils.currentLine=3538953;
 //BA.debugLineNum = 3538953;BA.debugLine="Dim api As HttpJob";
_api = new b4a.example.httpjob();
RDebugUtils.currentLine=3538954;
 //BA.debugLineNum = 3538954;BA.debugLine="api.Initialize(\"\", Me)";
_api._initialize /*String*/ (null,processBA,"",main.getObject());
RDebugUtils.currentLine=3538955;
 //BA.debugLineNum = 3538955;BA.debugLine="api.PostString(\"https://webapplication1-cy9n.onre";
_api._poststring /*String*/ (null,"https://webapplication1-cy9n.onrender.com/api/Users",_json);
RDebugUtils.currentLine=3538956;
 //BA.debugLineNum = 3538956;BA.debugLine="api.GetRequest.SetContentType(\"application/json\")";
_api._getrequest /*anywheresoftware.b4h.okhttp.OkHttpClientWrapper.OkHttpRequest*/ (null).SetContentType("application/json");
RDebugUtils.currentLine=3538957;
 //BA.debugLineNum = 3538957;BA.debugLine="wait for (api) JobDone( result As HttpJob )";
anywheresoftware.b4a.keywords.Common.WaitFor("jobdone", processBA, new anywheresoftware.b4a.shell.DebugResumableSub.DelegatableResumableSub(this, "main", "cmdcreate_click"), (Object)(_api));
this.state = 11;
return;
case 11:
//C
this.state = 1;
_result = (b4a.example.httpjob) result[0];
;
RDebugUtils.currentLine=3538958;
 //BA.debugLineNum = 3538958;BA.debugLine="If result.Success Then";
if (true) break;

case 1:
//if
this.state = 4;
if (_result._success /*boolean*/ ) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
RDebugUtils.currentLine=3538959;
 //BA.debugLineNum = 3538959;BA.debugLine="json = result.GetString";
_json = _result._getstring /*String*/ (null);
RDebugUtils.currentLine=3538960;
 //BA.debugLineNum = 3538960;BA.debugLine="Dim jsonDeserializer As JSONParser";
_jsondeserializer = new anywheresoftware.b4a.objects.collections.JSONParser();
RDebugUtils.currentLine=3538961;
 //BA.debugLineNum = 3538961;BA.debugLine="jsonDeserializer.Initialize(json)";
_jsondeserializer.Initialize(_json);
RDebugUtils.currentLine=3538962;
 //BA.debugLineNum = 3538962;BA.debugLine="Dim userMap As Map = jsonDeserializer.NextObject";
_usermap = new anywheresoftware.b4a.objects.collections.Map();
_usermap = _jsondeserializer.NextObject();
RDebugUtils.currentLine=3538964;
 //BA.debugLineNum = 3538964;BA.debugLine="user.Initialize";
_user._initialize /*String*/ (null,processBA);
RDebugUtils.currentLine=3538965;
 //BA.debugLineNum = 3538965;BA.debugLine="user.Id = userMap.Get(\"id\")";
_user._id /*int*/  = (int)(BA.ObjectToNumber(_usermap.Get((Object)("id"))));
RDebugUtils.currentLine=3538966;
 //BA.debugLineNum = 3538966;BA.debugLine="user.Name = userMap.Get(\"name\")";
_user._name /*String*/  = BA.ObjectToString(_usermap.Get((Object)("name")));
RDebugUtils.currentLine=3538967;
 //BA.debugLineNum = 3538967;BA.debugLine="user.Email = userMap.Get(\"email\")";
_user._email /*String*/  = BA.ObjectToString(_usermap.Get((Object)("email")));
 if (true) break;

case 4:
//C
this.state = 5;
;
RDebugUtils.currentLine=3538969;
 //BA.debugLineNum = 3538969;BA.debugLine="api.Release";
_api._release /*String*/ (null);
RDebugUtils.currentLine=3538972;
 //BA.debugLineNum = 3538972;BA.debugLine="If user.IsInitialized Then";
if (true) break;

case 5:
//if
this.state = 10;
if (_user.IsInitialized /*boolean*/ ()) { 
this.state = 7;
}else {
this.state = 9;
}if (true) break;

case 7:
//C
this.state = 10;
RDebugUtils.currentLine=3538973;
 //BA.debugLineNum = 3538973;BA.debugLine="txtId.Text = user.Id";
parent.mostCurrent._txtid.setText(BA.ObjectToCharSequence(_user._id /*int*/ ));
RDebugUtils.currentLine=3538974;
 //BA.debugLineNum = 3538974;BA.debugLine="xui.MsgboxAsync(\"usuario creado\", \"Ok\")";
parent._xui.MsgboxAsync(processBA,BA.ObjectToCharSequence("usuario creado"),BA.ObjectToCharSequence("Ok"));
 if (true) break;

case 9:
//C
this.state = 10;
RDebugUtils.currentLine=3538976;
 //BA.debugLineNum = 3538976;BA.debugLine="xui.MsgboxAsync(\"no se pudo crear el usuario\", \"";
parent._xui.MsgboxAsync(processBA,BA.ObjectToCharSequence("no se pudo crear el usuario"),BA.ObjectToCharSequence("Error"));
 if (true) break;

case 10:
//C
this.state = -1;
;
RDebugUtils.currentLine=3538978;
 //BA.debugLineNum = 3538978;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public static void  _cmddelete_click() throws Exception{
RDebugUtils.currentModule="main";
if (Debug.shouldDelegate(mostCurrent.activityBA, "cmddelete_click", false))
	 {Debug.delegate(mostCurrent.activityBA, "cmddelete_click", null); return;}
ResumableSub_cmdDelete_Click rsub = new ResumableSub_cmdDelete_Click(null);
rsub.resume(processBA, null);
}
public static class ResumableSub_cmdDelete_Click extends BA.ResumableSub {
public ResumableSub_cmdDelete_Click(b4a.example.main parent) {
this.parent = parent;
}
b4a.example.main parent;
b4a.example.httpjob _api = null;
b4a.example.httpjob _result = null;

@Override
public void resume(BA ba, Object[] result) throws Exception{
RDebugUtils.currentModule="main";

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
RDebugUtils.currentLine=3670018;
 //BA.debugLineNum = 3670018;BA.debugLine="Dim api As HttpJob";
_api = new b4a.example.httpjob();
RDebugUtils.currentLine=3670019;
 //BA.debugLineNum = 3670019;BA.debugLine="api.Initialize(\"\", Me )";
_api._initialize /*String*/ (null,processBA,"",main.getObject());
RDebugUtils.currentLine=3670020;
 //BA.debugLineNum = 3670020;BA.debugLine="api.Delete(\"https://webapplication1-cy9n.onrender";
_api._delete /*String*/ (null,"https://webapplication1-cy9n.onrender.com/api/Users/"+parent.mostCurrent._txtid.getText());
RDebugUtils.currentLine=3670021;
 //BA.debugLineNum = 3670021;BA.debugLine="wait for (api) JobDone( result As HttpJob )";
anywheresoftware.b4a.keywords.Common.WaitFor("jobdone", processBA, new anywheresoftware.b4a.shell.DebugResumableSub.DelegatableResumableSub(this, "main", "cmddelete_click"), (Object)(_api));
this.state = 7;
return;
case 7:
//C
this.state = 1;
_result = (b4a.example.httpjob) result[0];
;
RDebugUtils.currentLine=3670022;
 //BA.debugLineNum = 3670022;BA.debugLine="api.Release";
_api._release /*String*/ (null);
RDebugUtils.currentLine=3670025;
 //BA.debugLineNum = 3670025;BA.debugLine="If result.Success Then";
if (true) break;

case 1:
//if
this.state = 6;
if (_result._success /*boolean*/ ) { 
this.state = 3;
}else {
this.state = 5;
}if (true) break;

case 3:
//C
this.state = 6;
RDebugUtils.currentLine=3670026;
 //BA.debugLineNum = 3670026;BA.debugLine="txtId.Text = \"\"";
parent.mostCurrent._txtid.setText(BA.ObjectToCharSequence(""));
RDebugUtils.currentLine=3670027;
 //BA.debugLineNum = 3670027;BA.debugLine="txtName.Text = \"\"";
parent.mostCurrent._txtname.setText(BA.ObjectToCharSequence(""));
RDebugUtils.currentLine=3670028;
 //BA.debugLineNum = 3670028;BA.debugLine="txtEmail.Text = \"\"";
parent.mostCurrent._txtemail.setText(BA.ObjectToCharSequence(""));
RDebugUtils.currentLine=3670029;
 //BA.debugLineNum = 3670029;BA.debugLine="xui.MsgboxAsync(\"datos borrados\", \"Ok\")";
parent._xui.MsgboxAsync(processBA,BA.ObjectToCharSequence("datos borrados"),BA.ObjectToCharSequence("Ok"));
 if (true) break;

case 5:
//C
this.state = 6;
RDebugUtils.currentLine=3670031;
 //BA.debugLineNum = 3670031;BA.debugLine="xui.MsgboxAsync(\"no se pudo borrar\", \"Error\")";
parent._xui.MsgboxAsync(processBA,BA.ObjectToCharSequence("no se pudo borrar"),BA.ObjectToCharSequence("Error"));
 if (true) break;

case 6:
//C
this.state = -1;
;
RDebugUtils.currentLine=3670033;
 //BA.debugLineNum = 3670033;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public static void  _cmdreadbyid_click() throws Exception{
RDebugUtils.currentModule="main";
if (Debug.shouldDelegate(mostCurrent.activityBA, "cmdreadbyid_click", false))
	 {Debug.delegate(mostCurrent.activityBA, "cmdreadbyid_click", null); return;}
ResumableSub_cmdReadById_Click rsub = new ResumableSub_cmdReadById_Click(null);
rsub.resume(processBA, null);
}
public static class ResumableSub_cmdReadById_Click extends BA.ResumableSub {
public ResumableSub_cmdReadById_Click(b4a.example.main parent) {
this.parent = parent;
}
b4a.example.main parent;
b4a.example.usuario _user = null;
b4a.example.httpjob _api = null;
b4a.example.httpjob _result = null;
String _json = "";
anywheresoftware.b4a.objects.collections.JSONParser _jsondeserializer = null;
anywheresoftware.b4a.objects.collections.Map _usermap = null;

@Override
public void resume(BA ba, Object[] result) throws Exception{
RDebugUtils.currentModule="main";

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
RDebugUtils.currentLine=3473409;
 //BA.debugLineNum = 3473409;BA.debugLine="Dim user As Usuario";
_user = new b4a.example.usuario();
RDebugUtils.currentLine=3473410;
 //BA.debugLineNum = 3473410;BA.debugLine="Dim api As HttpJob";
_api = new b4a.example.httpjob();
RDebugUtils.currentLine=3473411;
 //BA.debugLineNum = 3473411;BA.debugLine="api.Initialize(\"\", Me)";
_api._initialize /*String*/ (null,processBA,"",main.getObject());
RDebugUtils.currentLine=3473412;
 //BA.debugLineNum = 3473412;BA.debugLine="api.Download(\"https://webapplication1-cy9n.onrend";
_api._download /*String*/ (null,"https://webapplication1-cy9n.onrender.com/api/Users/"+parent.mostCurrent._txtid.getText());
RDebugUtils.currentLine=3473413;
 //BA.debugLineNum = 3473413;BA.debugLine="wait for (api) JobDone( result As HttpJob)";
anywheresoftware.b4a.keywords.Common.WaitFor("jobdone", processBA, new anywheresoftware.b4a.shell.DebugResumableSub.DelegatableResumableSub(this, "main", "cmdreadbyid_click"), (Object)(_api));
this.state = 11;
return;
case 11:
//C
this.state = 1;
_result = (b4a.example.httpjob) result[0];
;
RDebugUtils.currentLine=3473414;
 //BA.debugLineNum = 3473414;BA.debugLine="If result.Success Then";
if (true) break;

case 1:
//if
this.state = 4;
if (_result._success /*boolean*/ ) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
RDebugUtils.currentLine=3473415;
 //BA.debugLineNum = 3473415;BA.debugLine="Dim json As String = result.GetString";
_json = _result._getstring /*String*/ (null);
RDebugUtils.currentLine=3473416;
 //BA.debugLineNum = 3473416;BA.debugLine="Dim jsonDeserializer As JSONParser";
_jsondeserializer = new anywheresoftware.b4a.objects.collections.JSONParser();
RDebugUtils.currentLine=3473417;
 //BA.debugLineNum = 3473417;BA.debugLine="jsonDeserializer.Initialize(json)";
_jsondeserializer.Initialize(_json);
RDebugUtils.currentLine=3473418;
 //BA.debugLineNum = 3473418;BA.debugLine="Dim userMap As Map = jsonDeserializer.NextObject";
_usermap = new anywheresoftware.b4a.objects.collections.Map();
_usermap = _jsondeserializer.NextObject();
RDebugUtils.currentLine=3473420;
 //BA.debugLineNum = 3473420;BA.debugLine="user.Initialize";
_user._initialize /*String*/ (null,processBA);
RDebugUtils.currentLine=3473421;
 //BA.debugLineNum = 3473421;BA.debugLine="user.Id = userMap.Get(\"id\")";
_user._id /*int*/  = (int)(BA.ObjectToNumber(_usermap.Get((Object)("id"))));
RDebugUtils.currentLine=3473422;
 //BA.debugLineNum = 3473422;BA.debugLine="user.Name = userMap.Get(\"name\")";
_user._name /*String*/  = BA.ObjectToString(_usermap.Get((Object)("name")));
RDebugUtils.currentLine=3473423;
 //BA.debugLineNum = 3473423;BA.debugLine="user.Email = userMap.Get(\"email\")";
_user._email /*String*/  = BA.ObjectToString(_usermap.Get((Object)("email")));
 if (true) break;

case 4:
//C
this.state = 5;
;
RDebugUtils.currentLine=3473425;
 //BA.debugLineNum = 3473425;BA.debugLine="api.Release";
_api._release /*String*/ (null);
RDebugUtils.currentLine=3473428;
 //BA.debugLineNum = 3473428;BA.debugLine="If user.IsInitialized Then";
if (true) break;

case 5:
//if
this.state = 10;
if (_user.IsInitialized /*boolean*/ ()) { 
this.state = 7;
}else {
this.state = 9;
}if (true) break;

case 7:
//C
this.state = 10;
RDebugUtils.currentLine=3473429;
 //BA.debugLineNum = 3473429;BA.debugLine="txtName.Text = user.Name";
parent.mostCurrent._txtname.setText(BA.ObjectToCharSequence(_user._name /*String*/ ));
RDebugUtils.currentLine=3473430;
 //BA.debugLineNum = 3473430;BA.debugLine="txtEmail.Text = user.Email";
parent.mostCurrent._txtemail.setText(BA.ObjectToCharSequence(_user._email /*String*/ ));
 if (true) break;

case 9:
//C
this.state = 10;
RDebugUtils.currentLine=3473432;
 //BA.debugLineNum = 3473432;BA.debugLine="xui.MsgboxAsync(\"datos no encontrados\", \"Error\")";
parent._xui.MsgboxAsync(processBA,BA.ObjectToCharSequence("datos no encontrados"),BA.ObjectToCharSequence("Error"));
 if (true) break;

case 10:
//C
this.state = -1;
;
RDebugUtils.currentLine=3473434;
 //BA.debugLineNum = 3473434;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
public static void  _cmdupdate_click() throws Exception{
RDebugUtils.currentModule="main";
if (Debug.shouldDelegate(mostCurrent.activityBA, "cmdupdate_click", false))
	 {Debug.delegate(mostCurrent.activityBA, "cmdupdate_click", null); return;}
ResumableSub_cmdUpdate_Click rsub = new ResumableSub_cmdUpdate_Click(null);
rsub.resume(processBA, null);
}
public static class ResumableSub_cmdUpdate_Click extends BA.ResumableSub {
public ResumableSub_cmdUpdate_Click(b4a.example.main parent) {
this.parent = parent;
}
b4a.example.main parent;
anywheresoftware.b4a.objects.collections.Map _usermap = null;
anywheresoftware.b4a.objects.collections.JSONParser.JSONGenerator _jsoncreator = null;
String _json = "";
b4a.example.httpjob _api = null;
b4a.example.httpjob _result = null;

@Override
public void resume(BA ba, Object[] result) throws Exception{
RDebugUtils.currentModule="main";

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
RDebugUtils.currentLine=3604482;
 //BA.debugLineNum = 3604482;BA.debugLine="Dim userMap As Map";
_usermap = new anywheresoftware.b4a.objects.collections.Map();
RDebugUtils.currentLine=3604483;
 //BA.debugLineNum = 3604483;BA.debugLine="userMap.Initialize";
_usermap.Initialize();
RDebugUtils.currentLine=3604484;
 //BA.debugLineNum = 3604484;BA.debugLine="userMap.Put(\"id\", txtId.Text )";
_usermap.Put((Object)("id"),(Object)(parent.mostCurrent._txtid.getText()));
RDebugUtils.currentLine=3604485;
 //BA.debugLineNum = 3604485;BA.debugLine="userMap.Put(\"name\", txtName.Text )";
_usermap.Put((Object)("name"),(Object)(parent.mostCurrent._txtname.getText()));
RDebugUtils.currentLine=3604486;
 //BA.debugLineNum = 3604486;BA.debugLine="userMap.Put(\"email\", txtEmail.Text )";
_usermap.Put((Object)("email"),(Object)(parent.mostCurrent._txtemail.getText()));
RDebugUtils.currentLine=3604487;
 //BA.debugLineNum = 3604487;BA.debugLine="Dim jsonCreator As JSONGenerator";
_jsoncreator = new anywheresoftware.b4a.objects.collections.JSONParser.JSONGenerator();
RDebugUtils.currentLine=3604488;
 //BA.debugLineNum = 3604488;BA.debugLine="jsonCreator.Initialize( userMap )";
_jsoncreator.Initialize(_usermap);
RDebugUtils.currentLine=3604489;
 //BA.debugLineNum = 3604489;BA.debugLine="Dim json As String = jsonCreator.ToString()";
_json = _jsoncreator.ToString();
RDebugUtils.currentLine=3604492;
 //BA.debugLineNum = 3604492;BA.debugLine="Dim api As HttpJob";
_api = new b4a.example.httpjob();
RDebugUtils.currentLine=3604493;
 //BA.debugLineNum = 3604493;BA.debugLine="api.Initialize(\"\", Me)";
_api._initialize /*String*/ (null,processBA,"",main.getObject());
RDebugUtils.currentLine=3604494;
 //BA.debugLineNum = 3604494;BA.debugLine="api.PutString(\"https://webapplication1-cy9n.onren";
_api._putstring /*String*/ (null,"https://webapplication1-cy9n.onrender.com/api/Users/"+parent.mostCurrent._txtid.getText(),_json);
RDebugUtils.currentLine=3604495;
 //BA.debugLineNum = 3604495;BA.debugLine="api.GetRequest.SetContentType(\"application/json\")";
_api._getrequest /*anywheresoftware.b4h.okhttp.OkHttpClientWrapper.OkHttpRequest*/ (null).SetContentType("application/json");
RDebugUtils.currentLine=3604496;
 //BA.debugLineNum = 3604496;BA.debugLine="wait for (api) JobDone( result As HttpJob )";
anywheresoftware.b4a.keywords.Common.WaitFor("jobdone", processBA, new anywheresoftware.b4a.shell.DebugResumableSub.DelegatableResumableSub(this, "main", "cmdupdate_click"), (Object)(_api));
this.state = 7;
return;
case 7:
//C
this.state = 1;
_result = (b4a.example.httpjob) result[0];
;
RDebugUtils.currentLine=3604497;
 //BA.debugLineNum = 3604497;BA.debugLine="api.Release";
_api._release /*String*/ (null);
RDebugUtils.currentLine=3604500;
 //BA.debugLineNum = 3604500;BA.debugLine="If result.Success Then";
if (true) break;

case 1:
//if
this.state = 6;
if (_result._success /*boolean*/ ) { 
this.state = 3;
}else {
this.state = 5;
}if (true) break;

case 3:
//C
this.state = 6;
RDebugUtils.currentLine=3604501;
 //BA.debugLineNum = 3604501;BA.debugLine="xui.MsgboxAsync(\"datos actualziados\", \"Ok\")";
parent._xui.MsgboxAsync(processBA,BA.ObjectToCharSequence("datos actualziados"),BA.ObjectToCharSequence("Ok"));
 if (true) break;

case 5:
//C
this.state = 6;
RDebugUtils.currentLine=3604503;
 //BA.debugLineNum = 3604503;BA.debugLine="xui.MsgboxAsync(\"no se pudo actualizar los datos";
parent._xui.MsgboxAsync(processBA,BA.ObjectToCharSequence("no se pudo actualizar los datos"),BA.ObjectToCharSequence("Error"));
 if (true) break;

case 6:
//C
this.state = -1;
;
RDebugUtils.currentLine=3604505;
 //BA.debugLineNum = 3604505;BA.debugLine="End Sub";
if (true) break;

            }
        }
    }
}
}