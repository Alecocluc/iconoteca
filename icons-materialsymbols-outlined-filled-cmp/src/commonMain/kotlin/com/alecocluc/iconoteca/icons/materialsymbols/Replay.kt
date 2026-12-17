package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Replay: ImageVector
    get() {
        if (_Replay != null) {
            return _Replay!!
        }
        _Replay = ImageVector.Builder(
            name = "Replay",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(339.5f, 852f)
                quadTo(274f, 824f, 225f, 775f)
                quadTo(176f, 726f, 148f, 660.5f)
                quadTo(120f, 595f, 120f, 520f)
                lineTo(180f, 520f)
                quadTo(180f, 645f, 267.5f, 732.5f)
                quadTo(355f, 820f, 480f, 820f)
                quadTo(605f, 820f, 692.5f, 732.5f)
                quadTo(780f, 645f, 780f, 520f)
                quadTo(780f, 395f, 695f, 307.5f)
                quadTo(610f, 220f, 485f, 220f)
                lineTo(462f, 220f)
                lineTo(535f, 293f)
                lineTo(494f, 335f)
                lineTo(347f, 188f)
                lineTo(494f, 41f)
                lineTo(535f, 82f)
                lineTo(457f, 160f)
                lineTo(480f, 160f)
                quadTo(555f, 160f, 620.5f, 188f)
                quadTo(686f, 216f, 735f, 265f)
                quadTo(784f, 314f, 812f, 379.5f)
                quadTo(840f, 445f, 840f, 520f)
                quadTo(840f, 595f, 812f, 660.5f)
                quadTo(784f, 726f, 735f, 775f)
                quadTo(686f, 824f, 620.5f, 852f)
                quadTo(555f, 880f, 480f, 880f)
                quadTo(405f, 880f, 339.5f, 852f)
                close()
            }
        }.build()
        return _Replay!!
    }

@Suppress("ObjectPropertyName")
private var _Replay: ImageVector? = null
