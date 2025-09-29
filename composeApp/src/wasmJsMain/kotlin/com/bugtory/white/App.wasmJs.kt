package com.bugtory.white

import com.bugtory.network.MessageSender

object WasmMessageSender : MessageSender {
    override fun send(message: String, onResult: (String) -> Unit) {
        // WebAssembly에서는 실제 TCP 연결 대신 로그로 대체
        println("WebAssembly 메시지 전송: $message")
        onResult("WebAssembly에서 메시지 전송됨: $message")
    }

    override fun disconnect() {
        println("WebAssembly 연결 해제")
    }
}

actual fun getMessageSender(): MessageSender {
    return WasmMessageSender
}