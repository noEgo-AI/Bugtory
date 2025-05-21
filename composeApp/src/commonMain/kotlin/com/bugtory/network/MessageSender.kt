package com.bugtory.network

interface MessageSender {
    fun send(message: String, onResult: (String) -> Unit)
    fun disconnect()
}

// 각 플랫폼에서 구현해줄 함수
expect fun getMessageSender(): MessageSender

// 공통 영역에서 lazy 초기화 → 재할당 필요 없음
val messageSender: MessageSender by lazy { getMessageSender() }
