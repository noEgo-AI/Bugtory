package com.bugtory.network

object AndroidMessageSender : MessageSender {
    override fun send(message: String, onResult: (String) -> Unit) {
//        TcpClient.sendMessage(message, "ip", port, onResult)
    }

    override fun disconnect() {
        TcpClient.disconnect()
    }
}