package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.AlarmAdd: ImageVector
    get() {
        if (_AlarmAdd != null) {
            return _AlarmAdd!!
        }
        _AlarmAdd = ImageVector.Builder(
            name = "AlarmAdd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(449f, 676f)
                lineTo(509f, 676f)
                lineTo(509f, 549f)
                lineTo(635f, 549f)
                lineTo(635f, 488f)
                lineTo(509f, 488f)
                lineTo(509f, 362f)
                lineTo(449f, 362f)
                lineTo(449f, 488f)
                lineTo(323f, 488f)
                lineTo(323f, 549f)
                lineTo(449f, 549f)
                lineTo(449f, 676f)
                close()
                moveTo(339.5f, 850f)
                quadTo(274f, 822f, 225.5f, 773.5f)
                quadTo(177f, 725f, 148.5f, 659.5f)
                quadTo(120f, 594f, 120f, 519.27f)
                quadTo(120f, 444.53f, 148.5f, 379.27f)
                quadTo(177f, 314f, 225.5f, 265f)
                quadTo(274f, 216f, 339.5f, 188f)
                quadTo(405f, 160f, 479f, 160f)
                quadTo(553f, 160f, 618.5f, 188f)
                quadTo(684f, 216f, 733f, 265f)
                quadTo(782f, 314f, 810f, 379.27f)
                quadTo(838f, 444.53f, 838f, 519.27f)
                quadTo(838f, 594f, 810f, 659.5f)
                quadTo(782f, 725f, 733f, 773.5f)
                quadTo(684f, 822f, 618.5f, 850f)
                quadTo(553f, 878f, 479f, 878f)
                quadTo(405f, 878f, 339.5f, 850f)
                close()
                moveTo(479f, 521f)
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
                moveTo(479.04f, 818f)
                quadTo(604f, 818f, 691f, 730.96f)
                quadTo(778f, 643.91f, 778f, 518.96f)
                quadTo(778f, 394f, 690.96f, 307f)
                quadTo(603.91f, 220f, 478.96f, 220f)
                quadTo(354f, 220f, 267f, 307.04f)
                quadTo(180f, 394.09f, 180f, 519.04f)
                quadTo(180f, 644f, 267.04f, 731f)
                quadTo(354.09f, 818f, 479.04f, 818f)
                close()
            }
        }.build()
        return _AlarmAdd!!
    }

@Suppress("ObjectPropertyName")
private var _AlarmAdd: ImageVector? = null
