package com.bugtory.network

actual fun getMessageSender(): MessageSender = AndroidMessageSender
