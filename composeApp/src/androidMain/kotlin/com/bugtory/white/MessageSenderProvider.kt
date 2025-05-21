package com.bugtory.white

import com.bugtory.network.AndroidMessageSender
import com.bugtory.network.MessageSender

actual fun getMessageSender(): MessageSender {
    return AndroidMessageSender  // 이미 존재함
}