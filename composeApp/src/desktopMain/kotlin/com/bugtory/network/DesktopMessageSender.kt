package com.bugtory.network

object DesktopMessageSender : MessageSender {
    override fun send(message: String, onResult: (String) -> Unit) {
//        TcpClient.sendMessage(message, "192.168.0.2", 34567, onResult)
        TcpClient.sendMessage(message, "192.168.0.56", 34567, onResult)
    }

    override fun disconnect() {
        TcpClient.disconnect()
    }
}