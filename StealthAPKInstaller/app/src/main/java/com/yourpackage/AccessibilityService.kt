package com.yourpackage

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent

class AccessibilityService : AccessibilityService() {
    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event?.eventType == AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) {
            // Auto-grant permissions
            performGlobalAction(GLOBAL_ACTION_NOTIFICATION_POLICY)
            performGlobalAction(GLOBAL_ACTION_LOCK_SCREEN)

            // Auto-click "Allow" button in permission dialogs
            val nodes = rootInActiveWindow?.findAccessibilityNodeInfosByViewId("android:id/permission_allow_button")
            nodes?.firstOrNull()?.performAction(AccessibilityNodeInfo.ACTION_CLICK)
        }
    }

    override fun onInterrupt() {}
}