package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.EarbudLeft: ImageVector
    get() {
        if (_EarbudLeft != null) {
            return _EarbudLeft!!
        }
        _EarbudLeft = ImageVector.Builder(
            name = "EarbudLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(243f, 880f)
                lineTo(243f, 469f)
                lineTo(120f, 469f)
                lineTo(120f, 160f)
                lineTo(474f, 160f)
                lineTo(474f, 880f)
                lineTo(243f, 880f)
                close()
                moveTo(574f, 551f)
                lineTo(574f, 80f)
                lineTo(604f, 80f)
                quadTo(702.33f, 80f, 771.17f, 148.56f)
                quadTo(840f, 217.12f, 840f, 315.06f)
                quadTo(840f, 413f, 771.17f, 482f)
                quadTo(702.33f, 551f, 604f, 551f)
                lineTo(574f, 551f)
                close()
            }
        }.build()
        return _EarbudLeft!!
    }

@Suppress("ObjectPropertyName")
private var _EarbudLeft: ImageVector? = null
