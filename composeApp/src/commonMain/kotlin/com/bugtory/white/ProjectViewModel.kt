package com.bugtory.white

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ProjectViewModel : ViewModel() {

    companion object{
        var userId: Int? = null

        fun loadUserData(id: Int){
            userId = id
        }
    }
    private val _currentProjectName = MutableStateFlow<List<String>>(emptyList())
    val currentProjectName: StateFlow<List<String>> = _currentProjectName

    private val _currentProjectTYPE = MutableStateFlow<List<String>>(emptyList())
    val currentProjectTYPE: StateFlow<List<String>> = _currentProjectTYPE

    private val _currentCreature = MutableStateFlow<List<String>>(emptyList())
    val currentCreature: StateFlow<List<String>> = _currentCreature

    private val _currentCase = MutableStateFlow<List<String>>(emptyList())
    val currentCase: StateFlow<List<String>> = _currentCase

    private val _currentCaseSecond = MutableStateFlow<List<String>>(emptyList())
    val currentCaseSecond: StateFlow<List<String>> = _currentCaseSecond

    private val _currentControl = MutableStateFlow<List<String>>(emptyList())
    val currentControl: StateFlow<List<String>> = _currentControl

    private val _beforeProject = MutableStateFlow<List<String>>(emptyList())
    val beforeProject: StateFlow<List<String>> = _beforeProject

    private val _creatureOptions = MutableStateFlow<List<String>>(emptyList())
    val creatureOptions: StateFlow<List<String>> = _creatureOptions

    private val _caseOptions = MutableStateFlow<List<String>>(emptyList())
    val caseOptions: StateFlow<List<String>> = _caseOptions

    private val _controlOptions = MutableStateFlow<List<String>>(emptyList())
    val controlOptions: StateFlow<List<String>> = _controlOptions

    private val _response = MutableStateFlow<String?>(null)
    val response: StateFlow<String?> = _response

    fun createProject(whatIsend:String){
        viewModelScope.launch {
            messageSender.send(whatIsend) { r ->
                _response.value = r
            }
        }

    }

    fun checkDuplicate(whatIsend: String, onResult: (String) -> Unit) {
        viewModelScope.launch {
            messageSender.send(whatIsend) { response ->
                onResult(response)
            }
        }
    }

    fun loadCurrentProject(userId: Int?) {
        viewModelScope.launch {
//            messageSender.send("P1C::${userId}") { response ->
//                val parts = response.split("::")
//                val message = parts.getOrNull(1)?.trim()
//                if (parts.getOrNull(0)?.trim() == "성공" && message != null) {
//                    val datas = message.split("'").subList(0, message.split("'").size - 1)
//                    val grouped = datas.chunked(4)
//
//                    _currentProjectTYPE.value = grouped.mapNotNull { it.getOrNull(0) }
//                    _currentProjectName.value = grouped.mapNotNull { it.getOrNull(1) }
//                    _currentCase.value = grouped.mapNotNull { it.getOrNull(2) }
//                    _currentCreature.value = grouped.mapNotNull { it.getOrNull(3) }
//                }
//            }

            messageSender.send("P2C::${userId}") { response ->
                val parts = response.split("::")
                val message = parts.getOrNull(1)?.trim()
                if (parts.getOrNull(0)?.trim() == "성공" && message != null) {
                    val datas = message.split("'").subList(0, message.split("'").size - 1)
                    val grouped = datas.chunked(6)

                    _currentProjectTYPE.value = grouped.mapNotNull { it.getOrNull(0) }
                    _currentProjectName.value = grouped.mapNotNull { it.getOrNull(1) }
                    _currentCase.value = grouped.mapNotNull { it.getOrNull(2) }
                    _currentCaseSecond.value = grouped.mapNotNull { it.getOrNull(3) }
                    _currentControl.value = grouped.mapNotNull { it.getOrNull(4) }
                    _currentCreature.value = grouped.mapNotNull { it.getOrNull(5) }
                }
            }
        }
    }




    fun loadProjectOptions(userId: Int?) {
        viewModelScope.launch {
            // 생물
            messageSender.send("P2CR::$userId") { response ->
                val parts = response.split("::")
                val status = parts.getOrNull(0)?.trim()
                val message = parts.getOrNull(1)?.trim()
                if (status == "성공") {
                    val datas = message!!.split("'").subList(3, message.split("'").size - 1).filterIndexed { index, _ -> index % 4 == 0 }
                    _creatureOptions.value = datas
                }
            }

            delay(100)

            // 케이스
            messageSender.send("P2CA::$userId") { response ->
                val parts = response.split("::")
                val status = parts.getOrNull(0)?.trim()
                val message = parts.getOrNull(1)?.trim()
                if (status == "성공") {
                    val datas = message!!.split("'").subList(3, message.split("'").size - 1).filterIndexed { index, _ -> index % 4 == 0 }
                    _caseOptions.value = datas
                }
            }

            delay(100)

            // 변인통제
            messageSender.send("P2CO::$userId") { response ->
                val parts = response.split("::")
                val status = parts.getOrNull(0)?.trim()
                val message = parts.getOrNull(1)?.trim()
                if (status == "성공") {
                    val datas = message!!.split("'").subList(3, message.split("'").size - 1).filterIndexed { index, _ -> index % 4 == 0 }
                    _controlOptions.value = datas
                }
            }
        }
    }

    fun reset() {
        _creatureOptions.value = emptyList()
        _caseOptions.value = emptyList()
        _controlOptions.value = emptyList()
    }
}
