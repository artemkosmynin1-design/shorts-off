package com.shorts.off

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent

class ShortsAccessibilityService : AccessibilityService() {
    private var lastBackAction = 0L

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event == null || event.packageName?.toString() != "com.google.android.youtube") return
        if (event.eventType != AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED &&
            event.eventType != AccessibilityEvent.TYPE_WINDOW_CONTENT_CHANGED) return

        val root = rootInActiveWindow ?: return
        val isShortsPlayer = containsShortsPlayerId(root)
        val now = System.currentTimeMillis()

        if (isShortsPlayer && now - lastBackAction > 1200L) {
            lastBackAction = now
            performGlobalAction(GLOBAL_ACTION_BACK)
        }
    }

    private fun containsShortsPlayerId(node: android.view.accessibility.AccessibilityNodeInfo): Boolean {
        val id = node.viewIdResourceName.orEmpty().lowercase()
        if (id.contains("reel_player_page") || id.contains("shorts_player")) return true

        for (i in 0 until node.childCount) {
            val child = node.getChild(i) ?: continue
            val found = containsShortsPlayerId(child)
            child.recycle()
            if (found) return true
        }
        return false
    }

    override fun onInterrupt() = Unit
}
