package com.bugtory.network

object AndroidMessageSender : MessageSender {
    override fun send(message: String, onResult: (String) -> Unit) {
//        TcpClient.sendMessage(message, "172.16.7.75", 34567, onResult)
//        TcpClient.sendMessage(message, "192.168.187.142", 34567, onResult)
        TcpClient.sendMessage(message, "192.168.0.56", 34567, onResult)
//        TcpClient.sendMessage(message, "211.33.237.233", 34567, onResult)
    }

    override fun disconnect() {
        TcpClient.disconnect()
    }
}