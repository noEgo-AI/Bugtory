package com.bugtory.white

import com.bugtory.network.DesktopMessageSender
import com.bugtory.network.MessageSender

actual fun getMessageSender(): MessageSender {
    return DesktopMessageSender
}