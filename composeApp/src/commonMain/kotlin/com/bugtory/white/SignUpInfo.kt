package com.bugtory.white

data class SignUpInfo(
    val name: String = "",
    val userId: String = "",
    val password: String = "",
    val phoneNumber: String = "",

    var nameError: String? = null,
    var userIdError: String? = null,
    var passwordError: String? = null,
    var phoneNumberError: String? = null,

    var serverCheckPassed: Boolean = false,
    var serverFinalCheckPassed: Boolean = false,
    val serverMessage: String = "" // ✅ 서버 응답 메시지 표시용
)