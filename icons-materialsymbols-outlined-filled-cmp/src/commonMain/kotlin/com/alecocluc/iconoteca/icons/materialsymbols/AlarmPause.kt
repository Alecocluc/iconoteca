package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AlarmPause: ImageVector
    get() {
        if (_AlarmPause != null) {
            return _AlarmPause!!
        }
        _AlarmPause = ImageVector.Builder(
            name = "AlarmPause",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(339.5f, 850f)
                quadTo(274f, 822f, 225.5f, 773f)
                quadTo(177f, 724f, 148.5f, 659f)
                quadTo(120f, 594f, 120f, 519f)
                quadTo(120f, 445f, 148.5f, 379.5f)
                quadTo(177f, 314f, 225.5f, 265f)
                quadTo(274f, 216f, 339.5f, 188f)
                quadTo(405f, 160f, 479f, 160f)
                quadTo(553f, 160f, 618.5f, 188f)
                quadTo(684f, 216f, 733f, 265f)
                quadTo(782f, 314f, 810f, 379.5f)
                quadTo(838f, 445f, 838f, 519f)
                quadTo(838f, 594f, 810f, 659f)
                quadTo(782f, 724f, 733f, 773f)
                quadTo(684f, 822f, 618.5f, 850f)
                quadTo(553f, 878f, 479f, 878f)
                quadTo(405f, 878f, 339.5f, 850f)
                close()
                moveTo(214f, 93f)
                lineTo(256f, 135f)
                lineTo(92f, 293f)
                lineTo(50f, 251f)
                lineTo(214f, 93f)
                close()
                moveTo(744f, 93f)
                lineTo(908f, 251f)
                lineTo(866f, 293f)
                lineTo(702f, 135f)
                lineTo(744f, 93f)
                close()
                moveTo(369f, 679f)
                lineTo(429f, 679f)
                lineTo(429f, 359f)
                lineTo(369f, 359f)
                lineTo(369f, 679f)
                close()
                moveTo(529f, 679f)
                lineTo(589f, 679f)
                lineTo(589f, 359f)
                lineTo(529f, 359f)
                lineTo(529f, 679f)
                close()
            }
        }.build()
        return _AlarmPause!!
    }

@Suppress("ObjectPropertyName")
private var _AlarmPause: ImageVector? = null
