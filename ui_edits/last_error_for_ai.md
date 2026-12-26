# ЗАДАЧА НА ПОЧИНКУ ОШИБКИ (ОТПРАВЬ В DEEPSEEK / GEMINI / CHATGPT)

Проект: **chezokfi** (`CHEZ0K/chezokfi-ui`, ветка `main`).
Причина: **Ошибка применения или компиляции UI-патча**.
Верни **ТОЛЬКО один валидный блок ````json`** с минимальным исправлением `search` -> `replace`, чтобы проект чисто скомпилировался.

Правила ответа:
1. ТОЛЬКО один блок ````json` — БЕЗ приветствий и лишнего текста.
2. Формат:
```json
{"summary": "Краткое описание фикса", "patches": [{"file": "путь/к/файлу.kt", "search": "ТОЧНЫЕ строки ИЗ кода ниже (5–8 строк контекста)", "replace": "исправленный валидный Kotlin-код"}]}
```
3. `search` обязан дословно и уникально встречаться в файле ниже.
4. Не ломай соседний код и воспроизведение. Не дублируй параметры в `copy(...)` и вызовах Composable.
5. Разрешены только файлы `app/src/`, `ui/src/`, `krespot-*/src/`.

## Ошибки компилятора / GitHub Actions
```
e: file:///home/runner/work/chezokfi-ui/chezokfi-ui/ui/src/main/java/com/quackify/compose/player/CoolLyricsStage.kt:106:13 Argument already passed for this parameter.
FAILURE: Build failed with an exception.
* What went wrong:
```

## Пропущенные / конфликтующие патчи
- #10 (ui/src/main/java/com/quackify/compose/shell/ShellChrome.kt): overlapped with an earlier patch in same file
- #18 (ui/src/main/java/com/quackify/compose/player/EncoreNowPlayingScreen.kt): search snippet not found (orig_count=0)

## Свежий код вокруг ошибок (из текущего состояния репозитория)
### Импорты `ui/src/main/java/com/quackify/compose/player/CoolLyricsStage.kt`
```kotlin
package com.quackify.compose.player
import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.content.pm.ActivityInfo
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.ContentTransform
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.layout
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.quackify.compose.theme.EncoreAnimation
import com.quackify.compose.theme.EncoreTheme
import kotlin.math.roundToInt
import com.quackify.backend.core.util.runSuspendCatching
```

Файл: `ui/src/main/java/com/quackify/compose/player/CoolLyricsStage.kt` (строки 84–128)
```kotlin
        if (activity != null) {
            runSuspendCatching {
                activity.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE
            }
        }
        onDispose {
            if (activity != null && previous != null) {
                runSuspendCatching { activity.requestedOrientation = previous }
            }
        }
    }
    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val density = LocalDensity.current
        val edgePx = with(density) { 8.dp.toPx() }
        val availablePx = (constraints.maxWidth - edgePx * 2).coerceAtLeast(1f)
        val reserveTranslation = remember(lyrics) { lyrics.any { it.translation.isNotBlank() } }
        val textMeasurer = rememberTextMeasurer()
        val wordGapPx = with(density) { 13.dp.toPx() }
        val wordStyle = EncoreTheme.typography.titleLarge.copy(
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold,
            lineHeight = 40.sp,
            fontWeight = FontWeight.Bold,
        )
        // The stage keeps its shoulders: the line just sung above and the
        // line waiting below the lit one, both quiet, so the reader always
        // sees where the song came from and where it goes. The whole stack
        // climbs one step whenever the active line hands over — every slot's
        // newcomer rises in from below while its predecessor rises out
        // above, the same belt turning under every row.
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            CoolNeighbourLine(
                index = activeIndex - 1,
                lyrics = lyrics,
                ink = ink,
                inkAlpha = 0.34f,
            )
            Spacer(modifier = Modifier.height(16.dp))
            AnimatedContent(
                targetState = activeIndex,
                transitionSpec = {
```
