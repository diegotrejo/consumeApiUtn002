package b4a.example;

import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.pc.*;

public class main_subs_0 {


public static RemoteObject  _activity_create(RemoteObject _firsttime) throws Exception{
try {
		Debug.PushSubsStack("Activity_Create (main) ","main",0,main.mostCurrent.activityBA,main.mostCurrent,28);
if (RapidSub.canDelegate("activity_create")) { return b4a.example.main.remoteMe.runUserSub(false, "main","activity_create", _firsttime);}
Debug.locals.put("FirstTime", _firsttime);
 BA.debugLineNum = 28;BA.debugLine="Sub Activity_Create(FirstTime As Boolean)";
Debug.ShouldStop(134217728);
 BA.debugLineNum = 29;BA.debugLine="Activity.LoadLayout(\"Layout\")";
Debug.ShouldStop(268435456);
main.mostCurrent._activity.runMethodAndSync(false,"LoadLayout",(Object)(RemoteObject.createImmutable("Layout")),main.mostCurrent.activityBA);
 BA.debugLineNum = 30;BA.debugLine="End Sub";
Debug.ShouldStop(536870912);
return RemoteObject.createImmutable("");
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
public static RemoteObject  _activity_pause(RemoteObject _userclosed) throws Exception{
try {
		Debug.PushSubsStack("Activity_Pause (main) ","main",0,main.mostCurrent.activityBA,main.mostCurrent,36);
if (RapidSub.canDelegate("activity_pause")) { return b4a.example.main.remoteMe.runUserSub(false, "main","activity_pause", _userclosed);}
Debug.locals.put("UserClosed", _userclosed);
 BA.debugLineNum = 36;BA.debugLine="Sub Activity_Pause (UserClosed As Boolean)";
Debug.ShouldStop(8);
 BA.debugLineNum = 38;BA.debugLine="End Sub";
Debug.ShouldStop(32);
return RemoteObject.createImmutable("");
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
public static RemoteObject  _activity_resume() throws Exception{
try {
		Debug.PushSubsStack("Activity_Resume (main) ","main",0,main.mostCurrent.activityBA,main.mostCurrent,32);
if (RapidSub.canDelegate("activity_resume")) { return b4a.example.main.remoteMe.runUserSub(false, "main","activity_resume");}
 BA.debugLineNum = 32;BA.debugLine="Sub Activity_Resume";
Debug.ShouldStop(-2147483648);
 BA.debugLineNum = 34;BA.debugLine="End Sub";
Debug.ShouldStop(2);
return RemoteObject.createImmutable("");
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
public static void  _button1_click() throws Exception{
try {
		Debug.PushSubsStack("Button1_Click (main) ","main",0,main.mostCurrent.activityBA,main.mostCurrent,40);
if (RapidSub.canDelegate("button1_click")) { b4a.example.main.remoteMe.runUserSub(false, "main","button1_click"); return;}
ResumableSub_Button1_Click rsub = new ResumableSub_Button1_Click(null);
rsub.resume(null, null);
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
public static class ResumableSub_Button1_Click extends BA.ResumableSub {
public ResumableSub_Button1_Click(b4a.example.main parent) {
this.parent = parent;
}
java.util.LinkedHashMap<String, Object> rsLocals = new java.util.LinkedHashMap<String, Object>();
b4a.example.main parent;
RemoteObject _j = RemoteObject.declareNull("b4a.example.httpjob");
RemoteObject _j2 = RemoteObject.declareNull("b4a.example.httpjob");
RemoteObject _json = RemoteObject.createImmutable("");
RemoteObject _jsondeserializer = RemoteObject.declareNull("anywheresoftware.b4a.objects.collections.JSONParser");
RemoteObject _lista = RemoteObject.declareNull("anywheresoftware.b4a.objects.collections.List");
RemoteObject _listausuarios = RemoteObject.declareNull("anywheresoftware.b4a.objects.collections.List");
int _i = 0;
RemoteObject _mapa = RemoteObject.declareNull("anywheresoftware.b4a.objects.collections.Map");
RemoteObject _user = RemoteObject.declareNull("b4a.example.usuario");
RemoteObject _usr = RemoteObject.declareNull("b4a.example.usuario");
int step12;
int limit12;
int step23;
int limit23;

@Override
public void resume(BA ba, RemoteObject result) throws Exception{
try {
		Debug.PushSubsStack("Button1_Click (main) ","main",0,main.mostCurrent.activityBA,main.mostCurrent,40);
Debug.locals = rsLocals;Debug.currentSubFrame.locals = rsLocals;

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 BA.debugLineNum = 46;BA.debugLine="Dim j As HttpJob";
Debug.ShouldStop(8192);
_j = RemoteObject.createNew ("b4a.example.httpjob");Debug.locals.put("j", _j);
 BA.debugLineNum = 47;BA.debugLine="j.Initialize(\"\", Me)";
Debug.ShouldStop(16384);
_j.runClassMethod (b4a.example.httpjob.class, "_initialize" /*RemoteObject*/ ,main.processBA,(Object)(BA.ObjectToString("")),(Object)(main.getObject()));
 BA.debugLineNum = 48;BA.debugLine="j.Download(\"https://webapplication1-cy9n.onrender";
Debug.ShouldStop(32768);
_j.runClassMethod (b4a.example.httpjob.class, "_download" /*RemoteObject*/ ,(Object)(RemoteObject.createImmutable("https://webapplication1-cy9n.onrender.com/api/Users")));
 BA.debugLineNum = 49;BA.debugLine="Wait For (j) JobDone(j2 As HttpJob)";
Debug.ShouldStop(65536);
parent.mostCurrent.__c.runVoidMethod ("WaitFor","jobdone", main.processBA, anywheresoftware.b4a.pc.PCResumableSub.createDebugResumeSub(this, "main", "button1_click"), (_j));
this.state = 13;
return;
case 13:
//C
this.state = 1;
_j2 = (RemoteObject) result.getArrayElement(false,RemoteObject.createImmutable(0));Debug.locals.put("j2", _j2);
;
 BA.debugLineNum = 50;BA.debugLine="If j2.Success Then";
Debug.ShouldStop(131072);
if (true) break;

case 1:
//if
this.state = 8;
if (_j2.getField(true,"_success" /*RemoteObject*/ ).<Boolean>get().booleanValue()) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
 BA.debugLineNum = 51;BA.debugLine="Dim json As String = j2.GetString";
Debug.ShouldStop(262144);
_json = _j2.runClassMethod (b4a.example.httpjob.class, "_getstring" /*RemoteObject*/ );Debug.locals.put("json", _json);Debug.locals.put("json", _json);
 BA.debugLineNum = 52;BA.debugLine="Dim jsonDeserializer As JSONParser";
Debug.ShouldStop(524288);
_jsondeserializer = RemoteObject.createNew ("anywheresoftware.b4a.objects.collections.JSONParser");Debug.locals.put("jsonDeserializer", _jsondeserializer);
 BA.debugLineNum = 53;BA.debugLine="jsonDeserializer.Initialize( json )";
Debug.ShouldStop(1048576);
_jsondeserializer.runVoidMethod ("Initialize",(Object)(_json));
 BA.debugLineNum = 54;BA.debugLine="Dim lista As List = jsonDeserializer.NextArray";
Debug.ShouldStop(2097152);
_lista = RemoteObject.createNew ("anywheresoftware.b4a.objects.collections.List");
_lista = _jsondeserializer.runMethod(false,"NextArray");Debug.locals.put("lista", _lista);Debug.locals.put("lista", _lista);
 BA.debugLineNum = 55;BA.debugLine="Dim listaUsuarios As List";
Debug.ShouldStop(4194304);
_listausuarios = RemoteObject.createNew ("anywheresoftware.b4a.objects.collections.List");Debug.locals.put("listaUsuarios", _listausuarios);
 BA.debugLineNum = 56;BA.debugLine="listaUsuarios.Initialize";
Debug.ShouldStop(8388608);
_listausuarios.runVoidMethod ("Initialize");
 BA.debugLineNum = 57;BA.debugLine="For i = 0 To lista.Size -1";
Debug.ShouldStop(16777216);
if (true) break;

case 4:
//for
this.state = 7;
step12 = 1;
limit12 = RemoteObject.solve(new RemoteObject[] {_lista.runMethod(true,"getSize"),RemoteObject.createImmutable(1)}, "-",1, 1).<Integer>get().intValue();
_i = 0 ;
Debug.locals.put("i", _i);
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
Debug.locals.put("i", _i);
if (true) break;

case 6:
//C
this.state = 15;
 BA.debugLineNum = 58;BA.debugLine="Dim mapa As Map = lista.Get(i)";
Debug.ShouldStop(33554432);
_mapa = RemoteObject.createNew ("anywheresoftware.b4a.objects.collections.Map");
_mapa = RemoteObject.declareNull("anywheresoftware.b4a.AbsObjectWrapper").runMethod(false, "ConvertToWrapper", RemoteObject.createNew("anywheresoftware.b4a.objects.collections.Map"), _lista.runMethod(false,"Get",(Object)(BA.numberCast(int.class, _i))));Debug.locals.put("mapa", _mapa);Debug.locals.put("mapa", _mapa);
 BA.debugLineNum = 59;BA.debugLine="Dim user As Usuario";
Debug.ShouldStop(67108864);
_user = RemoteObject.createNew ("b4a.example.usuario");Debug.locals.put("user", _user);
 BA.debugLineNum = 60;BA.debugLine="user.Initialize";
Debug.ShouldStop(134217728);
_user.runClassMethod (b4a.example.usuario.class, "_initialize" /*RemoteObject*/ ,main.processBA);
 BA.debugLineNum = 61;BA.debugLine="user.Id = mapa.Get(\"id\")";
Debug.ShouldStop(268435456);
_user.setField ("_id" /*RemoteObject*/ ,BA.numberCast(int.class, _mapa.runMethod(false,"Get",(Object)((RemoteObject.createImmutable("id"))))));
 BA.debugLineNum = 62;BA.debugLine="user.Name = mapa.Get(\"name\")";
Debug.ShouldStop(536870912);
_user.setField ("_name" /*RemoteObject*/ ,BA.ObjectToString(_mapa.runMethod(false,"Get",(Object)((RemoteObject.createImmutable("name"))))));
 BA.debugLineNum = 63;BA.debugLine="user.Email = mapa.Get(\"email\")";
Debug.ShouldStop(1073741824);
_user.setField ("_email" /*RemoteObject*/ ,BA.ObjectToString(_mapa.runMethod(false,"Get",(Object)((RemoteObject.createImmutable("email"))))));
 BA.debugLineNum = 64;BA.debugLine="listaUsuarios.Add(user)";
Debug.ShouldStop(-2147483648);
_listausuarios.runVoidMethod ("Add",(Object)((_user)));
 if (true) break;
if (true) break;

case 7:
//C
this.state = 8;
Debug.locals.put("i", _i);
;
 if (true) break;

case 8:
//C
this.state = 9;
;
 BA.debugLineNum = 67;BA.debugLine="j.Release";
Debug.ShouldStop(4);
_j.runClassMethod (b4a.example.httpjob.class, "_release" /*RemoteObject*/ );
 BA.debugLineNum = 70;BA.debugLine="For i = 0 To listaUsuarios.Size - 1";
Debug.ShouldStop(32);
if (true) break;

case 9:
//for
this.state = 12;
step23 = 1;
limit23 = RemoteObject.solve(new RemoteObject[] {_listausuarios.runMethod(true,"getSize"),RemoteObject.createImmutable(1)}, "-",1, 1).<Integer>get().intValue();
_i = 0 ;
Debug.locals.put("i", _i);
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
Debug.locals.put("i", _i);
if (true) break;

case 11:
//C
this.state = 17;
 BA.debugLineNum = 71;BA.debugLine="Dim usr As Usuario = listaUsuarios.Get(i)";
Debug.ShouldStop(64);
_usr = (_listausuarios.runMethod(false,"Get",(Object)(BA.numberCast(int.class, _i))));Debug.locals.put("usr", _usr);Debug.locals.put("usr", _usr);
 BA.debugLineNum = 72;BA.debugLine="Log( usr.Id )";
Debug.ShouldStop(128);
parent.mostCurrent.__c.runVoidMethod ("LogImpl","2327712",BA.NumberToString(_usr.getField(true,"_id" /*RemoteObject*/ )),0);
 BA.debugLineNum = 73;BA.debugLine="Log( usr.Name )";
Debug.ShouldStop(256);
parent.mostCurrent.__c.runVoidMethod ("LogImpl","2327713",_usr.getField(true,"_name" /*RemoteObject*/ ),0);
 BA.debugLineNum = 74;BA.debugLine="Log( usr.Email )";
Debug.ShouldStop(512);
parent.mostCurrent.__c.runVoidMethod ("LogImpl","2327714",_usr.getField(true,"_email" /*RemoteObject*/ ),0);
 BA.debugLineNum = 75;BA.debugLine="Log( \"-------------------------------\")";
Debug.ShouldStop(1024);
parent.mostCurrent.__c.runVoidMethod ("LogImpl","2327715",RemoteObject.createImmutable("-------------------------------"),0);
 if (true) break;
if (true) break;

case 12:
//C
this.state = -1;
Debug.locals.put("i", _i);
;
 BA.debugLineNum = 78;BA.debugLine="xui.MsgboxAsync(\"Hello world!\", \"B4X\")";
Debug.ShouldStop(8192);
parent._xui.runVoidMethod ("MsgboxAsync",main.processBA,(Object)(BA.ObjectToCharSequence("Hello world!")),(Object)(BA.ObjectToCharSequence(RemoteObject.createImmutable("B4X"))));
 BA.debugLineNum = 79;BA.debugLine="End Sub";
Debug.ShouldStop(16384);
if (true) break;

            }
        }
    }
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
}
public static void  _jobdone(RemoteObject _j2) throws Exception{
}
public static void  _cmdcreate_click() throws Exception{
try {
		Debug.PushSubsStack("cmdCreate_Click (main) ","main",0,main.mostCurrent.activityBA,main.mostCurrent,109);
if (RapidSub.canDelegate("cmdcreate_click")) { b4a.example.main.remoteMe.runUserSub(false, "main","cmdcreate_click"); return;}
ResumableSub_cmdCreate_Click rsub = new ResumableSub_cmdCreate_Click(null);
rsub.resume(null, null);
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
public static class ResumableSub_cmdCreate_Click extends BA.ResumableSub {
public ResumableSub_cmdCreate_Click(b4a.example.main parent) {
this.parent = parent;
}
java.util.LinkedHashMap<String, Object> rsLocals = new java.util.LinkedHashMap<String, Object>();
b4a.example.main parent;
RemoteObject _user = RemoteObject.declareNull("b4a.example.usuario");
RemoteObject _json = RemoteObject.createImmutable("");
RemoteObject _api = RemoteObject.declareNull("b4a.example.httpjob");
RemoteObject _result = RemoteObject.declareNull("b4a.example.httpjob");
RemoteObject _jsondeserializer = RemoteObject.declareNull("anywheresoftware.b4a.objects.collections.JSONParser");
RemoteObject _usermap = RemoteObject.declareNull("anywheresoftware.b4a.objects.collections.Map");

@Override
public void resume(BA ba, RemoteObject result) throws Exception{
try {
		Debug.PushSubsStack("cmdCreate_Click (main) ","main",0,main.mostCurrent.activityBA,main.mostCurrent,109);
Debug.locals = rsLocals;Debug.currentSubFrame.locals = rsLocals;

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 BA.debugLineNum = 110;BA.debugLine="Dim user As Usuario";
Debug.ShouldStop(8192);
_user = RemoteObject.createNew ("b4a.example.usuario");Debug.locals.put("user", _user);
 BA.debugLineNum = 113;BA.debugLine="Dim json As String = File.ReadString( File.DirAss";
Debug.ShouldStop(65536);
_json = parent.mostCurrent.__c.getField(false,"File").runMethod(true,"ReadString",(Object)(parent.mostCurrent.__c.getField(false,"File").runMethod(true,"getDirAssets")),(Object)(RemoteObject.createImmutable("user.json")));Debug.locals.put("json", _json);Debug.locals.put("json", _json);
 BA.debugLineNum = 114;BA.debugLine="json = json.Replace(\"[name]\", txtName.Text )";
Debug.ShouldStop(131072);
_json = _json.runMethod(true,"replace",(Object)(BA.ObjectToString("[name]")),(Object)(parent.mostCurrent._txtname.runMethod(true,"getText")));Debug.locals.put("json", _json);
 BA.debugLineNum = 115;BA.debugLine="json = json.Replace(\"[email]\", txtEmail.Text )";
Debug.ShouldStop(262144);
_json = _json.runMethod(true,"replace",(Object)(BA.ObjectToString("[email]")),(Object)(parent.mostCurrent._txtemail.runMethod(true,"getText")));Debug.locals.put("json", _json);
 BA.debugLineNum = 118;BA.debugLine="Dim api As HttpJob";
Debug.ShouldStop(2097152);
_api = RemoteObject.createNew ("b4a.example.httpjob");Debug.locals.put("api", _api);
 BA.debugLineNum = 119;BA.debugLine="api.Initialize(\"\", Me)";
Debug.ShouldStop(4194304);
_api.runClassMethod (b4a.example.httpjob.class, "_initialize" /*RemoteObject*/ ,main.processBA,(Object)(BA.ObjectToString("")),(Object)(main.getObject()));
 BA.debugLineNum = 120;BA.debugLine="api.PostString(\"https://webapplication1-cy9n.onre";
Debug.ShouldStop(8388608);
_api.runClassMethod (b4a.example.httpjob.class, "_poststring" /*RemoteObject*/ ,(Object)(BA.ObjectToString("https://webapplication1-cy9n.onrender.com/api/Users")),(Object)(_json));
 BA.debugLineNum = 121;BA.debugLine="api.GetRequest.SetContentType(\"application/json\")";
Debug.ShouldStop(16777216);
_api.runClassMethod (b4a.example.httpjob.class, "_getrequest" /*RemoteObject*/ ).runVoidMethod ("SetContentType",(Object)(RemoteObject.createImmutable("application/json")));
 BA.debugLineNum = 122;BA.debugLine="wait for (api) JobDone( result As HttpJob )";
Debug.ShouldStop(33554432);
parent.mostCurrent.__c.runVoidMethod ("WaitFor","jobdone", main.processBA, anywheresoftware.b4a.pc.PCResumableSub.createDebugResumeSub(this, "main", "cmdcreate_click"), (_api));
this.state = 11;
return;
case 11:
//C
this.state = 1;
_result = (RemoteObject) result.getArrayElement(false,RemoteObject.createImmutable(0));Debug.locals.put("result", _result);
;
 BA.debugLineNum = 123;BA.debugLine="If result.Success Then";
Debug.ShouldStop(67108864);
if (true) break;

case 1:
//if
this.state = 4;
if (_result.getField(true,"_success" /*RemoteObject*/ ).<Boolean>get().booleanValue()) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
 BA.debugLineNum = 124;BA.debugLine="json = result.GetString";
Debug.ShouldStop(134217728);
_json = _result.runClassMethod (b4a.example.httpjob.class, "_getstring" /*RemoteObject*/ );Debug.locals.put("json", _json);
 BA.debugLineNum = 125;BA.debugLine="Dim jsonDeserializer As JSONParser";
Debug.ShouldStop(268435456);
_jsondeserializer = RemoteObject.createNew ("anywheresoftware.b4a.objects.collections.JSONParser");Debug.locals.put("jsonDeserializer", _jsondeserializer);
 BA.debugLineNum = 126;BA.debugLine="jsonDeserializer.Initialize(json)";
Debug.ShouldStop(536870912);
_jsondeserializer.runVoidMethod ("Initialize",(Object)(_json));
 BA.debugLineNum = 127;BA.debugLine="Dim userMap As Map = jsonDeserializer.NextObject";
Debug.ShouldStop(1073741824);
_usermap = RemoteObject.createNew ("anywheresoftware.b4a.objects.collections.Map");
_usermap = _jsondeserializer.runMethod(false,"NextObject");Debug.locals.put("userMap", _usermap);Debug.locals.put("userMap", _usermap);
 BA.debugLineNum = 129;BA.debugLine="user.Initialize";
Debug.ShouldStop(1);
_user.runClassMethod (b4a.example.usuario.class, "_initialize" /*RemoteObject*/ ,main.processBA);
 BA.debugLineNum = 130;BA.debugLine="user.Id = userMap.Get(\"id\")";
Debug.ShouldStop(2);
_user.setField ("_id" /*RemoteObject*/ ,BA.numberCast(int.class, _usermap.runMethod(false,"Get",(Object)((RemoteObject.createImmutable("id"))))));
 BA.debugLineNum = 131;BA.debugLine="user.Name = userMap.Get(\"name\")";
Debug.ShouldStop(4);
_user.setField ("_name" /*RemoteObject*/ ,BA.ObjectToString(_usermap.runMethod(false,"Get",(Object)((RemoteObject.createImmutable("name"))))));
 BA.debugLineNum = 132;BA.debugLine="user.Email = userMap.Get(\"email\")";
Debug.ShouldStop(8);
_user.setField ("_email" /*RemoteObject*/ ,BA.ObjectToString(_usermap.runMethod(false,"Get",(Object)((RemoteObject.createImmutable("email"))))));
 if (true) break;

case 4:
//C
this.state = 5;
;
 BA.debugLineNum = 134;BA.debugLine="api.Release";
Debug.ShouldStop(32);
_api.runClassMethod (b4a.example.httpjob.class, "_release" /*RemoteObject*/ );
 BA.debugLineNum = 137;BA.debugLine="If user.IsInitialized Then";
Debug.ShouldStop(256);
if (true) break;

case 5:
//if
this.state = 10;
if (_user.runMethod(true,"IsInitialized" /*RemoteObject*/ ).<Boolean>get().booleanValue()) { 
this.state = 7;
}else {
this.state = 9;
}if (true) break;

case 7:
//C
this.state = 10;
 BA.debugLineNum = 138;BA.debugLine="txtId.Text = user.Id";
Debug.ShouldStop(512);
parent.mostCurrent._txtid.runMethodAndSync(true,"setText",BA.ObjectToCharSequence(_user.getField(true,"_id" /*RemoteObject*/ )));
 BA.debugLineNum = 139;BA.debugLine="xui.MsgboxAsync(\"usuario creado\", \"Ok\")";
Debug.ShouldStop(1024);
parent._xui.runVoidMethod ("MsgboxAsync",main.processBA,(Object)(BA.ObjectToCharSequence("usuario creado")),(Object)(BA.ObjectToCharSequence(RemoteObject.createImmutable("Ok"))));
 if (true) break;

case 9:
//C
this.state = 10;
 BA.debugLineNum = 141;BA.debugLine="xui.MsgboxAsync(\"no se pudo crear el usuario\", \"";
Debug.ShouldStop(4096);
parent._xui.runVoidMethod ("MsgboxAsync",main.processBA,(Object)(BA.ObjectToCharSequence("no se pudo crear el usuario")),(Object)(BA.ObjectToCharSequence(RemoteObject.createImmutable("Error"))));
 if (true) break;

case 10:
//C
this.state = -1;
;
 BA.debugLineNum = 143;BA.debugLine="End Sub";
Debug.ShouldStop(16384);
if (true) break;

            }
        }
    }
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
}
public static void  _cmddelete_click() throws Exception{
try {
		Debug.PushSubsStack("cmdDelete_Click (main) ","main",0,main.mostCurrent.activityBA,main.mostCurrent,172);
if (RapidSub.canDelegate("cmddelete_click")) { b4a.example.main.remoteMe.runUserSub(false, "main","cmddelete_click"); return;}
ResumableSub_cmdDelete_Click rsub = new ResumableSub_cmdDelete_Click(null);
rsub.resume(null, null);
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
public static class ResumableSub_cmdDelete_Click extends BA.ResumableSub {
public ResumableSub_cmdDelete_Click(b4a.example.main parent) {
this.parent = parent;
}
java.util.LinkedHashMap<String, Object> rsLocals = new java.util.LinkedHashMap<String, Object>();
b4a.example.main parent;
RemoteObject _api = RemoteObject.declareNull("b4a.example.httpjob");
RemoteObject _result = RemoteObject.declareNull("b4a.example.httpjob");

@Override
public void resume(BA ba, RemoteObject result) throws Exception{
try {
		Debug.PushSubsStack("cmdDelete_Click (main) ","main",0,main.mostCurrent.activityBA,main.mostCurrent,172);
Debug.locals = rsLocals;Debug.currentSubFrame.locals = rsLocals;

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 BA.debugLineNum = 174;BA.debugLine="Dim api As HttpJob";
Debug.ShouldStop(8192);
_api = RemoteObject.createNew ("b4a.example.httpjob");Debug.locals.put("api", _api);
 BA.debugLineNum = 175;BA.debugLine="api.Initialize(\"\", Me )";
Debug.ShouldStop(16384);
_api.runClassMethod (b4a.example.httpjob.class, "_initialize" /*RemoteObject*/ ,main.processBA,(Object)(BA.ObjectToString("")),(Object)(main.getObject()));
 BA.debugLineNum = 176;BA.debugLine="api.Delete(\"https://webapplication1-cy9n.onrender";
Debug.ShouldStop(32768);
_api.runClassMethod (b4a.example.httpjob.class, "_delete" /*RemoteObject*/ ,(Object)(RemoteObject.concat(RemoteObject.createImmutable("https://webapplication1-cy9n.onrender.com/api/Users/"),parent.mostCurrent._txtid.runMethod(true,"getText"))));
 BA.debugLineNum = 177;BA.debugLine="wait for (api) JobDone( result As HttpJob )";
Debug.ShouldStop(65536);
parent.mostCurrent.__c.runVoidMethod ("WaitFor","jobdone", main.processBA, anywheresoftware.b4a.pc.PCResumableSub.createDebugResumeSub(this, "main", "cmddelete_click"), (_api));
this.state = 7;
return;
case 7:
//C
this.state = 1;
_result = (RemoteObject) result.getArrayElement(false,RemoteObject.createImmutable(0));Debug.locals.put("result", _result);
;
 BA.debugLineNum = 178;BA.debugLine="api.Release";
Debug.ShouldStop(131072);
_api.runClassMethod (b4a.example.httpjob.class, "_release" /*RemoteObject*/ );
 BA.debugLineNum = 181;BA.debugLine="If result.Success Then";
Debug.ShouldStop(1048576);
if (true) break;

case 1:
//if
this.state = 6;
if (_result.getField(true,"_success" /*RemoteObject*/ ).<Boolean>get().booleanValue()) { 
this.state = 3;
}else {
this.state = 5;
}if (true) break;

case 3:
//C
this.state = 6;
 BA.debugLineNum = 182;BA.debugLine="txtId.Text = \"\"";
Debug.ShouldStop(2097152);
parent.mostCurrent._txtid.runMethodAndSync(true,"setText",BA.ObjectToCharSequence(""));
 BA.debugLineNum = 183;BA.debugLine="txtName.Text = \"\"";
Debug.ShouldStop(4194304);
parent.mostCurrent._txtname.runMethodAndSync(true,"setText",BA.ObjectToCharSequence(""));
 BA.debugLineNum = 184;BA.debugLine="txtEmail.Text = \"\"";
Debug.ShouldStop(8388608);
parent.mostCurrent._txtemail.runMethodAndSync(true,"setText",BA.ObjectToCharSequence(""));
 BA.debugLineNum = 185;BA.debugLine="xui.MsgboxAsync(\"datos borrados\", \"Ok\")";
Debug.ShouldStop(16777216);
parent._xui.runVoidMethod ("MsgboxAsync",main.processBA,(Object)(BA.ObjectToCharSequence("datos borrados")),(Object)(BA.ObjectToCharSequence(RemoteObject.createImmutable("Ok"))));
 if (true) break;

case 5:
//C
this.state = 6;
 BA.debugLineNum = 187;BA.debugLine="xui.MsgboxAsync(\"no se pudo borrar\", \"Error\")";
Debug.ShouldStop(67108864);
parent._xui.runVoidMethod ("MsgboxAsync",main.processBA,(Object)(BA.ObjectToCharSequence("no se pudo borrar")),(Object)(BA.ObjectToCharSequence(RemoteObject.createImmutable("Error"))));
 if (true) break;

case 6:
//C
this.state = -1;
;
 BA.debugLineNum = 189;BA.debugLine="End Sub";
Debug.ShouldStop(268435456);
if (true) break;

            }
        }
    }
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
}
public static void  _cmdreadbyid_click() throws Exception{
try {
		Debug.PushSubsStack("cmdReadById_Click (main) ","main",0,main.mostCurrent.activityBA,main.mostCurrent,81);
if (RapidSub.canDelegate("cmdreadbyid_click")) { b4a.example.main.remoteMe.runUserSub(false, "main","cmdreadbyid_click"); return;}
ResumableSub_cmdReadById_Click rsub = new ResumableSub_cmdReadById_Click(null);
rsub.resume(null, null);
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
public static class ResumableSub_cmdReadById_Click extends BA.ResumableSub {
public ResumableSub_cmdReadById_Click(b4a.example.main parent) {
this.parent = parent;
}
java.util.LinkedHashMap<String, Object> rsLocals = new java.util.LinkedHashMap<String, Object>();
b4a.example.main parent;
RemoteObject _user = RemoteObject.declareNull("b4a.example.usuario");
RemoteObject _api = RemoteObject.declareNull("b4a.example.httpjob");
RemoteObject _result = RemoteObject.declareNull("b4a.example.httpjob");
RemoteObject _json = RemoteObject.createImmutable("");
RemoteObject _jsondeserializer = RemoteObject.declareNull("anywheresoftware.b4a.objects.collections.JSONParser");
RemoteObject _usermap = RemoteObject.declareNull("anywheresoftware.b4a.objects.collections.Map");

@Override
public void resume(BA ba, RemoteObject result) throws Exception{
try {
		Debug.PushSubsStack("cmdReadById_Click (main) ","main",0,main.mostCurrent.activityBA,main.mostCurrent,81);
Debug.locals = rsLocals;Debug.currentSubFrame.locals = rsLocals;

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 BA.debugLineNum = 82;BA.debugLine="Dim user As Usuario";
Debug.ShouldStop(131072);
_user = RemoteObject.createNew ("b4a.example.usuario");Debug.locals.put("user", _user);
 BA.debugLineNum = 83;BA.debugLine="Dim api As HttpJob";
Debug.ShouldStop(262144);
_api = RemoteObject.createNew ("b4a.example.httpjob");Debug.locals.put("api", _api);
 BA.debugLineNum = 84;BA.debugLine="api.Initialize(\"\", Me)";
Debug.ShouldStop(524288);
_api.runClassMethod (b4a.example.httpjob.class, "_initialize" /*RemoteObject*/ ,main.processBA,(Object)(BA.ObjectToString("")),(Object)(main.getObject()));
 BA.debugLineNum = 85;BA.debugLine="api.Download(\"https://webapplication1-cy9n.onrend";
Debug.ShouldStop(1048576);
_api.runClassMethod (b4a.example.httpjob.class, "_download" /*RemoteObject*/ ,(Object)(RemoteObject.concat(RemoteObject.createImmutable("https://webapplication1-cy9n.onrender.com/api/Users/"),parent.mostCurrent._txtid.runMethod(true,"getText"))));
 BA.debugLineNum = 86;BA.debugLine="wait for (api) JobDone( result As HttpJob)";
Debug.ShouldStop(2097152);
parent.mostCurrent.__c.runVoidMethod ("WaitFor","jobdone", main.processBA, anywheresoftware.b4a.pc.PCResumableSub.createDebugResumeSub(this, "main", "cmdreadbyid_click"), (_api));
this.state = 11;
return;
case 11:
//C
this.state = 1;
_result = (RemoteObject) result.getArrayElement(false,RemoteObject.createImmutable(0));Debug.locals.put("result", _result);
;
 BA.debugLineNum = 87;BA.debugLine="If result.Success Then";
Debug.ShouldStop(4194304);
if (true) break;

case 1:
//if
this.state = 4;
if (_result.getField(true,"_success" /*RemoteObject*/ ).<Boolean>get().booleanValue()) { 
this.state = 3;
}if (true) break;

case 3:
//C
this.state = 4;
 BA.debugLineNum = 88;BA.debugLine="Dim json As String = result.GetString";
Debug.ShouldStop(8388608);
_json = _result.runClassMethod (b4a.example.httpjob.class, "_getstring" /*RemoteObject*/ );Debug.locals.put("json", _json);Debug.locals.put("json", _json);
 BA.debugLineNum = 89;BA.debugLine="Dim jsonDeserializer As JSONParser";
Debug.ShouldStop(16777216);
_jsondeserializer = RemoteObject.createNew ("anywheresoftware.b4a.objects.collections.JSONParser");Debug.locals.put("jsonDeserializer", _jsondeserializer);
 BA.debugLineNum = 90;BA.debugLine="jsonDeserializer.Initialize(json)";
Debug.ShouldStop(33554432);
_jsondeserializer.runVoidMethod ("Initialize",(Object)(_json));
 BA.debugLineNum = 91;BA.debugLine="Dim userMap As Map = jsonDeserializer.NextObject";
Debug.ShouldStop(67108864);
_usermap = RemoteObject.createNew ("anywheresoftware.b4a.objects.collections.Map");
_usermap = _jsondeserializer.runMethod(false,"NextObject");Debug.locals.put("userMap", _usermap);Debug.locals.put("userMap", _usermap);
 BA.debugLineNum = 93;BA.debugLine="user.Initialize";
Debug.ShouldStop(268435456);
_user.runClassMethod (b4a.example.usuario.class, "_initialize" /*RemoteObject*/ ,main.processBA);
 BA.debugLineNum = 94;BA.debugLine="user.Id = userMap.Get(\"id\")";
Debug.ShouldStop(536870912);
_user.setField ("_id" /*RemoteObject*/ ,BA.numberCast(int.class, _usermap.runMethod(false,"Get",(Object)((RemoteObject.createImmutable("id"))))));
 BA.debugLineNum = 95;BA.debugLine="user.Name = userMap.Get(\"name\")";
Debug.ShouldStop(1073741824);
_user.setField ("_name" /*RemoteObject*/ ,BA.ObjectToString(_usermap.runMethod(false,"Get",(Object)((RemoteObject.createImmutable("name"))))));
 BA.debugLineNum = 96;BA.debugLine="user.Email = userMap.Get(\"email\")";
Debug.ShouldStop(-2147483648);
_user.setField ("_email" /*RemoteObject*/ ,BA.ObjectToString(_usermap.runMethod(false,"Get",(Object)((RemoteObject.createImmutable("email"))))));
 if (true) break;

case 4:
//C
this.state = 5;
;
 BA.debugLineNum = 98;BA.debugLine="api.Release";
Debug.ShouldStop(2);
_api.runClassMethod (b4a.example.httpjob.class, "_release" /*RemoteObject*/ );
 BA.debugLineNum = 101;BA.debugLine="If user.IsInitialized Then";
Debug.ShouldStop(16);
if (true) break;

case 5:
//if
this.state = 10;
if (_user.runMethod(true,"IsInitialized" /*RemoteObject*/ ).<Boolean>get().booleanValue()) { 
this.state = 7;
}else {
this.state = 9;
}if (true) break;

case 7:
//C
this.state = 10;
 BA.debugLineNum = 102;BA.debugLine="txtName.Text = user.Name";
Debug.ShouldStop(32);
parent.mostCurrent._txtname.runMethodAndSync(true,"setText",BA.ObjectToCharSequence(_user.getField(true,"_name" /*RemoteObject*/ )));
 BA.debugLineNum = 103;BA.debugLine="txtEmail.Text = user.Email";
Debug.ShouldStop(64);
parent.mostCurrent._txtemail.runMethodAndSync(true,"setText",BA.ObjectToCharSequence(_user.getField(true,"_email" /*RemoteObject*/ )));
 if (true) break;

case 9:
//C
this.state = 10;
 BA.debugLineNum = 105;BA.debugLine="xui.MsgboxAsync(\"datos no encontrados\", \"Error\")";
Debug.ShouldStop(256);
parent._xui.runVoidMethod ("MsgboxAsync",main.processBA,(Object)(BA.ObjectToCharSequence("datos no encontrados")),(Object)(BA.ObjectToCharSequence(RemoteObject.createImmutable("Error"))));
 if (true) break;

case 10:
//C
this.state = -1;
;
 BA.debugLineNum = 107;BA.debugLine="End Sub";
Debug.ShouldStop(1024);
if (true) break;

            }
        }
    }
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
}
public static void  _cmdupdate_click() throws Exception{
try {
		Debug.PushSubsStack("cmdUpdate_Click (main) ","main",0,main.mostCurrent.activityBA,main.mostCurrent,145);
if (RapidSub.canDelegate("cmdupdate_click")) { b4a.example.main.remoteMe.runUserSub(false, "main","cmdupdate_click"); return;}
ResumableSub_cmdUpdate_Click rsub = new ResumableSub_cmdUpdate_Click(null);
rsub.resume(null, null);
}
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
public static class ResumableSub_cmdUpdate_Click extends BA.ResumableSub {
public ResumableSub_cmdUpdate_Click(b4a.example.main parent) {
this.parent = parent;
}
java.util.LinkedHashMap<String, Object> rsLocals = new java.util.LinkedHashMap<String, Object>();
b4a.example.main parent;
RemoteObject _usermap = RemoteObject.declareNull("anywheresoftware.b4a.objects.collections.Map");
RemoteObject _jsoncreator = RemoteObject.declareNull("anywheresoftware.b4a.objects.collections.JSONParser.JSONGenerator");
RemoteObject _json = RemoteObject.createImmutable("");
RemoteObject _api = RemoteObject.declareNull("b4a.example.httpjob");
RemoteObject _result = RemoteObject.declareNull("b4a.example.httpjob");

@Override
public void resume(BA ba, RemoteObject result) throws Exception{
try {
		Debug.PushSubsStack("cmdUpdate_Click (main) ","main",0,main.mostCurrent.activityBA,main.mostCurrent,145);
Debug.locals = rsLocals;Debug.currentSubFrame.locals = rsLocals;

    while (true) {
        switch (state) {
            case -1:
return;

case 0:
//C
this.state = 1;
 BA.debugLineNum = 147;BA.debugLine="Dim userMap As Map";
Debug.ShouldStop(262144);
_usermap = RemoteObject.createNew ("anywheresoftware.b4a.objects.collections.Map");Debug.locals.put("userMap", _usermap);
 BA.debugLineNum = 148;BA.debugLine="userMap.Initialize";
Debug.ShouldStop(524288);
_usermap.runVoidMethod ("Initialize");
 BA.debugLineNum = 149;BA.debugLine="userMap.Put(\"id\", txtId.Text )";
Debug.ShouldStop(1048576);
_usermap.runVoidMethod ("Put",(Object)(RemoteObject.createImmutable(("id"))),(Object)((parent.mostCurrent._txtid.runMethod(true,"getText"))));
 BA.debugLineNum = 150;BA.debugLine="userMap.Put(\"name\", txtName.Text )";
Debug.ShouldStop(2097152);
_usermap.runVoidMethod ("Put",(Object)(RemoteObject.createImmutable(("name"))),(Object)((parent.mostCurrent._txtname.runMethod(true,"getText"))));
 BA.debugLineNum = 151;BA.debugLine="userMap.Put(\"email\", txtEmail.Text )";
Debug.ShouldStop(4194304);
_usermap.runVoidMethod ("Put",(Object)(RemoteObject.createImmutable(("email"))),(Object)((parent.mostCurrent._txtemail.runMethod(true,"getText"))));
 BA.debugLineNum = 152;BA.debugLine="Dim jsonCreator As JSONGenerator";
Debug.ShouldStop(8388608);
_jsoncreator = RemoteObject.createNew ("anywheresoftware.b4a.objects.collections.JSONParser.JSONGenerator");Debug.locals.put("jsonCreator", _jsoncreator);
 BA.debugLineNum = 153;BA.debugLine="jsonCreator.Initialize( userMap )";
Debug.ShouldStop(16777216);
_jsoncreator.runVoidMethod ("Initialize",(Object)(_usermap));
 BA.debugLineNum = 154;BA.debugLine="Dim json As String = jsonCreator.ToString()";
Debug.ShouldStop(33554432);
_json = _jsoncreator.runMethod(true,"ToString");Debug.locals.put("json", _json);Debug.locals.put("json", _json);
 BA.debugLineNum = 157;BA.debugLine="Dim api As HttpJob";
Debug.ShouldStop(268435456);
_api = RemoteObject.createNew ("b4a.example.httpjob");Debug.locals.put("api", _api);
 BA.debugLineNum = 158;BA.debugLine="api.Initialize(\"\", Me)";
Debug.ShouldStop(536870912);
_api.runClassMethod (b4a.example.httpjob.class, "_initialize" /*RemoteObject*/ ,main.processBA,(Object)(BA.ObjectToString("")),(Object)(main.getObject()));
 BA.debugLineNum = 159;BA.debugLine="api.PutString(\"https://webapplication1-cy9n.onren";
Debug.ShouldStop(1073741824);
_api.runClassMethod (b4a.example.httpjob.class, "_putstring" /*RemoteObject*/ ,(Object)(RemoteObject.concat(RemoteObject.createImmutable("https://webapplication1-cy9n.onrender.com/api/Users/"),parent.mostCurrent._txtid.runMethod(true,"getText"))),(Object)(_json));
 BA.debugLineNum = 160;BA.debugLine="api.GetRequest.SetContentType(\"application/json\")";
Debug.ShouldStop(-2147483648);
_api.runClassMethod (b4a.example.httpjob.class, "_getrequest" /*RemoteObject*/ ).runVoidMethod ("SetContentType",(Object)(RemoteObject.createImmutable("application/json")));
 BA.debugLineNum = 161;BA.debugLine="wait for (api) JobDone( result As HttpJob )";
Debug.ShouldStop(1);
parent.mostCurrent.__c.runVoidMethod ("WaitFor","jobdone", main.processBA, anywheresoftware.b4a.pc.PCResumableSub.createDebugResumeSub(this, "main", "cmdupdate_click"), (_api));
this.state = 7;
return;
case 7:
//C
this.state = 1;
_result = (RemoteObject) result.getArrayElement(false,RemoteObject.createImmutable(0));Debug.locals.put("result", _result);
;
 BA.debugLineNum = 162;BA.debugLine="api.Release";
Debug.ShouldStop(2);
_api.runClassMethod (b4a.example.httpjob.class, "_release" /*RemoteObject*/ );
 BA.debugLineNum = 165;BA.debugLine="If result.Success Then";
Debug.ShouldStop(16);
if (true) break;

case 1:
//if
this.state = 6;
if (_result.getField(true,"_success" /*RemoteObject*/ ).<Boolean>get().booleanValue()) { 
this.state = 3;
}else {
this.state = 5;
}if (true) break;

case 3:
//C
this.state = 6;
 BA.debugLineNum = 166;BA.debugLine="xui.MsgboxAsync(\"datos actualziados\", \"Ok\")";
Debug.ShouldStop(32);
parent._xui.runVoidMethod ("MsgboxAsync",main.processBA,(Object)(BA.ObjectToCharSequence("datos actualziados")),(Object)(BA.ObjectToCharSequence(RemoteObject.createImmutable("Ok"))));
 if (true) break;

case 5:
//C
this.state = 6;
 BA.debugLineNum = 168;BA.debugLine="xui.MsgboxAsync(\"no se pudo actualizar los datos";
Debug.ShouldStop(128);
parent._xui.runVoidMethod ("MsgboxAsync",main.processBA,(Object)(BA.ObjectToCharSequence("no se pudo actualizar los datos")),(Object)(BA.ObjectToCharSequence(RemoteObject.createImmutable("Error"))));
 if (true) break;

case 6:
//C
this.state = -1;
;
 BA.debugLineNum = 170;BA.debugLine="End Sub";
Debug.ShouldStop(512);
if (true) break;

            }
        }
    }
catch (Exception e) {
			throw Debug.ErrorCaught(e);
		} 
finally {
			Debug.PopSubsStack();
		}}
}
public static RemoteObject  _globals() throws Exception{
 //BA.debugLineNum = 21;BA.debugLine="Sub Globals";
 //BA.debugLineNum = 23;BA.debugLine="Private txtId As EditText";
main.mostCurrent._txtid = RemoteObject.createNew ("anywheresoftware.b4a.objects.EditTextWrapper");
 //BA.debugLineNum = 24;BA.debugLine="Private txtName As EditText";
main.mostCurrent._txtname = RemoteObject.createNew ("anywheresoftware.b4a.objects.EditTextWrapper");
 //BA.debugLineNum = 25;BA.debugLine="Private txtEmail As EditText";
main.mostCurrent._txtemail = RemoteObject.createNew ("anywheresoftware.b4a.objects.EditTextWrapper");
 //BA.debugLineNum = 26;BA.debugLine="End Sub";
return RemoteObject.createImmutable("");
}

public static void initializeProcessGlobals() {
    
    if (main.processGlobalsRun == false) {
	    main.processGlobalsRun = true;
		try {
		        main_subs_0._process_globals();
starter_subs_0._process_globals();
httputils2service_subs_0._process_globals();
main.myClass = BA.getDeviceClass ("b4a.example.main");
starter.myClass = BA.getDeviceClass ("b4a.example.starter");
usuario.myClass = BA.getDeviceClass ("b4a.example.usuario");
httputils2service.myClass = BA.getDeviceClass ("b4a.example.httputils2service");
httpjob.myClass = BA.getDeviceClass ("b4a.example.httpjob");
		
        } catch (Exception e) {
			throw new RuntimeException(e);
		}
    }
}public static RemoteObject  _process_globals() throws Exception{
 //BA.debugLineNum = 15;BA.debugLine="Sub Process_Globals";
 //BA.debugLineNum = 18;BA.debugLine="Private xui As XUI";
main._xui = RemoteObject.createNew ("anywheresoftware.b4a.objects.B4XViewWrapper.XUI");
 //BA.debugLineNum = 19;BA.debugLine="End Sub";
return RemoteObject.createImmutable("");
}
}