package ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.drag
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.positionChange
import androidx.compose.ui.text.drawText

import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import bugtory.composeapp.generated.resources.Res
import bugtory.composeapp.generated.resources.case
import bugtory.composeapp.generated.resources.control
import bugtory.composeapp.generated.resources.creature
import bugtory.composeapp.generated.resources.home
import bugtory.composeapp.generated.resources.pretendard_semibold
import com.bugtory.white.Mode
import com.bugtory.white.ModeSelectionState
import com.bugtory.white.Screen
import com.bugtory.white.toggleSelection
import kotlinx.datetime.DatePeriod
import kotlinx.datetime.LocalDate
import kotlinx.datetime.daysUntil
import kotlinx.datetime.minus
import kotlinx.datetime.plus
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.Font
import org.jetbrains.compose.resources.painterResource
import kotlin.math.*



object CustomUI{

    val BackgroundGreen = Color(0xFFF1F8E9)   // 연한 배경 그린
    val BeeYellow = Color(0xFFE5E3D4)         // 꿀벌 노랑
    val ForestGreen = Color(0xFF56C596)       // 자연색 그린
    val AccentBlue = Color(0xFF6C9A8B)        // 강조용 블루
    val deepNavy = Color(0xFF1E3A5F)





    @Composable
    fun CustomText(text: String,mdpd: Int = 16, fontSize: Int = 16, textAlign: TextAlign = TextAlign.Center) {


        Text(
            text = text,                                     // ✅ [필수] 표시할 텍스트 문자열
            modifier = Modifier.padding(mdpd.dp),              // ⭕ [선택] 위치, 여백 등 조정 (레이아웃 제어 시 거의 필수 수준)
            fontSize = fontSize.sp,                                // ⭕ [선택] 텍스트 크기 지정 (기본값 있음)
            fontWeight = FontWeight.Bold,                    // ⭕ [선택] 텍스트 굵기 설정
            color = Color.Black,                             // ⭕ [선택] 텍스트 색상 설정
            textAlign = textAlign,                           // ⭕ [선택] 정렬 방식 (Column 등과 함께 사용 시 주로 설정)
            maxLines = 1,                                    // ⭕ [선택] 최대 줄 수 제한
            overflow = TextOverflow.Ellipsis,                // ⭕ [선택] 넘치는 텍스트 처리 방식 설정
            lineHeight = 24.sp,                              // ⭕ [선택] 줄 간격 설정 (가독성 향상)
            letterSpacing = 0.5.sp,                          // ⭕ [선택] 글자 간 간격 설정
//            fontStyle = FontStyle.Italic,                    // ⭕ [선택] 이탤릭 등 기울임 효과
//            textDecoration = TextDecoration.Underline,       // ⭕ [선택] 밑줄, 취소선 등
//            onTextLayout = { layoutResult -> },              // ⭕ [선택] 텍스트 레이아웃 결과 콜백
            softWrap = true,                                 // ⭕ [선택] 자동 줄바꿈 여부 (기본 true)
            fontFamily = FontFamily.Monospace                // ⭕ [선택] 폰트 종류 설정
        )

    }


    @Composable
    fun InsectLifeCycleSlider(
        currentStage: Int,
        onStageSelected: (Int) -> Unit,
        modifier: Modifier = Modifier
            .fillMaxWidth()
            .height(120.dp)
    ) {
        val stages = listOf("알", "애벌레", "번데기", "성충")

        // 스크롤 상태 기억
        val listState = rememberLazyListState()

        // 현재 선택된 항목으로 스크롤 애니메이션
        LaunchedEffect(currentStage) {
            listState.animateScrollToItem(currentStage)
        }

        Box(
            modifier = modifier,
            contentAlignment = Alignment.Center
        ) {
            LazyRow(
                state = listState,
                horizontalArrangement = Arrangement.spacedBy(24.dp),
                verticalAlignment = Alignment.CenterVertically,
                contentPadding = PaddingValues(horizontal = 32.dp)
            ) {
                itemsIndexed(stages) { index, stage ->
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .clickable { onStageSelected(index) }
                            .padding(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(if (index == currentStage) 24.dp else 16.dp)
                                .background(
                                    color = if (index == currentStage) Color(0xFF2196F3) else Color.Gray,
                                    shape = CircleShape
                                )
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = stage,
                            fontSize = 16.sp,
                            fontWeight = if (index == currentStage) FontWeight.Bold else FontWeight.Normal,
                            color = if (index == currentStage) Color(0xFF2196F3) else Color.DarkGray
                        )
                    }
                }
            }
        }
    }

    @Composable
    fun HorizontalDateGaugeSelector(
        startDate: LocalDate,
        endDate: LocalDate,
        selectedDate: LocalDate,
        onDateSelected: (LocalDate) -> Unit
    ) {
        val dates = remember(startDate, endDate) {
            generateSequence(startDate) { date ->
                val next = date.plus(DatePeriod(days = 1))
                if (next > endDate) null else next
            }.toList()
        }

        val totalDays = startDate.daysUntil(endDate).coerceAtLeast(1)
        val selectedDays = startDate.daysUntil(selectedDate).coerceAtLeast(0)
        val progressPercent = selectedDays.toFloat() / totalDays

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // 게이지 바
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(Color.LightGray)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .fillMaxWidth(progressPercent)
                        .background(Color(0xFF2196F3))
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 날짜 슬라이드 선택기
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(dates) { date ->
                    val isSelected = date == selectedDate
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(if (isSelected) Color(0xFF2196F3) else Color.LightGray)
                            .clickable { onDateSelected(date) }
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = date.toString(),
                            color = if (isSelected) Color.White else Color.Black,
                            fontSize = 14.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 중앙 날짜 표시
            Text(
                text = "선택된 날짜: $selectedDate",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
        }
    }

    @Composable
    fun SwipeableDateSelector(
        selectedDate: LocalDate,
        startDate: LocalDate,
        endDate: LocalDate,
        onDateChange: (LocalDate) -> Unit
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
                .background(Color.Transparent) // 💡 이벤트 전달 보장
                .pointerInput(selectedDate) {
                    var totalDrag = 0f
                    detectHorizontalDragGestures(
                        onHorizontalDrag = { _, dragAmount ->
                            totalDrag += dragAmount
                        },
                        onDragEnd = {
                            when {
                                totalDrag < -30f -> {
                                    val next = selectedDate.plus(DatePeriod(days = 1))
                                    if (next <= endDate) {
                                        println("➡️ 날짜 증가: $next")
                                        onDateChange(next)
                                    }
                                }
                                totalDrag > 30f -> {
                                    val prev = selectedDate.minus(DatePeriod(days = 1))
                                    if (prev >= startDate) {
                                        println("⬅️ 날짜 감소: $prev")
                                        onDateChange(prev)
                                    }
                                }
                            }
                            totalDrag = 0f
                        }
                    )
                },
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = selectedDate.toString(),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        }
    }


    @Composable
    fun HorizontalDateSelector(
        startDate: LocalDate,
        endDate: LocalDate,
        selectedDate: LocalDate,
        onDateSelected: (LocalDate) -> Unit
    ) {
        val dates = remember(startDate, endDate) {
            generateSequence(startDate) { date ->
                val next = date.plus(DatePeriod(days = 1))
                if (next > endDate) null else next
            }.toList()
        }

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(dates) { date ->
                val isSelected = date == selectedDate
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (isSelected) Color(0xFF2196F3) else Color.LightGray)
                        .clickable { onDateSelected(date) }
                        .padding(horizontal = 12.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = date.toString(),
                        color = if (isSelected) Color.White else Color.Black,
                        fontSize = 14.sp
                    )
                }
            }
        }
    }






    @Composable
    fun bookmarkButton(onClick: () -> Unit, text: String, w: Dp, h: Dp){
        Button(
            onClick = onClick,
//                shape = RoundedCornerShape(topStart = 0.dp, topEnd = 16.dp, bottomStart = 0.dp, bottomEnd = 16.dp), // ✅ 한쪽 모서리를 둥글게
            colors = ButtonDefaults.buttonColors(
                backgroundColor = Color.White, // ✅ 꿀벌 노랑 (책갈피 느낌)
                contentColor = Color.DarkGray // ✅ 딥 네이비 (글자 색상)
            ),
//            border = BorderStroke(2.dp, Color(0xFF1E3A5F)), // ✅ 테두리 추가
            elevation = null, // ✅ 그림자 제거 (책갈피 느낌 강조)
            modifier = Modifier
                .width(w/4) // ✅ 책갈피처럼 좁고 긴 형태
                .height(40.dp) // ✅ 길쭉한 책갈피 느낌
                .padding(1.dp) // ✅ 살짝 띄우기
        ) {
            Text(text, fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
    }

    @Composable
    fun ToggleButtonGroupWithState(
        option: String,
        h: Dp,
        mode: Mode,
        selectionMap: MutableMap<Mode, ModeSelectionState>
    ) {
        val isSelected = selectionMap[mode]?.selected?.contains(option) == true

        val pretendardFontFamily = FontFamily(
            Font(Res.font.pretendard_semibold, weight = FontWeight.SemiBold)
        )

        Button(
            onClick = { toggleSelection(selectionMap, mode, option) },
            colors = ButtonDefaults.buttonColors(
                backgroundColor = if (isSelected) Color(0xFF2196F3) else Color.White,
                contentColor = Color.Black
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp)
                .height(h / 6)
        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Image(
                    painter = when (mode) {
                        Mode.CREATURE -> painterResource(Res.drawable.creature)
                        Mode.CONTROL -> painterResource(Res.drawable.control)
                        Mode.CASE1, Mode.CASE2 -> painterResource(Res.drawable.case)
                    },
                    contentDescription = option,
                    modifier = Modifier.size(h / 10)
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(
                        text = option,
                        fontSize = 20.sp,
                        fontFamily = pretendardFontFamily,
                        fontWeight = FontWeight.Bold
                    )
                    if (!isSelected) {
                        Text(
                            text = "사용여부",
                            fontSize = 14.sp,
                            fontFamily = pretendardFontFamily,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }
    }


    @Composable
    fun ToggleButtonGroup(
        option: String,
        h: Dp,
        selectedOptions: SnapshotStateList<String>,
        clickmode: Int, // 0: 단일 선택, 1: 복수 선택
        mode: Int
    ) {
        val isSelected = selectedOptions.contains(option)
        val isSelectionFull = when (clickmode) {
            0 -> selectedOptions.isNotEmpty() && !isSelected // 하나만 허용
            1 -> selectedOptions.size >= 2 && !isSelected // 두 개까지 허용
            else -> false
        }

        val pretendardFontFamily = FontFamily(
            Font(Res.font.pretendard_semibold, weight = FontWeight.SemiBold)
        )

        Button(
            onClick = {
                if (isSelected) {
                    selectedOptions.remove(option) // 선택 해제
                } else {
                    when (clickmode) {
                        0 -> {
                            selectedOptions.clear()
                            selectedOptions.add(option)
                        }
                        1 -> {
                            if (selectedOptions.size < 2) {
                                selectedOptions.add(option)
                            }
                        }
                    }
                }
            },
            enabled = !isSelectionFull || isSelected, // 제한 수 초과 시 비활성화
            colors = ButtonDefaults.buttonColors(
                backgroundColor = if (isSelected) AccentBlue else Color.White,
                contentColor = Color.Black
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp)
                .height(h / 6)
        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Image(
                    painter =
                        if (mode == 0) painterResource(Res.drawable.creature)
                        else if (mode == 1) painterResource(Res.drawable.control)
                        else painterResource(Res.drawable.case),
                    contentDescription = option,
                    modifier = Modifier.size(h / 10)
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(
                        text = option,
                        fontSize = 20.sp,
                        fontFamily = pretendardFontFamily,
                        fontWeight = FontWeight.Bold
                    )
                    if (!isSelected) {
                        Text(
                            text = "사용여부",
                            fontSize = 14.sp,
                            fontFamily = pretendardFontFamily,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }
    }




    @Composable
    fun ExamplePopupDialog(
        showDialog: Boolean,
        onDismiss: () -> Unit,
        onConfirm: () -> Unit
    ) {
        if (showDialog) {
            AlertDialog(
                onDismissRequest = { onDismiss() },
                title = { Text("제목") },
                text = { Text("이 작업을 정말로 수행하시겠습니까?") },
                confirmButton = {
                    Button(onClick = { onConfirm() }) {
                        Text("확인")
                    }
                },
                dismissButton = {
                    Button(onClick = { onDismiss() }) {
                        Text("취소")
                    }
                }
            )
        }
    }



    @Composable
    fun ResponsiveButton(onClick: () -> Unit, uppainterRes: DrawableResource,
                         downpainterRes: DrawableResource, label: String, h: Dp = 50.dp,
                         w: Dp = 50.dp, ishere: Boolean? = true, color: Color = Color.White,
                         ele: Boolean = true, iconsize: Dp = 36.dp) {
        val pretendardFontFamily = FontFamily(
            Font(Res.font.pretendard_semibold, weight = FontWeight.SemiBold) // ✅ 공통 플랫폼에서 동작!
        )

        Button(
            onClick = onClick,
            colors = ButtonDefaults.buttonColors(backgroundColor = color, contentColor = Color.Gray),
            elevation = if (ele) null else ButtonDefaults.elevation(),
            modifier = Modifier
                .widthIn(w)
                .height(h)
        ) {

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                if (ishere != null){
                    Image(
                        painter = if (ishere) painterResource(uppainterRes) else painterResource(downpainterRes),
                        contentDescription = label,
                        modifier = Modifier.size(iconsize)
                    )
                }
                Text(
                    label,
                    fontFamily = pretendardFontFamily,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }


    // 클릭 가능한 버튼 컴포넌트
    @Composable
    fun CustomButton(text: String, onClick: () -> Unit) {
        Button(onClick = onClick, modifier = Modifier.padding(8.dp)) {
            Text(text)
        }
    }

    // 사용자 입력을 받는 텍스트 필드 컴포넌트
    @Composable
    fun CustomTextField(value: String, onValueChange: (String) -> Unit) {
        TextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth().padding(8.dp)
        )
    }

    // 체크박스 컴포넌트 - Boolean 값 기반 선택 UI
    @Composable
    fun CustomCheckbox(checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
            modifier = Modifier.padding(8.dp)
        )
    }

    // 이미지 표시용 컴포넌트
//    @Composable
//    fun CustomImage(resourceId: String, contentDescription: String?) {
//        // painterResource는 Android/Desktop에서만 기본적으로 작동함
//        // iOS: Compose-Resources 또는 KMP-NativeInterop을 통해 별도 처리 필요
//        // Web: Compose Web은 아직 이미지 리소스 로딩 4기능이 제한됨 (HTML interop 필요)
//        val painter = painterResource(resourceId)
//        Image(
//            painter = painter,
//            contentDescription = contentDescription,
//            modifier = Modifier.size(120.dp),
//            contentScale = ContentScale.Crop
//        )
//    }

    // Row: 수평 배치 레이아웃
    @Composable
    fun CustomRow(content: @Composable RowScope.() -> Unit) {
        Row(modifier = Modifier.fillMaxWidth().padding(8.dp), content = content)
    }

    // Column: 수직 배치 레이아웃
    @Composable
    fun CustomColumn(content: @Composable ColumnScope.() -> Unit) {
        Column(modifier = Modifier.fillMaxSize().padding(8.dp), content = content)
    }

    // Box: 겹쳐서 배치하거나 가운데 정렬할 때 사용
    @Composable
    fun CustomBox(content: @Composable BoxScope.() -> Unit) {
        Box(
            modifier = Modifier.fillMaxSize().padding(8.dp),
            contentAlignment = Alignment.Center,
            content = content
        )
    }

    // 슬라이더: 값 조정 UI 컴포넌트
    @Composable
    fun CustomSlider(value: Float, onValueChange: (Float) -> Unit) {
        Slider(value = value, onValueChange = onValueChange, modifier = Modifier.padding(8.dp))
    }

    // 다이얼로그: 팝업형 사용자 인터랙션
    @Composable
    fun CustomDialog(show: Boolean, onDismiss: () -> Unit, content: @Composable () -> Unit) {
        if (show) {
            AlertDialog(
                onDismissRequest = onDismiss,
                title = { Text("Dialog") },
                text = content,
                confirmButton = {
                    Button(onClick = onDismiss) {
                        Text("OK")
                    }
                }
            )
        }
    }

    // 카드 UI: 배경과 그림자 효과 포함된 컨테이너
    @Composable
    fun CustomCard(content: @Composable ColumnScope.() -> Unit) {
        Card(
            modifier = Modifier.fillMaxWidth().padding(8.dp),
            elevation = 4.dp
        ) {
            Column(modifier = Modifier.padding(8.dp), content = content)
        }
    }

}

// 텍스트를 표시하는 기본 컴포넌트

/*
[iOS에서의 확장 방안]
- 현재 JetBrains Compose Multiplatform은 iOS 지원이 beta 상태이므로 일부 기능은 expect/actual로 분리 필요
- 리소스 이미지 사용: `NSBundle.mainBundle().pathForResource` 등 네이티브 API interop 필요
- ViewController에서 ComposeView 사용하여 iOS UI에 포함 가능

[Web에서의 확장 방안]
- Compose Web은 HTML 기반 UI를 Kotlin DSL로 구성하며 일부 컴포넌트 제한 있음
- 이미지 로딩, 파일 리소스 등은 JS interop 또는 웹 경로 기반 처리 필요
- 기존 Composable 구조는 재사용 가능하나 일부 Modifier나 API는 차이 존재
*/
