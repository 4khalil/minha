package com.example.clients;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

@CapacitorPlugin(name = "WidgetBridge")
public class WidgetBridge extends Plugin {
    @PluginMethod
    public void update(PluginCall call) {
        Context c = getContext();
        c.getSharedPreferences("widget", Context.MODE_PRIVATE).edit()
            .putString("total", call.getString("total", "0"))
            .putString("overdue", call.getString("overdue", "0"))
            .putString("clients", call.getString("clients", "0"))
            .apply();
        Intent i = new Intent(c, DebtWidget.class);
        i.setAction(AppWidgetManager.ACTION_APPWIDGET_UPDATE);
        int[] ids = AppWidgetManager.getInstance(c).getAppWidgetIds(new ComponentName(c, DebtWidget.class));
        i.putExtra(AppWidgetManager.EXTRA_APPWIDGET_IDS, ids);
        c.sendBroadcast(i);
        call.resolve();
    }
}
