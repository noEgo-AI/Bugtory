package com.bugtory.network

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.io.*
import java.net.Socket

object TcpClient {
    private var socket: Socket? = null
    private var writer: BufferedWriter? = null
    private var reader: BufferedReader? = null

    fun sendMessage(message: String, host: String, port: Int, onResult: (String) -> Unit) {
        Thread {
            try {
                if (socket == null || socket!!.isClosed) {
                    socket = Socket(host, port)
                    writer = BufferedWriter(OutputStreamWriter(socket!!.getOutputStream()))
                    reader = BufferedReader(InputStreamReader(socket!!.getInputStream()))
                }

                writer?.write(message + "\n")
                writer?.flush()

                val response = reader?.readLine()
                if (response == null) {
                    // 서버가 연결을 끊었거나 응답이 없음
                    closeSocket()
                    onResult("서버와 연결이 끊겼습니다.")
                } else {
                    onResult(response)
                }

            } catch (e: Exception) {
                closeSocket()
                onResult("Error: ${e.message}")
            }
        }.start()
    }

    private fun closeSocket() {
        try {
            reader?.close()
        } catch (e: Exception) {
            println("reader close error: ${e.message}")
        }

        try {
            writer?.close()
        } catch (e: Exception) {
            println("writer close error: ${e.message}")
        }

        try {
            socket?.close()
        } catch (e: Exception) {
            println("socket close error: ${e.message}")
        }

        reader = null
        writer = null
        socket = null
    }

    fun disconnect() {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                // 먼저 종료 메시지를 전송
                if (writer != null && socket?.isConnected == true && !socket!!.isOutputShutdown) {
                    writer?.write("DISCONNECT\n")
                    writer?.flush()
                    delay(100)  // 전송 보장 위한 짧은 지연
                }
            } catch (e: Exception) {
                println("DISCONNECT write error: ${e.message}")
            }

            try {
                reader?.close()
                writer?.close()
                socket?.close()
            } catch (e: Exception) {
                println("DISCONNECT close error: ${e.message}")
            } finally {
                reader = null
                writer = null
                socket = null
            }
        }
    }

}
