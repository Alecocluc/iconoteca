package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SelectWindowOff: ImageVector
    get() {
        if (_SelectWindowOff != null) {
            return _SelectWindowOff!!
        }
        _SelectWindowOff = ImageVector.Builder(
            name = "SelectWindowOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(812f, 897f)
                lineTo(407f, 493f)
                lineTo(140f, 493f)
                lineTo(140f, 820f)
                lineTo(646f, 820f)
                lineTo(646f, 646f)
                lineTo(706f, 706f)
                lineTo(706f, 820f)
                quadTo(706f, 844.75f, 688.38f, 862.37f)
                quadTo(670.75f, 880f, 646f, 880f)
                lineTo(140f, 880f)
                quadTo(115.25f, 880f, 97.63f, 862.37f)
                quadTo(80f, 844.75f, 80f, 820f)
                lineTo(80f, 433f)
                quadTo(80f, 408.25f, 97.63f, 390.62f)
                quadTo(115.25f, 373f, 140f, 373f)
                lineTo(255f, 373f)
                lineTo(255f, 341f)
                lineTo(47f, 133f)
                quadTo(38f, 123.93f, 38f, 111.47f)
                quadTo(38f, 99f, 47.05f, 90f)
                quadTo(56.11f, 81f, 68.55f, 81f)
                quadTo(81f, 81f, 90f, 90f)
                lineTo(855f, 855f)
                quadTo(864f, 864f, 864f, 876f)
                quadTo(864f, 888f, 854.95f, 897f)
                quadTo(845.89f, 906f, 833.45f, 906f)
                quadTo(821f, 906f, 812f, 897f)
                close()
                moveTo(880f, 140f)
                lineTo(880f, 527f)
                quadTo(880f, 551.75f, 862.38f, 569.37f)
                quadTo(844.75f, 587f, 820f, 587f)
                lineTo(698f, 587f)
                quadTo(685.56f, 587f, 674.28f, 582f)
                quadTo(663f, 577f, 655f, 569f)
                lineTo(510f, 424f)
                quadTo(503f, 417f, 502f, 408.5f)
                quadTo(501f, 400f, 504f, 392f)
                quadTo(507f, 384f, 513.75f, 378.5f)
                quadTo(520.5f, 373f, 531f, 373f)
                lineTo(632f, 373f)
                quadTo(664f, 373f, 685f, 394f)
                quadTo(706f, 415f, 706f, 447f)
                lineTo(706f, 527f)
                lineTo(820f, 527f)
                lineTo(820f, 200f)
                lineTo(311f, 200f)
                quadTo(298.56f, 200f, 287.28f, 195f)
                quadTo(276f, 190f, 267.93f, 181.93f)
                lineTo(217.33f, 131.33f)
                quadTo(210f, 124f, 209f, 115.5f)
                quadTo(208f, 107f, 211f, 99f)
                quadTo(214f, 91f, 220.75f, 85.5f)
                quadTo(227.5f, 80f, 238f, 80f)
                lineTo(820f, 80f)
                quadTo(844.75f, 80f, 862.38f, 97.62f)
                quadTo(880f, 115.25f, 880f, 140f)
                close()
            }
        }.build()
        return _SelectWindowOff!!
    }

@Suppress("ObjectPropertyName")
private var _SelectWindowOff: ImageVector? = null
