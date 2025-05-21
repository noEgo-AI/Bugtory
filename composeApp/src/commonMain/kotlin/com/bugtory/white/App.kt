package com.bugtory.white

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import bugtory.composeapp.generated.resources.Res
import bugtory.composeapp.generated.resources.acount
import bugtory.composeapp.generated.resources.authorize
import bugtory.composeapp.generated.resources.back
import bugtory.composeapp.generated.resources.bell
import bugtory.composeapp.generated.resources.bugtorylogo
import bugtory.composeapp.generated.resources.case
import bugtory.composeapp.generated.resources.cocoon
import bugtory.composeapp.generated.resources.compare
import bugtory.composeapp.generated.resources.control
import bugtory.composeapp.generated.resources.creature
import bugtory.composeapp.generated.resources.ctemperature
import bugtory.composeapp.generated.resources.delete
import bugtory.composeapp.generated.resources.egg
import bugtory.composeapp.generated.resources.home
import bugtory.composeapp.generated.resources.homedown
import bugtory.composeapp.generated.resources.logout
import bugtory.composeapp.generated.resources.moth
import bugtory.composeapp.generated.resources.observation
import bugtory.composeapp.generated.resources.option
import bugtory.composeapp.generated.resources.optiondown
import bugtory.composeapp.generated.resources.pretendard_semibold
import bugtory.composeapp.generated.resources.project
import bugtory.composeapp.generated.resources.projectdown
import bugtory.composeapp.generated.resources.verycold
import bugtory.composeapp.generated.resources.verydry
import bugtory.composeapp.generated.resources.veryhot
import bugtory.composeapp.generated.resources.veryhumid
import bugtory.composeapp.generated.resources.worm
import com.bugtory.network.MessageSender
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.datetime.Clock
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.Font
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import ui.components.CustomUI
import ui.components.CustomUI.ToggleButtonGroupWithState

expect fun getMessageSender(): MessageSender
val messageSender: MessageSender by lazy { getMessageSender() }

@Composable
fun ServerTestScreen() {
    var response by remember { mutableStateOf("대기 중") }

    Column {
        Button(onClick = {
            messageSender.send("Hello from Compose!", onResult = { response = it })
        }) {
            Text("서버에 메시지 보내기")
        }

        Text(text = response)
    }
}




enum class Screen {
    HOME, History, OPTION, LAB, ALERT, LABMAIN, LOAD, QR, Login, REALLOADING
}


val AccentBlue = Color(0xFF2196F3)        // 강조용 블루
var lablocate = 0
var labstate = 0



@Composable
@Preview
fun App() {
    var currentScreen by remember { mutableStateOf(Screen.Login) }
    var beforeScreen by remember { mutableStateOf<Screen?>(null)}
    var selectedBtnIndex by remember { mutableStateOf<Int?>(null) } // ✅ 버튼 인덱스를 저장하는 상태 추가
    var selectedlocateIndex by remember { mutableStateOf<Int?>(null) } // ✅ 버튼 인덱스를 저장하는 상태 추가

    messageSender.send("버튼 클릭: 안녕 서버야!") {
        println("서버 응답: $it")
    }

    MaterialTheme {
        when (currentScreen) {
            Screen.REALLOADING -> LScreen(
                onNavigate = { screen, btnIndex, locateIndex ->
                    beforeScreen = currentScreen
                    currentScreen = screen
                    selectedBtnIndex = btnIndex // ✅ 버튼 인덱스 저장
                    selectedlocateIndex = locateIndex
                },
                btnIndex = selectedBtnIndex,
                locateIndex = selectedlocateIndex
            )

            Screen.Login -> LoginScreen(
                onNavigate = { screen, btnIndex ->
                    beforeScreen = currentScreen
                    currentScreen = screen
                    selectedBtnIndex = btnIndex // ✅ 버튼 인덱스 저장
                }, btnIndex = selectedBtnIndex // ✅ 저장된 버튼 인덱스 전달
            )
            Screen.HOME -> HomeScreen(
                onNavigate = { screen, btnIndex, locateIndex ->
                    beforeScreen = currentScreen
                    currentScreen = screen
                    selectedBtnIndex = btnIndex // ✅ 버튼 인덱스 저장
                    selectedlocateIndex = locateIndex
            },  btnIndex = selectedBtnIndex,
                locateIndex = selectedlocateIndex
            )
            Screen.LABMAIN -> LabMainScreen(
                onNavigate = { screen, btnIndex ->
                    beforeScreen = currentScreen
                    currentScreen = screen
                    selectedBtnIndex = btnIndex // ✅ 버튼 인덱스 저장
                },  onBack = { if (beforeScreen != null) currentScreen = beforeScreen!! },
                btnIndex = selectedBtnIndex
            )
            Screen.LAB -> LabScreen(
                onNavigate = { screen, btnIndex ->
                    beforeScreen = currentScreen
                    currentScreen = screen
                    selectedBtnIndex = btnIndex
                },  onBack = { if (beforeScreen != null) currentScreen = beforeScreen!! },
                btnIndex = selectedBtnIndex
            )
//            Screen.CHART -> ChartScreen(
//                onNavigate = { screen ->
//                    beforeScreen = currentScreen
//                    currentScreen = screen
//                },  onBack = { if (beforeScreen != null) currentScreen = beforeScreen!! }
//            )
            Screen.History -> HistoryScreen (
                onNavigate = { screen ->
                    beforeScreen = currentScreen
                    currentScreen = screen
                },  onBack = { if (beforeScreen != null) currentScreen = beforeScreen!! }
            )
            Screen.OPTION  -> OptionScreen (
                onNavigate = { screen ->
                    beforeScreen = currentScreen
                    currentScreen = screen
                },  onBack = { if (beforeScreen != null) currentScreen = beforeScreen!! }
            )
            Screen.ALERT -> AlertScreen (
                onNavigate = { screen ->
                    beforeScreen = currentScreen
                    currentScreen = screen
                },  onBack = { if (beforeScreen != null) currentScreen = beforeScreen!! }
            )
            Screen.LOAD -> LoadingScreen(
                onNavigate = { screen, btnIndex ->
                    beforeScreen = currentScreen
                    currentScreen = screen
                    selectedBtnIndex = btnIndex // ✅ 버튼 인덱스 저장
                },
                onBack = { if (beforeScreen != null) currentScreen = beforeScreen!! },
                btnIndex = selectedBtnIndex // ✅ 저장된 버튼 인덱스 전달
            )
            Screen.QR -> QRScreen (
                onNavigate = { screen, btnIndex ->
                    beforeScreen = currentScreen
                    currentScreen = screen
                    selectedBtnIndex = btnIndex
                },  onBack = { if (beforeScreen != null) currentScreen = beforeScreen!! },
                btnIndex = selectedBtnIndex // ✅ 저장된 버튼 인덱스 전달
            )
        }
    }
}

@Composable
fun QRScreen(onNavigate: (Screen, Int?) -> Unit, onBack:() -> Unit, btnIndex: Int?) {
    var scannedText by remember { mutableStateOf<String?>(null) }
    var inputText by remember { mutableStateOf("내 케이스") }
    var isduplicated by remember {mutableStateOf(true)}
    var serverMessage by remember { mutableStateOf("") }


    BoxWithConstraints {
        val isWide = maxWidth
        val isHeight = maxHeight
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
        ) {
            Row(modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start)
            {
                Button(
                    onClick = {onBack()},
//                shape = RoundedCornerShape(topStart = 0.dp, topEnd = 16.dp, bottomStart = 0.dp, bottomEnd = 16.dp), // ✅ 한쪽 모서리를 둥글게
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color.White, // ✅ 꿀벌 노랑 (책갈피 느낌)
                        contentColor = Color.DarkGray // ✅ 딥 네이비 (글자 색상)
                    ),
//            border = BorderStroke(2.dp, Color(0xFF1E3A5F)), // ✅ 테두리 추가
                    elevation = null, // ✅ 그림자 제거 (책갈피 느낌 강조)
                    modifier = Modifier
                        .width(isWide/7) // ✅ 책갈피처럼 좁고 긴 형태
                        .height(isHeight/15) // ✅ 길쭉한 책갈피 느낌
                        .padding(1.dp) // ✅ 살짝 띄우기
                ) {
                    Image(
                        painter = painterResource(Res.drawable.back),
                        contentDescription = "알림",
                        modifier = Modifier.size(512.dp)
                    )
                }


            }
            if (scannedText == null) {

                // 바코드가 아직 인식되지 않음 → 카메라 보이기
                PlatformCameraView(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    onScanned = { scanned ->
                        scannedText = scanned

                    }
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "바코드를 인식해주세요...",
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
            } else {
                // 바코드 인식 완료 → 카메라 숨기고 입력창 보이기
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(top = 100.dp),
                    verticalArrangement = Arrangement.Top,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("inputText : $inputText")
                    Text("scannedText : $scannedText")
                    Spacer(modifier = Modifier.height(8.dp))

                    Row(){
                        TextField(
                            value = inputText,
                            onValueChange = { inputText = it },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth(0.8f)
                        )

                        Button(onClick = { messageSender.send("RC1::${ProjectViewModel.userId}::$scannedText::$inputText"){
                                response ->
                            val parts = response.split("::")
                            val status = parts.getOrNull(0)?.trim()
                            val message = parts.getOrNull(1)?.trim()

                            if (status == "성공"){
                                isduplicated = false
                                serverMessage = ""
                            } else {
                                serverMessage = message.toString()
                            }
                        }

                        }) {
                            Text("중복확인")
                        }
                    }
                    // 여기서 저장한 내용은 DB로 이동 시켜서 DB에서 부르는 식으로 만들자!!

                    Spacer(modifier = Modifier.height(16.dp))


                    Text(
                        text = serverMessage,
                        color = if (!isduplicated) Color(0xFF388E3C) else Color.Red,
                        fontSize = 14.sp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 4.dp)
                            .background(Color(0xFFF5F5F5))
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(){
                        Button(onClick =

                            {if (!isduplicated)

                                messageSender.send("RC2::${ProjectViewModel.userId}::$scannedText::$inputText") {
                                response ->
                            val parts = response.split("::")
                            val status = parts.getOrNull(0)?.trim()
                            val message = parts.getOrNull(1)?.trim()
                            println("서버 응답 원본: [$response]")

                            onNavigate(Screen.LOAD, 0)
                        } else serverMessage = "중복버튼을 눌러서 중복여부를 확인하세요."



                        }) {
                            Text("확인")
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Button(onClick = {
                            // 확인 버튼 눌렀을 때 처리
                            scannedText = null // 리셋해서 다시 스캔 가능
                        }) {
                            Text("취소")
                        }
                    }

                }
            }
        }
    }
}

enum class Mode {
    CREATURE, CONTROL, CASE1, CASE2
}

data class ModeSelectionState(
    val maxSelectable: Int,
    val selected: SnapshotStateList<String>
)

@Composable
fun rememberModeSelectionMap(): MutableMap<Mode, ModeSelectionState> {
    return remember {
        mutableStateMapOf(
            Mode.CREATURE to ModeSelectionState(1, mutableStateListOf()),
            Mode.CONTROL to ModeSelectionState(1, mutableStateListOf()),
            Mode.CASE1 to ModeSelectionState(1, mutableStateListOf()),
            Mode.CASE2 to ModeSelectionState(2, mutableStateListOf())
        )
    }
}

fun toggleSelection(
    map: MutableMap<Mode, ModeSelectionState>,
    mode: Mode,
    option: String
) {
    val state = map[mode] ?: return
    if (option in state.selected) {
        state.selected.remove(option)
    } else if (state.selected.size < state.maxSelectable) {
        state.selected.add(option)
    }
}

@Composable
fun LoadingScreen(onNavigate: (Screen, Int?) -> Unit, onBack:() -> Unit, btnIndex: Int?) {
    var showContent by remember { mutableStateOf(false) }
    val pretendardFontFamily = FontFamily(
        Font(Res.font.pretendard_semibold, weight = FontWeight.SemiBold) // ✅ 공통 플랫폼에서 동작!
    )


    val viewModel: ProjectViewModel = remember { ProjectViewModel() }

    viewModel.reset()

    val creatureOptions by viewModel.creatureOptions.collectAsState()
    val caseOptions by viewModel.caseOptions.collectAsState()
    val controlOptions by viewModel.controlOptions.collectAsState()

    var name by remember { mutableStateOf<String>("") }
    var nameError by remember { mutableStateOf<String?>(null) }
    val isduplication = remember { mutableStateOf(0) }



    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isWide = maxWidth
        val isHeight = maxHeight
//        val selectedOptions = remember { mutableStateListOf<String>() } // ✅ 선택 상태 추적 두개 이상
//        val selectedOption = remember { mutableStateOf<String?>(null) }
        val selectionMap = rememberModeSelectionMap()

        var mode = remember { mutableStateOf<Int?>(null) } //0 생물 1 변인통제 2 케이스1 3케이스2



        LaunchedEffect(Unit) {
            viewModel.loadProjectOptions(ProjectViewModel.userId)
        }

        Column(modifier = Modifier.fillMaxSize()) {
            // ✅ 책갈피 버튼 (탭처럼 사용)
            Button(
                onClick = { onNavigate(Screen.LABMAIN, null) }, // 임시 처리
//                shape = RoundedCornerShape(topStart = 0.dp, topEnd = 16.dp, bottomStart = 0.dp, bottomEnd = 16.dp), // ✅ 한쪽 모서리를 둥글게
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color.White, // ✅ 꿀벌 노랑 (책갈피 느낌)
                    contentColor = Color.DarkGray // ✅ 딥 네이비 (글자 색상)
                ),
//            border = BorderStroke(2.dp, Color(0xFF1E3A5F)), // ✅ 테두리 추가
                elevation = null, // ✅ 그림자 제거 (책갈피 느낌 강조)
                modifier = Modifier
                    .width(isWide / 7) // ✅ 책갈피처럼 좁고 긴 형태
                    .height(isHeight / 15) // ✅ 길쭉한 책갈피 느낌
                    .padding(1.dp) // ✅ 살짝 띄우기
            ) {
                Image(
                    painter = painterResource(Res.drawable.back),
                    contentDescription = "알림",
                    modifier = Modifier.size(512.dp)
                )
            }

            Divider(color = Color.Gray, thickness = 1.dp)
            Row(
                modifier = Modifier.fillMaxWidth().padding(start = 3.dp)
//                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Text(
                    text = if (btnIndex == 0) "관찰 프로젝트 생성하기" else "실험 프로젝트 생성하기",                                     // ✅ [필수] 표시할 텍스트 문자열
                    fontSize = 16.sp,
                    fontFamily = pretendardFontFamily,
                    fontWeight = FontWeight.SemiBold,                    // ⭕ [선택] 텍스트 굵
                )

            }

            Row(
                modifier = Modifier.fillMaxWidth().padding(start = 3.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                when (btnIndex){
                    0 ->
                        {CustomUI.ResponsiveButton({ mode.value = 0 },Res.drawable.creature,Res.drawable.creature, "생물", isWide/4, isWide/4, iconsize = isWide/8)
                        CustomUI.ResponsiveButton({mode.value = 2},Res.drawable.case,Res.drawable.case, "케이스", isWide/4, isWide/4, iconsize = isWide/8)}

                    1 ->
                        {CustomUI.ResponsiveButton({mode.value = 0 },Res.drawable.creature,Res.drawable.creature, "생물", isWide/4, isWide/4, iconsize = isWide/8)
                        CustomUI.ResponsiveButton({mode.value = 1 },Res.drawable.control,Res.drawable.control, "변인통제", isWide/4, isWide/4, iconsize = isWide/8)
                        CustomUI.ResponsiveButton({mode.value = 3 },Res.drawable.case,Res.drawable.case, "케이스", isWide/4, isWide/4, iconsize = isWide/8)}

                }
//                CustomUI.ResponsiveButton({onNavigate(Screen.QR, btnIndex)},Res.drawable.case,Res.drawable.case, "생물", isWide/4, isWide/4, iconsize = isWide/8)
//                CustomUI.ResponsiveButton({onNavigate(Screen.QR, btnIndex)},Res.drawable.case,Res.drawable.case, "변인통제", isWide/4, isWide/4, iconsize = isWide/8)
//                CustomUI.ResponsiveButton({onNavigate(Screen.QR, btnIndex)},Res.drawable.case,Res.drawable.case, "케이스", isWide/4, isWide/4, iconsize = isWide/8)

            }
            Divider(color = Color.Gray, thickness = 1.dp)

            if (mode.value == 2 || mode.value == 3)
                Row (modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End){
                    CustomUI.bookmarkButton({onNavigate(Screen.QR, btnIndex)},"추가하기",isWide, isHeight)
                }

//            Divider(color = Color.Gray, thickness = 1.dp)

            LazyColumn(
                modifier = Modifier.fillMaxWidth()
                    .height(isHeight - isHeight / 5 - isWide / 4)
                    .padding(horizontal = 16.dp)
            ) {
                if (mode.value ==  0){  // 생물
                    items(creatureOptions.size) { index ->
                        ToggleButtonGroupWithState(
                            option = creatureOptions[index],
                            h = isHeight,
                            mode = Mode.CREATURE,
                            selectionMap = selectionMap
                        )
                    }
                }
                if (mode.value == 1){    // 변인통제
                    items(controlOptions.size) { index ->
                        ToggleButtonGroupWithState(
                            option = controlOptions[index],
                            h = isHeight,
                            mode = Mode.CONTROL,
                            selectionMap = selectionMap
                        )
                    }
                }
                if (mode.value == 2){    // 케이스1
                    items(caseOptions.size) { index ->
                        ToggleButtonGroupWithState(
                            option = caseOptions[index],
                            h = isHeight,
                            mode = Mode.CASE1,
                            selectionMap = selectionMap
                        )
                    }
                }
                if (mode.value == 3){    // 케이스1
                    items(caseOptions.size) { index ->
                        ToggleButtonGroupWithState(
                            option = caseOptions[index],
                            h = isHeight,
                            mode = Mode.CASE2,
                            selectionMap = selectionMap
                        )
                    }
                }
            }
        }
        val selectedCount = when (mode.value) {
            0 -> selectionMap[Mode.CREATURE]?.selected?.size ?: 0
            1 -> selectionMap[Mode.CONTROL]?.selected?.size ?: 0
            2 -> selectionMap[Mode.CASE1]?.selected?.size ?: 0
            3 -> selectionMap[Mode.CASE2]?.selected?.size ?: 0
            else -> 0
        }
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(100.dp)
                .background(Color.White)
                .padding(bottom = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            when (btnIndex) {
                0 ->{
                    if (isduplication.value == 1){
                        CustomUI.bookmarkButton({ onNavigate(Screen.LABMAIN, null)
                            viewModel.createProject("C1::${ProjectViewModel.userId}::${name}" +
                                    "::${selectionMap[Mode.CREATURE]?.selected?.joinToString()}" +
                                    "::${selectionMap[Mode.CASE1]?.selected?.joinToString()}::" +
                                    "${selectionMap[Mode.CASE2]?.selected?.joinToString()}::" +
                                    "${selectionMap[Mode.CONTROL]?.selected?.joinToString()}") }, "확인", isWide, isHeight)
                    } else if (selectionMap[Mode.CREATURE]?.selected?.size == 1 && selectionMap[Mode.CASE1]?.selected?.size == 1) {

                        TextField(
                            value = name.toString(),
                            onValueChange = {
                                name = it                           // ① name 값 갱신
                                nameError = if (it.isBlank()) "프로젝트 이름을 입력하세요.." else null  // ② 에러 상태 갱신
                            },
                            label = { Text("프로젝트 이름을 입력하세요") },
                            isError = nameError != null
                        )

                        Button(onClick = {
                            viewModel.checkDuplicate("D1::${ProjectViewModel.userId}::${name}") { response ->
                                val status = response.split("::").getOrNull(0)
                                if (status == "성공") {
                                    nameError = null
                                    isduplication.value = 1
                                } else {
                                    nameError = "이미 존재하는 이름입니다."
                                }
                            }

                        })
                        {
                            Text("중복\n확인")
                        }

                        if (nameError != null) {
                            Text(
                                text = nameError!!,
                                color = Color.Red,
                                fontSize = 12.sp
                            )
                        }
                    } else {
                        Text("생물 ${1- selectionMap[Mode.CREATURE]?.selected?.size!!} | 케이스 ${1-selectionMap[Mode.CASE1]?.selected?.size!!} | 를 선택해주세요")
                    }
                }


                1 -> {
                    // 여기서 부터..

                    if (isduplication.value == 1){
                        CustomUI.bookmarkButton({ onNavigate(Screen.LABMAIN, null)
                            viewModel.createProject("C2::${ProjectViewModel.userId}::${name}" +
                                    "::${selectionMap[Mode.CREATURE]?.selected?.joinToString()}" +
                                    "::${selectionMap[Mode.CASE2]?.selected?.get(0).toString()}::" +
                                    "${selectionMap[Mode.CASE2]?.selected?.get(1).toString()}::" +
                                    "${selectionMap[Mode.CONTROL]?.selected?.joinToString()}") }, "확인", isWide, isHeight)
                    } else if (selectionMap[Mode.CREATURE]?.selected?.size == 1 && selectionMap[Mode.CASE2]?.selected?.size == 2 && selectionMap[Mode.CONTROL]?.selected?.size == 1) {

                        TextField(
                            value = name.toString(),
                            onValueChange = {
                                name = it                           // ① name 값 갱신
                                nameError = if (it.isBlank()) "프로젝트 이름을 입력하세요.." else null  // ② 에러 상태 갱신
                            },
                            label = { Text("프로젝트 이름을 입력하세요") },
                            isError = nameError != null
                        )

                        Button(onClick = {
                            viewModel.checkDuplicate("D2::${ProjectViewModel.userId}::${name}") { response ->
                                val status = response.split("::").getOrNull(0)
                                if (status == "성공") {
                                    nameError = null
                                    isduplication.value = 1
                                } else {
                                    nameError = "이미 존재하는 이름입니다."
                                }
                            }

                        })
                        {
                            Text("중복\n확인")
                        }

                        if (nameError != null) {
                            Text(
                                text = nameError!!,
                                color = Color.Red,
                                fontSize = 12.sp
                            )
                        }
                    } else {
                        Text("생물 ${1- selectionMap[Mode.CREATURE]?.selected?.size!!} | 변인통제 ${1- selectionMap[Mode.CONTROL]?.selected?.size!!}|케이스 ${2-selectionMap[Mode.CASE2]?.selected?.size!!} | 를 선택해주세요")
                    }
                }
            }

//                if (selectedOption.value != null) CustomUI.bookmarkButton({}, text = "확인", isWide, isHeight)
        }
    }


}


fun isValidPhoneNumber(input: String): Boolean {
    // 1. 숫자만 있는지 확인
    if (!input.matches(Regex("^\\d{10,11}$"))) return false

    // 2. 시작 번호 확인 (예: 010, 011, 016, 017, 018, 019 등)
    return input.startsWith("01") || input.startsWith("02") || input.startsWith("03")
}


@Composable
fun LoginScreen(onNavigate: (Screen, Int?) -> Unit, btnIndex: Int?) {
    var showContent by remember { mutableStateOf(false) }
    var pagerState = remember {mutableStateOf<Int>(0) }

    var signUpInfo by remember { mutableStateOf(SignUpInfo()) }
    var serverMessage by remember { mutableStateOf("") }

    pagerState.value = btnIndex ?: 0



    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isWide = maxWidth
        val isHeight = maxHeight

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 70.dp), // 아래 버튼 영역 확보
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(modifier = Modifier.fillMaxWidth().padding(start = 3.dp)){
                Button({onNavigate(Screen.Login, 0)}, Modifier.fillMaxWidth().height(isHeight/6).padding(4.dp),
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color.White, // ✅ 꿀벌 노랑 (책갈피 느낌)
                        contentColor = Color.DarkGray // ✅ 딥 네이비 (글자 색상)
                    )
                ){
                    Row (modifier = Modifier.fillMaxSize(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically){
                        Image(
                            painter = painterResource(Res.drawable.bugtorylogo),
                            contentDescription = "관찰",
                            modifier = Modifier.size(isHeight/10)
                        )
                    }
                }
            }

            Column (modifier = Modifier.fillMaxHeight().padding(start = 3.dp)){
                if (pagerState.value == 0){
                    Button(onClick = {messageSender.send("버튼 클릭: 안녕 서버야!") {
                        println("서버 응답: $it")
                    };
                        onNavigate(Screen.Login, 1)}, Modifier.fillMaxWidth().height(isHeight/6).padding(4.dp),
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = Color.White, // ✅ 꿀벌 노랑 (책갈피 느낌)
                            contentColor = Color.DarkGray // ✅ 딥 네이비 (글자 색상)
                        )
                    ){
                        Row (modifier = Modifier.fillMaxSize(),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.CenterVertically)
                        {
                            Text("로그인")
                        }
                    }

                    Button({onNavigate(Screen.Login, 2)}, Modifier.fillMaxWidth().height(isHeight/6).padding(4.dp),
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = Color.White, // ✅ 꿀벌 노랑 (책갈피 느낌)
                            contentColor = Color.DarkGray // ✅ 딥 네이비 (글자 색상)
                        )
                    ){
                        Row (modifier = Modifier.fillMaxSize(),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.CenterVertically)
                        {
                            Text("회원 가입")
                        }
                    }
                }
                else if (pagerState.value == 1){

                    TextField(
                        value = signUpInfo.userId,
                        onValueChange = {
                            val error = if(it.isBlank()) "아이디를 입력하세요." else null
                            signUpInfo = signUpInfo.copy(userId = it, userIdError = error)
                        },
                        label = { Text("ID을 입력하세요") },
                        isError = signUpInfo.userIdError != null
                    )
                    signUpInfo.userIdError?.let {Text(text = it, color = Color.Red, fontSize = 12.sp)}

                    TextField(
                        value = signUpInfo.password,
                        onValueChange = {
                            val error = if(it.isBlank()) "비밀번호를 입력하세요" else null
                            signUpInfo = signUpInfo.copy(password = it, passwordError = error) },
                        label = { Text("Pw을 입력하세요") }
                    )
                    signUpInfo.passwordError?.let { Text(it, color = Color.Red, fontSize = 12.sp) }

                    // 로그인 버튼이고 서버에 qurey 던져서 db에 해당 코드가 존재하면 값 던지기.
                    Button(onClick =
                        {
                            // 수동 검사

                            val userIdError = if (signUpInfo.userId.isBlank()) "아이디를 입력하세요" else null
                            val passwordError = if (signUpInfo.password.isBlank()) "비밀번호를 입력하세요" else null
                            println("이거 되는거 맞냐?")



                            signUpInfo = signUpInfo.copy(
                                userIdError = userIdError,
                                passwordError = passwordError,
                            )

                            if (listOf(userIdError, passwordError).all { it == null }) {
                                messageSender.send("L1::${signUpInfo.userId}::${signUpInfo.password}") {
                                        response ->
                                    val parts = response.split("::")
                                    val status = parts.getOrNull(0)?.trim()
                                    val message = parts.getOrNull(1)?.trim()
                                    println("서버 응답 원본: [$response]")


                                    signUpInfo = when (status) {
                                        "실패" -> signUpInfo.copy(
                                            userIdError = message,
                                            passwordError = message,
                                            serverMessage = message ?: "중복된 정보",
                                            serverFinalCheckPassed = false
                                        )
                                        "성공" -> signUpInfo.copy(
                                            userIdError = null,
                                            passwordError = null,
                                            serverMessage = message ?: "사용 가능",
                                            serverFinalCheckPassed = true
                                        )
                                        else -> signUpInfo.copy(
                                            serverMessage = "예상치 못한 응답: $response"
                                        )
                                    }

                                    if (status == "성공"){
                                        ProjectViewModel.loadUserData(message!!.toInt())
                                        onNavigate(Screen.HOME, 0)
                                    }


                                } }
                        }, Modifier.fillMaxWidth().height(isHeight/6).padding(4.dp),
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = Color.White, // ✅ 꿀벌 노랑 (책갈피 느낌)
                            contentColor = Color.DarkGray // ✅ 딥 네이비 (글자 색상)
                        )
                    ){
                        Row (modifier = Modifier.fillMaxSize(),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.CenterVertically)
                        {
                            Text("로그인")
                        }
                    }

                    Button({onNavigate(Screen.Login, 2)}, Modifier.fillMaxWidth().height(isHeight/6).padding(4.dp),
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = Color.White, // ✅ 꿀벌 노랑 (책갈피 느낌)
                            contentColor = Color.DarkGray // ✅ 딥 네이비 (글자 색상)
                        )
                    ){
                        Row (modifier = Modifier.fillMaxSize(),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.CenterVertically)
                        {
                            Text("회원 가입 하기")
                        }
                    }

                }
                else if (pagerState.value == 2){
                    Row(modifier = Modifier.fillMaxWidth()) {
                        TextField(
                            value = signUpInfo.name,
                            onValueChange = {
                                val error = if(it.isBlank()) "한글자 이상 입력해주세요" else null
                                signUpInfo = signUpInfo.copy(name = it, nameError = error) },
                            label = { Text("이름을 입력하세요") }
                        )
                        signUpInfo.nameError?.let { Text(it, color = Color.Red, fontSize = 12.sp) }
                    }

                    Row(modifier = Modifier.fillMaxWidth()) {
                        TextField(
                            value = signUpInfo.phoneNumber,
                            onValueChange = {
                                val cleaned = it.filter { ch -> ch.isDigit() } // 숫자만 추출
                                val error = if (!isValidPhoneNumber(cleaned)) "유효하지 않은 번호입니다." else null
                                signUpInfo = signUpInfo.copy(phoneNumber = cleaned, phoneNumberError = error)
                            },
                            label = { Text("전화번호") },
                            isError = signUpInfo.phoneNumberError != null
                        )
                        signUpInfo.phoneNumberError?.let { Text(it, color = Color.Red, fontSize = 12.sp) }

                    }

                    Row(modifier = Modifier.fillMaxWidth()){
                        TextField(
                            value = signUpInfo.userId,
                            onValueChange = {
                                val error = if(it.isBlank() || it.length < 4) "아이디를 4자 이상 입력하세요." else null
                                signUpInfo = signUpInfo.copy(userId = it, userIdError = error)
                                            },
                            label = { Text("ID을 입력하세요") },
                            isError = signUpInfo.userIdError != null
                        )
                        signUpInfo.userIdError?.let {Text(text = it, color = Color.Red, fontSize = 12.sp)}


                        Button(onClick =
                            {
                                if (signUpInfo.phoneNumberError == null && signUpInfo.userIdError == null
                                && signUpInfo.phoneNumber.isNotBlank() && signUpInfo.userId.isNotBlank())
                                {
                                    messageSender.send("R1::${signUpInfo.userId}::${signUpInfo.phoneNumber}")
                                    { response ->
                                        val parts = response.split("::")
                                        val status = parts.getOrNull(0)?.trim()
                                        val message = parts.getOrNull(1)?.trim()
                                        println("서버 응답 원본: [$response]")


                                        signUpInfo = when (status) {
                                            "중복" -> signUpInfo.copy(
                                                userIdError = message,
                                                phoneNumberError = message,
                                                serverMessage = message ?: "중복된 정보",
                                                serverCheckPassed = false
                                            )
                                            "성공" -> signUpInfo.copy(
                                                userIdError = null,
                                                phoneNumberError = null,
                                                serverMessage = message ?: "사용 가능",
                                                serverCheckPassed = true
                                            )
                                            else -> signUpInfo.copy(
                                                serverMessage = "예상치 못한 응답: $response"
                                            )

                                        }
                                    }
                                }

                           }, Modifier.fillMaxWidth().padding(4.dp),
                            colors = ButtonDefaults.buttonColors(
                                backgroundColor = Color.White, // ✅ 꿀벌 노랑 (책갈피 느낌)
                                contentColor = Color.DarkGray // ✅ 딥 네이비 (글자 색상)
                            )
                        ){
                            if (signUpInfo.serverCheckPassed) Text("성공") else Text("중복확인")
                        }
                    }

                    Row(modifier = Modifier.fillMaxWidth()) {
                        TextField(
                            value = signUpInfo.password,
                            onValueChange = {
                                val error = if(it.isBlank() || it.length < 5) "6자 이상으로 작성하세요" else null
                                signUpInfo = signUpInfo.copy(password = it, passwordError = error) },
                            label = { Text("Pw을 입력하세요") }
                        )
                        signUpInfo.passwordError?.let { Text(it, color = Color.Red, fontSize = 12.sp) }
                    }



                    Button(onClick =
                        {
                            // 수동 검사
                            val nameError = if (signUpInfo.name.isBlank()) "이름을 입력해주세요" else null
                            val userIdError = if (signUpInfo.userId.length < 4) "아이디는 4자 이상" else null
                            val passwordError = if (signUpInfo.password.length < 6) "비밀번호는 6자 이상" else null
                            val phoneNumberError = if (!isValidPhoneNumber(signUpInfo.phoneNumber)) "전화번호가 유효하지 않음" else null

                            signUpInfo = signUpInfo.copy(
                                nameError = nameError,
                                userIdError = userIdError,
                                passwordError = passwordError,
                                phoneNumberError = phoneNumberError
                            )

                            if (listOf(nameError, userIdError, passwordError, phoneNumberError).all { it == null } && signUpInfo.serverCheckPassed) {
                                messageSender.send("R2::${signUpInfo.userId}::${signUpInfo.password}::${signUpInfo.phoneNumber}::${signUpInfo.name}") {
                                        response ->
                                    val parts = response.split("::")
                                    val status = parts.getOrNull(0)?.trim()
                                    val message = parts.getOrNull(1)?.trim()
                                    println("서버 응답 원본: [$response]")


                                    signUpInfo = when (status) {
                                        "실패" -> signUpInfo.copy(
                                            userIdError = message,
                                            phoneNumberError = message,
                                            serverMessage = message ?: "회원가입에 실패했습니다.",
                                            serverCheckPassed = false
                                        )
                                        "성공" -> signUpInfo.copy(
                                            userIdError = null,
                                            phoneNumberError = null,
                                            serverMessage = message ?: "사용 가능",
                                            serverCheckPassed = false
                                        )
                                        else -> signUpInfo.copy(
                                            serverMessage = "예상치 못한 응답: $response"
                                        )
                                    }

                                    if (status == "성공"){
                                        onNavigate(Screen.Login, 1)
                                    }

                                } }
                        }, Modifier.fillMaxWidth().height(isHeight/6).padding(4.dp),
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = Color.White, // ✅ 꿀벌 노랑 (책갈피 느낌)
                            contentColor = Color.DarkGray // ✅ 딥 네이비 (글자 색상)
                        )
                    ){
                        Row (modifier = Modifier.fillMaxSize(),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.CenterVertically)
                        {
                            Text("회원가입")
                        }
                    }
                }

                Text(
                    text = signUpInfo.serverMessage,
                    color = if (signUpInfo.serverCheckPassed) Color(0xFF388E3C) else Color.Red,
                    fontSize = 14.sp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp)
                        .background(Color(0xFFF5F5F5))
                )

            }
        }

        // ✅ 하단 아이콘 버튼 바

    }
}



@Composable
fun HomeScreen(onNavigate: (Screen, Int?, Int?) -> Unit, btnIndex: Int?, locateIndex: Int?) {
    var showContent by remember { mutableStateOf(false) }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isWide = maxWidth
        val isHeight = maxHeight

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 70.dp), // 아래 버튼 영역 확보
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            toolbarTop({ onNavigate(Screen.ALERT, null, null) }, isHeight)
            CustomUI.CustomText(
                text = "Today's date is ${todayDate()}",
                mdpd = 20,
                fontSize = 24
            )
            Text(text = "Wide = $isWide", fontSize = 12.sp)
            Text(text = "Height = $isHeight", fontSize = 12.sp)
            Text(text = "userid = ${ProjectViewModel.userId}", fontSize = 12.sp)
            CustomUI.CustomButton(
                text = "서버 연결 및 메세지 전송",
                onClick = {
                    messageSender.send("버튼 클릭: 안녕 서버야!") {
                        println("서버 응답: $it")
                    }
                }
            )

            CustomUI.CustomButton(
                text = "서버 연결 중단",
                onClick = {
                    messageSender.disconnect()
                }
            )


            Spacer(modifier = Modifier.height(16.dp))

            // ... 여기에 다른 UI 요소들 ...
        }

        // ✅ 하단 아이콘 버튼 바
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(Color.White),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly

        ) {
            toolbarUpside(onClick = listOf(
                { onNavigate(Screen.HOME, 0, 1) },
                { onNavigate(Screen.LABMAIN, 0, 2) },
                { onNavigate(Screen.OPTION, 0, 3) }

            )
//            toolbarUpside(onClick = listOf(
//                { onNavigate(Screen.REALLOADING, 0, 1) },
//                { onNavigate(Screen.REALLOADING, 0, 2) },
//                { onNavigate(Screen.REALLOADING, 0, 3) }
//
//            )
                , isHeight, isWide, booleanArrayOf(false, true, true, true))
        }
    }
}


@Composable
fun LScreen(onNavigate: (Screen, Int?, Int?) -> Unit, btnIndex: Int?, locateIndex: Int?) {

    val scope = rememberCoroutineScope()

    // 3초 후 자동 전환
    LaunchedEffect(Unit) {
        delay(3000)

        when (locateIndex){
            1 -> { // HomeScreen
                 onNavigate (Screen.HOME, null , null)
            }
            2 -> { // Labmain
                 onNavigate (Screen.LABMAIN, null , null)
            }
            3 -> { // HomeScreen
                 onNavigate (Screen.OPTION, null , null)
            }

        }
        // 여기서 화면 전환
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1B5E20)),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Image(
                painter = painterResource(Res.drawable.bugtorylogo),
                contentDescription = "관찰",
            )

            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "Loading...",
                fontSize = 18.sp,
                color = Color.White
            )
        }
    }
}




@Composable
fun LabMainScreen(onNavigate: (Screen, Int?) -> Unit, onBack: () -> Unit, btnIndex: Int?) {
    val pagerState = remember { mutableStateOf(0) }
    val viewModel: ProjectViewModel = remember { ProjectViewModel() }
    val scope = rememberCoroutineScope()
    val pretendardFontFamily = FontFamily(Font(Res.font.pretendard_semibold, weight = FontWeight.SemiBold))

    val currentProjectsName by viewModel.currentProjectName.collectAsState()
    val currentProjectsType by viewModel.currentProjectTYPE.collectAsState()
    val currentProjectsCreature by viewModel.currentCreature.collectAsState()
    val currentProjectsCase by viewModel.currentCase.collectAsState()
    val currentProjectsCaseSecond by viewModel.currentCaseSecond.collectAsState()
    val currentProjectsControl by viewModel.currentControl.collectAsState()

    val beforeProjects: List<String> = listOf()

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isWide = maxWidth
        val isHeight = maxHeight
        val scrollState = rememberScrollState()

        val isReady = listOf(
            currentProjectsName.size,
            currentProjectsType.size,
            currentProjectsCreature.size,
            currentProjectsCase.size,
        ).distinct().size == 1 && currentProjectsName.isNotEmpty()

        LaunchedEffect(Unit) {
            viewModel.loadCurrentProject(ProjectViewModel.userId)
        }

        Column(modifier = Modifier.fillMaxSize()) {
            toolbarTop({ onNavigate(Screen.ALERT, null) }, isHeight)

            Divider(color = Color.Gray, thickness = 1.dp)

            Text(
                text = "새로 추가하기",
                fontSize = 16.sp,
                fontFamily = pretendardFontFamily,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(start = 3.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth().padding(start = 3.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                CustomUI.ResponsiveButton({ onNavigate(Screen.LOAD, 0) }, Res.drawable.observation, Res.drawable.observation, "관찰 & 사육", isWide / 4, isWide / 4, iconsize = isWide / 8)
                CustomUI.ResponsiveButton({ onNavigate(Screen.LOAD, 1) }, Res.drawable.compare, Res.drawable.compare, "대조군 실험", isWide / 4, isWide / 4, iconsize = isWide / 8)
            }

            Divider(color = Color.Gray, thickness = 1.dp)

            Text(
                text = "내 프로젝트",
                fontSize = 16.sp,
                fontFamily = pretendardFontFamily,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(start = 3.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth().padding(start = 3.dp)
            ) {
                CustomUI.bookmarkButton({ pagerState.value = 0 }, "현재", isWide, isHeight)
                CustomUI.bookmarkButton({ pagerState.value = 1 }, "과거", isWide, isHeight)
            }

            if (isReady) {
                val projectCount = currentProjectsName.size
                LazyColumn(
                    modifier = Modifier.fillMaxWidth()
                        .height(isHeight - isHeight / 5 - isWide / 4)
                        .padding(horizontal = 16.dp)
                ) {
                    items(projectCount) { index ->
                        val name = currentProjectsName[index]
                        val type = currentProjectsType[index]
                        val screenType = if (type == "1") 0 else 1
                        val icon = if (type == "1") Res.drawable.observation else Res.drawable.compare

                        Button(
                            onClick = { onNavigate(Screen.LAB, screenType) },
                            modifier = Modifier.fillMaxWidth().height(isHeight / 6).padding(4.dp),
                            colors = ButtonDefaults.buttonColors(
                                backgroundColor = Color.White,
                                contentColor = Color.DarkGray
                            )
                        ) {
                            Row(
                                modifier = Modifier.fillMaxSize(),
                                horizontalArrangement = Arrangement.SpaceEvenly,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Image(
                                    painter = painterResource(icon),
                                    contentDescription = "타입",
                                    modifier = Modifier.size(isHeight / 10)
                                )
                                Spacer(modifier = Modifier.width(16.dp))
                                Column(
                                    modifier = Modifier.fillMaxSize(),
                                    verticalArrangement = Arrangement.SpaceEvenly
                                ) {
                                    Text(text = name, fontSize = 30.sp, fontFamily = pretendardFontFamily, fontWeight = FontWeight.Bold)
                                    Text(text = "주제 : 관찰 or 실험", fontSize = 20.sp, fontFamily = pretendardFontFamily, fontWeight = FontWeight.SemiBold)
                                    Text(text = "개요 상세히", fontSize = 16.sp, fontFamily = pretendardFontFamily, fontWeight = FontWeight.SemiBold)
                                }
                            }
                        }
                    }
                }
            } else {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
        }

        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(Color.White),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            toolbarUpside(
                onClick = listOf(
                    { onNavigate(Screen.HOME, 0) },
                    { onNavigate(Screen.LABMAIN, 0) },
                    { onNavigate(Screen.OPTION, 0) }
                ),
                isHeight,
                isWide,
                booleanArrayOf(true, false, true, true)
            )
        }
    }
}


@Composable
fun ScrollAwareToolbar() {
    val scrollState = rememberLazyListState() // LazyColumn 스크롤 상태

    // ✅ 현재 버튼이 축소 상태인지 저장하는 상태값
    var isCollapsed by remember { mutableStateOf(false) }

    // ✅ 특정 스크롤 위치(100px)를 기준으로 상태 변경
    LaunchedEffect(scrollState.firstVisibleItemScrollOffset) {
        val currentOffset = scrollState.firstVisibleItemScrollOffset
        if (currentOffset > 100 && !isCollapsed) {
            isCollapsed = true // 100px 이상이면 축소
        } else if (currentOffset < 100 && isCollapsed) {
            isCollapsed = false // 100px 미만이면 원래 크기로 복귀
        }
    }

    // ✅ 버튼 크기 & 내부 요소 크기 애니메이션 적용
    val buttonHeight by animateDpAsState(if (isCollapsed) 40.dp else 60.dp)
    val textSize by animateFloatAsState(if (isCollapsed) 12f else 16f)

    // ✅ 아이콘 표시 여부 (isCollapsed 값으로 조절)
    val showIcon by remember { derivedStateOf { !isCollapsed } }

    Column(modifier = Modifier.fillMaxSize()) {
        // ✅ 1. 고정된 상단 바
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(8.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(
                    onClick = { /* 클릭 동작 */ },
                    modifier = Modifier
                        .width(120.dp)
                        .height(buttonHeight),
                    colors = ButtonDefaults.buttonColors(backgroundColor = AccentBlue)
                ) {
                    if (showIcon) {
                        Icon(
                            painter = painterResource(Res.drawable.home),
                            contentDescription = "홈 아이콘",
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(Modifier.width(4.dp))
                    }
                    Text("홈", fontSize = textSize.sp)
                }
            }
        }

        // ✅ 2. 스크롤 가능한 리스트
        LazyColumn(
            state = scrollState,
            modifier = Modifier.fillMaxSize()
        ) {
            items(50) { index ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .background(if (index % 2 == 0) Color.LightGray else Color.White),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("아이템 $index", fontSize = 18.sp)
                }
            }
        }
    }
}



@OptIn(ExperimentalFoundationApi::class)
@Composable
fun LabScreen(onNavigate: (Screen, Int?) -> Unit, onBack:() -> Unit, btnIndex: Int?) {
    val pagerState = rememberPagerState(pageCount = {4}, initialPage = lablocate) // ✅ remember로 상태 관리
    val scope = rememberCoroutineScope() // ✅ CoroutineScope 추가

    val startDate = LocalDate(2025, 1, 1)
    val endDate = LocalDate(2025, 12, 31) // 또는 LocalDate.todayIn(...)

    var selectedDate by remember {
        mutableStateOf(startDate) // or 오늘 날짜
    }

    when (btnIndex){
        0 -> {
            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val isWide = maxWidth
                val isHeight = maxHeight

                Column(modifier = Modifier.fillMaxSize()) {
                    // ✅ 책갈피 버튼 (탭처럼 사용)
                    toolbarTop({ onNavigate(Screen.ALERT, null) }, isHeight)

                    Spacer(modifier = Modifier.height(10.dp))
                    Text("   날짜를 선택해주세요")


                    CustomUI.SwipeableDateSelector(
                        selectedDate = selectedDate,
                        startDate = startDate,
                        endDate = endDate,
                        onDateChange = { selectedDate = it }
                    )

                    Divider(color = Color.Gray, thickness = 1.dp)
                    Row(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        listOf("요약", "성장단계", "세부사항", "카메라").forEachIndexed { index, title ->
                            CustomUI.bookmarkButton(
                                onClick = {
                                    scope.launch {
                                        pagerState.animateScrollToPage(index) // ✅ 코루틴 내부에서 실행
                                        lablocate = index
                                    }
                                },
                                text = title,
                                w = isWide,
                                h = isHeight
                            )
                        }

                    }
                    Divider(color = Color.Gray, thickness = 1.dp)
                    // ✅ 가로 슬라이드 화면 전환 (Page Slider)
                    HorizontalPager(
                        state = pagerState,
                        modifier = Modifier.weight(1f)
                    ) { page ->
                        when (page) {
                            0 -> { LabSummary(onNavigate, btnIndex); lablocate = 0 }
                            1 -> { LabStatus(onNavigate, btnIndex); lablocate = 1 }
                            2 -> { LabEnvironment(onNavigate, btnIndex); lablocate = 2 }
                            3 -> { LabCamera(onNavigate, btnIndex); lablocate = 3 }
                        }
                    }
                }

                // ✅ 하단 네비게이션 바
                Row(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .background(Color.White),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    toolbarUpside(onClick = listOf(
                        { onNavigate(Screen.HOME, 0) },
                        { onNavigate(Screen.LABMAIN, 0) },
                        { onNavigate(Screen.OPTION, 0) }

                        ), isHeight, isWide, booleanArrayOf(true, false, true, true))
                }
            }
        }
        1 -> {
            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val isWide = maxWidth
                val isHeight = maxHeight

                Column(modifier = Modifier.fillMaxSize()) {
                    // ✅ 책갈피 버튼 (탭처럼 사용)
                    toolbarTop({ onNavigate(Screen.ALERT, null) }, isHeight)

                    Spacer(modifier = Modifier.height(10.dp))
                    Text("   날짜를 선택해주세요")


                    CustomUI.SwipeableDateSelector(
                        selectedDate = selectedDate,
                        startDate = startDate,
                        endDate = endDate,
                        onDateChange = { selectedDate = it }
                    )

                    Divider(color = Color.Gray, thickness = 1.dp)
                    Row(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        listOf("요약", "환경", "세부사항", "카메라").forEachIndexed { index, title ->
                            CustomUI.bookmarkButton(
                                onClick = {
                                    scope.launch {
                                        pagerState.animateScrollToPage(index) // ✅ 코루틴 내부에서 실행
                                        lablocate = index
                                    }
                                },
                                text = title,
                                w = isWide,
                                h = isHeight
                            )
                        }
                    }
                    Divider(color = Color.Gray, thickness = 1.dp)
                    // ✅ 가로 슬라이드 화면 전환 (Page Slider)
                    HorizontalPager(
                        state = pagerState,
                        modifier = Modifier.weight(1f)
                    ) { page ->
                        when (page) {
                            0 -> { LabSummary(onNavigate, btnIndex); lablocate = 0 }
                            1 -> { LabStatus(onNavigate, btnIndex); lablocate = 1 }
                            2 -> { LabEnvironment(onNavigate, btnIndex); lablocate = 2 }
                            3 -> { LabCamera(onNavigate, btnIndex); lablocate = 3 }
                        }
                    }
                }

                // ✅ 하단 네비게이션 바
                Row(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .background(Color.White),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    toolbarUpside(onClick = listOf(
                        { onNavigate(Screen.HOME, 0) },
                        { onNavigate(Screen.LABMAIN, 0) },
                        { onNavigate(Screen.OPTION, 0) }

                        ), isHeight, isWide, booleanArrayOf(true, false, true, true))
                }
            }
        }
    }



}

@Composable
fun LabContent(title: String, screenLocate: Int, bigscreen: Int) {
    lablocate = screenLocate
    val creatureStep = listOf<DrawableResource>(Res.drawable.egg, Res.drawable.worm, Res.drawable.cocoon, Res.drawable.moth)
    val creatureStatus = listOf<DrawableResource>(Res.drawable.verydry, Res.drawable.veryhot, Res.drawable.verycold, Res.drawable.veryhumid)
    val creatureName = listOf<String>("알", "애벌레", "번데기", "성충")
    val pretendardFontFamily = FontFamily(
        Font(Res.font.pretendard_semibold, weight = FontWeight.SemiBold) // ✅ 공통 플랫폼에서 동작!
    )

    var currentStage by remember { mutableStateOf(0) } // 이게 다이얼

    BoxWithConstraints {
        val isWide = maxWidth
        val isHeight = maxHeight
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

            when (bigscreen){
                0 -> {
                    when (screenLocate){
                        0 -> {

                            LazyColumn(
                                modifier = Modifier.fillMaxWidth()
                                    .height(isHeight - isHeight / 5) // ✅ 툴바 높이만큼 빼기
                                    .padding(horizontal = 16.dp)
                            )
                            {
                                item{
                                    Column(modifier = Modifier.fillMaxWidth().wrapContentHeight(),
                                        horizontalAlignment = Alignment.CenterHorizontally){
                                        Image(
                                            painter = painterResource(creatureStep[1]), // ✅ 여기에 이미지 리소스 사용
                                            contentDescription = creatureName[1],
                                            modifier = Modifier.width(isWide / 2).height(isHeight / 4)
                                        )
                                        Spacer(modifier = Modifier.height(20.dp))
                                        Text("(번데기) 단계까지 D-12", fontFamily = pretendardFontFamily, fontWeight = FontWeight.Bold, fontSize = 30.sp)
                                    }

                                    Spacer(modifier = Modifier.height(20.dp))
                                    Divider(color = Color.LightGray, thickness = 0.5.dp)
                                    Spacer(modifier = Modifier.height(20.dp))
                                    Text("※특이사항", fontFamily = pretendardFontFamily, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                }
                                items(4) { index -> // 50개의 행 생성
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.Center
                                    ) {
                                        Image(
                                            painter = painterResource(creatureStatus[index]), // ✅ 여기에 이미지 리소스 사용
                                            contentDescription = creatureName[index],
                                            modifier = Modifier.width(isWide / 2).height(isHeight / 4)
                                        )

                                    }
                                    Divider(color = Color.LightGray, thickness = 0.5.dp)
                                }
                                item{
                                    Spacer(modifier = Modifier.height(20.dp))
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.Center
                                    ){
                                        Text("현재 곤충이 덥고 습하고 춥고 건조한 상태에요", fontFamily = pretendardFontFamily, fontWeight = FontWeight.Bold, fontSize = 25.sp)
                                    }

                                    Spacer(modifier = Modifier.height(20.dp))
                                }
                            }
                        }
                        1 ->{
                            LazyColumn(
                                modifier = Modifier.fillMaxWidth()
                                    .height(isHeight - isHeight / 10) // ✅ 툴바 높이만큼 빼기
                                    .padding(horizontal = 16.dp)
                            ){
                                item {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        CustomUI.InsectLifeCycleSlider(
                                            currentStage = currentStage,
                                            onStageSelected = { currentStage = it }
                                        )

                                        Image(
                                            painter = painterResource(creatureStep[currentStage]), // ✅ 여기에 이미지 리소스 사용
                                            contentDescription = creatureName[currentStage],
                                            modifier = Modifier.width(isWide / 2).height(isHeight / 4)
                                        )


                                        Text(
                                            text = listOf("알", "애벌레", "번데기", "성충")[currentStage],
                                            fontSize = 30.sp,
                                            fontWeight = FontWeight.Medium
                                        )
                                        Divider(color = Color.LightGray, thickness = 0.5.dp)
                                    }
                                }
                                item{
                                    Column (horizontalAlignment = Alignment.Start) {
                                        Text(
                                            text = "색깔 : 흰색",
                                            fontSize = 20.sp,
                                            fontWeight = FontWeight.Medium
                                        )
                                        Spacer(modifier = Modifier.height(20.dp))
                                        Text(
                                            text = "평균크기 : 180cm",
                                            fontSize = 20.sp,
                                            fontWeight = FontWeight.Medium
                                        )
                                        Spacer(modifier = Modifier.height(20.dp))
                                        Text(
                                            text = "생장시간 : 30일",
                                            fontSize = 20.sp,
                                            fontWeight = FontWeight.Medium
                                        )
                                        Spacer(modifier = Modifier.height(20.dp))
                                        Text(
                                            text = "평균 온도 : 30도",
                                            fontSize = 20.sp,
                                            fontWeight = FontWeight.Medium
                                        )
                                        Spacer(modifier = Modifier.height(20.dp))
                                        Text(
                                            text = "평균 습도 : 80%",
                                            fontSize = 20.sp,
                                            fontWeight = FontWeight.Medium
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(20.dp))
                                    Spacer(modifier = Modifier.height(20.dp))

                                }
                            }
                        }
                        2 ->{
                            LazyColumn(
                                modifier = Modifier.fillMaxWidth()
                                    .height(isHeight - isHeight / 10) // ✅ 툴바 높이만큼 빼기
                                    .padding(horizontal = 16.dp)
                            )
                            {
                                item{
                                    Column(modifier = Modifier.fillMaxWidth().wrapContentHeight(),
                                        horizontalAlignment = Alignment.CenterHorizontally){
                                        Row(modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.Start){

                                            CustomUI.bookmarkButton({}, "글", isWide,isHeight)
                                            CustomUI.bookmarkButton({}, "차트", isWide,isHeight)
                                        }


                                        Spacer(modifier = Modifier.height(10.dp))
                                        Divider(color = Color.LightGray, thickness = 0.5.dp)
                                        Text("중요 내용", fontFamily = pretendardFontFamily, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                        Spacer(modifier = Modifier.height(20.dp))
                                        Text("온도가 낮아요!!", fontFamily = pretendardFontFamily, fontWeight = FontWeight.Bold, fontSize = 50.sp)
                                        Divider(color = Color.LightGray, thickness = 0.5.dp)
                                    }

                                    Spacer(modifier = Modifier.height(20.dp))
                                    Divider(color = Color.LightGray, thickness = 0.5.dp)
                                    Spacer(modifier = Modifier.height(20.dp))
                                    Text("세부항목", fontFamily = pretendardFontFamily, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                }

                                item{
                                    Spacer(modifier = Modifier.height(20.dp))
                                    Column(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalAlignment = Alignment.Start
                                    ){
                                        Text(
                                            text = "내부 온도 : 30도",
                                            fontSize = 20.sp,
                                            fontWeight = FontWeight.Medium
                                        )
                                        Spacer(modifier = Modifier.height(20.dp))

                                        Text(
                                            text = "내부 습도 : 30도",
                                            fontSize = 20.sp,
                                            fontWeight = FontWeight.Medium
                                        )
                                        Spacer(modifier = Modifier.height(20.dp))

                                        Text(
                                            text = "객체별 길이 : 30도",
                                            fontSize = 20.sp,
                                            fontWeight = FontWeight.Medium
                                        )
                                        Spacer(modifier = Modifier.height(20.dp))

                                        Text(
                                            text = "객체별 온도 : 30도",
                                            fontSize = 20.sp,
                                            fontWeight = FontWeight.Medium
                                        )
                                        Spacer(modifier = Modifier.height(20.dp))

                                        Text(
                                            text = "다음 생육단계까지 남은 일 : 30도",
                                            fontSize = 20.sp,
                                            fontWeight = FontWeight.Medium
                                        )
                                        Spacer(modifier = Modifier.height(20.dp))
                                    }

                                    Spacer(modifier = Modifier.height(20.dp))
                                }
                            }

                        }

                        3 -> {
                            Text(
                                text = "카메라",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
                1 -> {
                    when (screenLocate){
                        0 -> {
                            LazyColumn(
                                modifier = Modifier.fillMaxWidth()
                                    .height(isHeight - isHeight / 5) // ✅ 툴바 높이만큼 빼기
                                    .padding(horizontal = 16.dp)
                            )
                            {
                                item{
                                    Column(modifier = Modifier.fillMaxWidth().wrapContentHeight(),
                                        horizontalAlignment = Alignment.CenterHorizontally){
                                        Text("변인통제", fontFamily = pretendardFontFamily, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                        Image(
                                            painter = painterResource(Res.drawable.ctemperature), // ✅ 여기에 이미지 리소스 사용
                                            contentDescription = creatureName[1],
                                            modifier = Modifier.width(isWide / 2).height(isHeight / 4)
                                        )
                                    }

                                    Spacer(modifier = Modifier.height(20.dp))
                                    Divider(color = Color.LightGray, thickness = 0.5.dp)
                                    Spacer(modifier = Modifier.height(20.dp))
                                    Text("뚜렷한 차이점", fontFamily = pretendardFontFamily, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                }

                                item{
                                    Spacer(modifier = Modifier.height(20.dp))
                                    Text("1순위 : 길이 <12cm>", fontFamily = pretendardFontFamily, fontWeight = FontWeight.Bold, fontSize = 25.sp)
                                    Spacer(modifier = Modifier.height(20.dp))

                                    Text("2순위 : 객체별 온도 <2도>", fontFamily = pretendardFontFamily, fontWeight = FontWeight.Bold, fontSize = 25.sp)
                                    Spacer(modifier = Modifier.height(20.dp))

                                    Text("3순위 : 성장속도 <1일>", fontFamily = pretendardFontFamily, fontWeight = FontWeight.Bold, fontSize = 25.sp)
                                    Spacer(modifier = Modifier.height(20.dp))

                                    Spacer(modifier = Modifier.height(20.dp))
                                }
                            }
                        }
                        1 ->{
                            LazyColumn(
                                modifier = Modifier.fillMaxWidth()
                                    .height(isHeight - isHeight / 10) // ✅ 툴바 높이만큼 빼기
                                    .padding(horizontal = 16.dp)
                            ){
                                item {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        CustomUI.InsectLifeCycleSlider(
                                            currentStage = currentStage,
                                            onStageSelected = { currentStage = it }
                                        )

                                        Image(
                                            painter = painterResource(creatureStep[currentStage]), // ✅ 여기에 이미지 리소스 사용
                                            contentDescription = creatureName[currentStage],
                                            modifier = Modifier.width(isWide / 2).height(isHeight / 4)
                                        )


                                        Text(
                                            text = listOf("알", "애벌레", "번데기", "성충")[currentStage],
                                            fontSize = 30.sp,
                                            fontWeight = FontWeight.Medium
                                        )
                                        Divider(color = Color.LightGray, thickness = 0.5.dp)
                                    }
                                }
                                item{
                                    Column (horizontalAlignment = Alignment.Start) {
                                        Text(
                                            text = "색깔 : 흰색",
                                            fontSize = 20.sp,
                                            fontWeight = FontWeight.Medium
                                        )
                                        Spacer(modifier = Modifier.height(20.dp))
                                        Text(
                                            text = "평균크기 : 180cm",
                                            fontSize = 20.sp,
                                            fontWeight = FontWeight.Medium
                                        )
                                        Spacer(modifier = Modifier.height(20.dp))
                                        Text(
                                            text = "생장시간 : 30일",
                                            fontSize = 20.sp,
                                            fontWeight = FontWeight.Medium
                                        )
                                        Spacer(modifier = Modifier.height(20.dp))
                                        Text(
                                            text = "평균 온도 : 30도",
                                            fontSize = 20.sp,
                                            fontWeight = FontWeight.Medium
                                        )
                                        Spacer(modifier = Modifier.height(20.dp))
                                        Text(
                                            text = "평균 습도 : 80%",
                                            fontSize = 20.sp,
                                            fontWeight = FontWeight.Medium
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(20.dp))
                                    Spacer(modifier = Modifier.height(20.dp))

                                }
                            }
                        }
                        2 ->{
                            LazyColumn(
                                modifier = Modifier.fillMaxWidth()
                                    .height(isHeight - isHeight / 10) // ✅ 툴바 높이만큼 빼기
                                    .padding(horizontal = 16.dp)
                            )
                            {
                                item{
                                    Column(modifier = Modifier.fillMaxWidth().wrapContentHeight(),
                                        horizontalAlignment = Alignment.CenterHorizontally){
                                        Row(modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.Start){

                                            CustomUI.bookmarkButton({}, "글", isWide,isHeight)
                                            CustomUI.bookmarkButton({}, "차트", isWide,isHeight)
                                        }


                                        Spacer(modifier = Modifier.height(10.dp))
                                        Divider(color = Color.LightGray, thickness = 0.5.dp)
                                        Text("중요 내용", fontFamily = pretendardFontFamily, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                        Spacer(modifier = Modifier.height(20.dp))
                                        Text("온도가 낮아요!!", fontFamily = pretendardFontFamily, fontWeight = FontWeight.Bold, fontSize = 50.sp)
                                        Divider(color = Color.LightGray, thickness = 0.5.dp)
                                    }

                                    Spacer(modifier = Modifier.height(20.dp))
                                    Divider(color = Color.LightGray, thickness = 0.5.dp)
                                    Spacer(modifier = Modifier.height(20.dp))

                                }

                                item{
                                    Spacer(modifier = Modifier.height(20.dp))
                                    Column(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalAlignment = Alignment.Start
                                    ){
                                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween){
                                            Text(
                                                text = "케이스1",
                                                fontSize = 24.sp,
                                                fontWeight = FontWeight.Medium
                                            )

                                            Text(
                                                text = "케이스2",
                                                fontSize = 24.sp,
                                                fontWeight = FontWeight.Medium
                                            )
                                        }
                                        Spacer(modifier = Modifier.height(20.dp))

                                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween){
                                            Text(
                                                text = "내부 온도 : 30도",
                                                fontSize = 20.sp,
                                                fontWeight = FontWeight.Medium
                                            )

                                            Text(
                                                text = "내부 온도 : 30도",
                                                fontSize = 20.sp,
                                                fontWeight = FontWeight.Medium
                                            )
                                        }

                                        Spacer(modifier = Modifier.height(20.dp))

                                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween){
                                            Text(
                                                text = "내부 습도 : 30도",
                                                fontSize = 20.sp,
                                                fontWeight = FontWeight.Medium
                                            )
                                            Text(
                                                text = "내부 습도 : 30도",
                                                fontSize = 20.sp,
                                                fontWeight = FontWeight.Medium
                                            )
                                        }

                                        Spacer(modifier = Modifier.height(20.dp))

                                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween){
                                            Text(
                                                text = "객체별 길이 : 30도",
                                                fontSize = 20.sp,
                                                fontWeight = FontWeight.Medium
                                            )
                                            Text(
                                                text = "객체별 길이 : 30도",
                                                fontSize = 20.sp,
                                                fontWeight = FontWeight.Medium
                                            )
                                        }

                                        Spacer(modifier = Modifier.height(20.dp))

                                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween){
                                            Text(
                                                text = "객체별 온도 : 30도",
                                                fontSize = 20.sp,
                                                fontWeight = FontWeight.Medium
                                            )
                                            Text(
                                                text = "객체별 온도 : 30도",
                                                fontSize = 20.sp,
                                                fontWeight = FontWeight.Medium
                                            )
                                        }

                                        Spacer(modifier = Modifier.height(20.dp))

                                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween){
                                            Text(
                                                text = "다음 생육단계까지 남은 일 : 30도",
                                                fontSize = 20.sp,
                                                fontWeight = FontWeight.Medium
                                            )
                                            Text(
                                                text = "다음 생육단계까지 남은 일 : 30도",
                                                fontSize = 20.sp,
                                                fontWeight = FontWeight.Medium
                                            )
                                        }
                                        Spacer(modifier = Modifier.height(20.dp))
                                    }

                                    Spacer(modifier = Modifier.height(20.dp))
                                }
                            }

                        }

                        3 -> {
                            Text(
                                text = "카메라",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
            }

            // ✅ 스크롤 가능한 테이블 내용

        }
    }


//    Column(
//        Modifier.fillMaxSize().padding(20.dp),
//        horizontalAlignment = Alignment.CenterHorizontally,
//        verticalArrangement = Arrangement.Center
//    ) {
//        Text(title, fontSize = 24.sp, fontWeight = FontWeight.Bold)
//        Spacer(Modifier.height(16.dp))
//    }
}

// ✅ 개별 페이지 적용
@Composable
fun LabSummary(onNavigate: (Screen, Int?) -> Unit, btnIndex: Int?) {
    LabContent("실험실 요약 화면입니다!", 0, bigscreen = btnIndex ?: 0)
}

@Composable
fun LabStatus(onNavigate: (Screen, Int?) -> Unit, btnIndex: Int?) {
    LabContent("실험실 성장단계 화면입니다!", 1, bigscreen = btnIndex ?: 0)
}

@Composable
fun LabEnvironment(onNavigate: (Screen, Int?) -> Unit, btnIndex: Int?) {
    LabContent("실험실 세부단계 화면입니다!", 2, bigscreen = btnIndex ?: 0)
}

@Composable
fun LabCamera(onNavigate: (Screen, Int?) -> Unit, btnIndex: Int?) {
    LabContent("카메라 화면입니다!", 3, bigscreen = btnIndex ?: 0)
}

//@Composable
//fun ChartScreen(onNavigate: (Screen) -> Unit, onBack:() -> Unit) {
//    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
//        val isWide = maxWidth
//        val isHeight = maxHeight
//        toolbarTop({ onNavigate(Screen.ALERT) }, isHeight)
//        Column(
//            Modifier.fillMaxSize().padding(20.dp),
//            horizontalAlignment = Alignment.CenterHorizontally,
//            verticalArrangement = Arrangement.Center
//        ) {
//            Text("이곳은 차트 화면입니다!", fontSize = 24.sp)
//            Spacer(Modifier.height(16.dp))
//
//        }
//        Row(
//            modifier = Modifier
//                .align(Alignment.BottomCenter)
//                .fillMaxWidth()
//                .background(Color.White),
//            verticalAlignment = Alignment.CenterVertically,
//            horizontalArrangement = Arrangement.SpaceEvenly
//        ) {
//            toolbarUpside(onClick = listOf(
//                { onNavigate(Screen.HOME) },
//                { onNavigate(Screen.LABMAIN) },
//                { onNavigate(Screen.History) },
//                { onNavigate(Screen.OPTION) },
//
//                ), isHeight, isWide, booleanArrayOf(false, true, true, true))
//        }
//    }
//}

@Composable
fun HistoryScreen(onNavigate: (Screen) -> Unit, onBack:() -> Unit) {
    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isWide = maxWidth
        val isHeight = maxHeight
        toolbarTop({ onNavigate(Screen.ALERT) }, isHeight)
        Column(
            Modifier.fillMaxSize().padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("이곳은 리포트 화면입니다!", fontSize = 24.sp)
            Spacer(Modifier.height(16.dp))

        }
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(Color.White),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            toolbarUpside(onClick = listOf(
                { onNavigate(Screen.HOME) },
                { onNavigate(Screen.LABMAIN) },
                { onNavigate(Screen.OPTION) }

                ), isHeight, isWide, booleanArrayOf(true, true, false, true))
        }
    }
}

@Composable
fun OptionScreen(onNavigate: (Screen) -> Unit, onBack:() -> Unit) {
    val pagerState = rememberPagerState(pageCount = {3}, initialPage = lablocate) // ✅ remember로 상태 관리
    val scope = rememberCoroutineScope() // ✅ CoroutineScope 추가

    val pretendardFontFamily = FontFamily(
        Font(Res.font.pretendard_semibold, weight = FontWeight.SemiBold) // ✅ 공통 플랫폼에서 동작!
    )
    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isWide = maxWidth
        val isHeight = maxHeight
        val scrollState = rememberScrollState()
        val isCollapsed = remember { derivedStateOf { scrollState.value > 100 } } // 100px 이상 스크롤 시 축소


        Column(modifier = Modifier.fillMaxSize()) {
            // ✅ 책갈피 버튼 (탭처럼 사용)
            toolbarTop({ onNavigate(Screen.ALERT) }, isHeight)

            Divider(color = Color.Gray, thickness = 1.dp)

            Row(
                modifier = Modifier.fillMaxWidth().padding(start = 3.dp)
//                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Text(
                    text = "환경설정",                                     // ✅ [필수] 표시할 텍스트 문자열
                    fontSize = 20.sp,
                    fontFamily = pretendardFontFamily,
                    fontWeight = FontWeight.SemiBold,                    // ⭕ [선택] 텍스트 굵
                )

            }
            // ✅ 가로 슬라이드 화면 전환 (Page Slider)
            LazyColumn(
                modifier = Modifier.fillMaxWidth()
                    .height(isHeight - isHeight/5-isWide/4) // ✅ 툴바 높이만큼 빼기
                    .padding(horizontal = 16.dp)
            ) {

                item{ // 50개의 행 생성

                    Button({}, Modifier.fillMaxWidth().height(isHeight/6).padding(4.dp),
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = Color.White, // ✅ 꿀벌 노랑 (책갈피 느낌)
                            contentColor = Color.DarkGray // ✅ 딥 네이비 (글자 색상)
                        )
                    ){
                        Row (modifier = Modifier.fillMaxSize(),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.CenterVertically){
                            Image(
                                painter = painterResource(Res.drawable.acount),
                                contentDescription = "계정",
                                modifier = Modifier.size(isHeight/10)
                            )
                            Spacer(modifier = Modifier.width(16.dp))

                            Column(modifier = Modifier.fillMaxSize(),
                                verticalArrangement = Arrangement.SpaceEvenly){
                                Text(text = "계정 설정", fontSize = 30.sp, fontFamily = pretendardFontFamily, fontWeight= FontWeight.Bold)
                            }
                        }
                    }

                    Button({}, Modifier.fillMaxWidth().height(isHeight/6).padding(4.dp),
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = Color.White, // ✅ 꿀벌 노랑 (책갈피 느낌)
                            contentColor = Color.DarkGray // ✅ 딥 네이비 (글자 색상)
                        )
                    ){
                        Row (modifier = Modifier.fillMaxSize(),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.CenterVertically){
                            Image(
                                painter = painterResource(Res.drawable.authorize),
                                contentDescription = "권한",
                                modifier = Modifier.size(isHeight/10)
                            )
                            Spacer(modifier = Modifier.width(16.dp))

                            Column(modifier = Modifier.fillMaxSize(),
                                verticalArrangement = Arrangement.SpaceEvenly){
                                Text(text = "권한", fontSize = 30.sp, fontFamily = pretendardFontFamily, fontWeight= FontWeight.Bold)
                            }
                        }
                    }

                    Button({}, Modifier.fillMaxWidth().height(isHeight/6).padding(4.dp),
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = Color.White, // ✅ 꿀벌 노랑 (책갈피 느낌)
                            contentColor = Color.DarkGray // ✅ 딥 네이비 (글자 색상)
                        )
                    ){
                        Row (modifier = Modifier.fillMaxSize(),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.CenterVertically){
                            Image(
                                painter = painterResource(Res.drawable.logout),
                                contentDescription = "로그아웃",
                                modifier = Modifier.size(isHeight/10)
                            )
                            Spacer(modifier = Modifier.width(16.dp))

                            Column(modifier = Modifier.fillMaxSize(),
                                verticalArrangement = Arrangement.SpaceEvenly){
                                Text(text = "로그아웃", fontSize = 30.sp, fontFamily = pretendardFontFamily, fontWeight= FontWeight.Bold)
                            }
                        }
                    }

                    Button({}, Modifier.fillMaxWidth().height(isHeight/6).padding(4.dp),
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = Color.White, // ✅ 꿀벌 노랑 (책갈피 느낌)
                            contentColor = Color.DarkGray // ✅ 딥 네이비 (글자 색상)
                        )
                    ){
                        Row (modifier = Modifier.fillMaxSize(),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.CenterVertically){
                            Image(
                                painter = painterResource(Res.drawable.delete),
                                contentDescription = "계정탈퇴",
                                modifier = Modifier.size(isHeight/10)
                            )
                            Spacer(modifier = Modifier.width(16.dp))

                            Column(modifier = Modifier.fillMaxSize(),
                                verticalArrangement = Arrangement.SpaceEvenly){
                                Text(text = "계정 탈퇴", fontSize = 30.sp, fontFamily = pretendardFontFamily, fontWeight= FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }

        // ✅ 하단 네비게이션 바
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(Color.White),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            toolbarUpside(onClick = listOf(
                { onNavigate(Screen.HOME) },
                { onNavigate(Screen.LABMAIN) },
                { onNavigate(Screen.OPTION) }

                ), isHeight, isWide, booleanArrayOf(true, true, true, false))
        }
    }
}

@Composable
fun AlertScreen(onNavigate: (Screen) -> Unit, onBack:() -> Unit) {
    var showContent by remember { mutableStateOf(false) }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isWide = maxWidth
        val isHeight = maxHeight

        Row(modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Start)
        {
            Button(
                onClick = {onBack()},
//                shape = RoundedCornerShape(topStart = 0.dp, topEnd = 16.dp, bottomStart = 0.dp, bottomEnd = 16.dp), // ✅ 한쪽 모서리를 둥글게
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color.White, // ✅ 꿀벌 노랑 (책갈피 느낌)
                    contentColor = Color.DarkGray // ✅ 딥 네이비 (글자 색상)
                ),
//            border = BorderStroke(2.dp, Color(0xFF1E3A5F)), // ✅ 테두리 추가
                elevation = null, // ✅ 그림자 제거 (책갈피 느낌 강조)
                modifier = Modifier
                    .width(isWide/7) // ✅ 책갈피처럼 좁고 긴 형태
                    .height(isHeight/15) // ✅ 길쭉한 책갈피 느낌
                    .padding(1.dp) // ✅ 살짝 띄우기
            ) {
                Image(
                    painter = painterResource(Res.drawable.back),
                    contentDescription = "알림",
                    modifier = Modifier.size(512.dp)
                )
            }


        }
    }
}

// UI 기능 부분
@Composable
fun toolbarTop(onClick: () -> Unit, h: Dp){

    val size = h/20
    Row(modifier = Modifier.fillMaxWidth().padding(end = 10.dp, top = 3.dp),
        horizontalArrangement = Arrangement.End)
    {

        Button(
            onClick = onClick,
//                shape = RoundedCornerShape(topStart = 0.dp, topEnd = 16.dp, bottomStart = 0.dp, bottomEnd = 16.dp), // ✅ 한쪽 모서리를 둥글게
            colors = ButtonDefaults.buttonColors(
                backgroundColor = Color.Transparent
            ),
            border = null, // ✅ 테두리 추가
            elevation = null, // ✅ 그림자 제거 (책갈피 느낌 강조)
            contentPadding = PaddingValues(5.dp),
            modifier = Modifier
                .width(size) // ✅ 책갈피처럼 좁고 긴 형태
                .height(size) // ✅ 길쭉한 책갈피 느낌
                .padding(1.dp) // ✅ 살짝 띄우기
        ) {
            Image(
                painter = painterResource(Res.drawable.bell),
                contentDescription = "알림",
                modifier = Modifier.fillMaxSize(),
                alignment = Alignment.Center
            )
        }


    }
}


@Composable
fun toolbarUpside(onClick: List<() -> Unit>, h: Dp, w: Dp, b: BooleanArray){
    CustomUI.ResponsiveButton(onClick[0],Res.drawable.home,Res.drawable.homedown, "홈아이콘", h/10, w/10, b[0])
    CustomUI.ResponsiveButton(onClick[1],Res.drawable.project,Res.drawable.projectdown, "내 프로젝트", h/ 10, w/ 10, b[1])
//    CustomUI.ResponsiveButton(onClick[2],Res.drawable.history,Res.drawable.historydown, "히스토리", h/10, w/10,b[2])
    CustomUI.ResponsiveButton(onClick[2],Res.drawable.option,Res.drawable.optiondown, "환경설정", h/10, w/10,b[3])
}

@Composable
fun TableCell(text: String, fontWeight: FontWeight = FontWeight.Normal) {
    Text(
        text = text,
        fontSize = 16.sp,
        fontWeight = fontWeight,
        modifier = Modifier.padding(8.dp)
    )
}



fun todayDate(): String {
    fun LocalDateTime.format() = toString().substringBefore('T')

    val now = Clock.System.now()
    val zone = TimeZone.currentSystemDefault()
    return now.toLocalDateTime(zone).format()
}


