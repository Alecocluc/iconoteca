package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FrameExclamation: ImageVector
    get() {
        if (_FrameExclamation != null) {
            return _FrameExclamation!!
        }
        _FrameExclamation = ImageVector.Builder(
            name = "FrameExclamation",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 580f)
                lineTo(450f, 200f)
                lineTo(510f, 200f)
                lineTo(510f, 580f)
                lineTo(450f, 580f)
                close()
                moveTo(450f, 760f)
                lineTo(450f, 700f)
                lineTo(510f, 700f)
                lineTo(510f, 760f)
                lineTo(450f, 760f)
                close()
                moveTo(223f, 920f)
                lineTo(100f, 920f)
                quadTo(76f, 920f, 58f, 902f)
                quadTo(40f, 884f, 40f, 860f)
                lineTo(40f, 737f)
                lineTo(100f, 737f)
                lineTo(100f, 860f)
                lineTo(223f, 860f)
                lineTo(223f, 920f)
                close()
                moveTo(737f, 920f)
                lineTo(737f, 860f)
                lineTo(860f, 860f)
                lineTo(860f, 737f)
                lineTo(920f, 737f)
                lineTo(920f, 860f)
                quadTo(920f, 884f, 902f, 902f)
                quadTo(884f, 920f, 860f, 920f)
                lineTo(737f, 920f)
                close()
                moveTo(40f, 223f)
                lineTo(40f, 100f)
                quadTo(40f, 76f, 58f, 58f)
                quadTo(76f, 40f, 100f, 40f)
                lineTo(223f, 40f)
                lineTo(223f, 100f)
                lineTo(100f, 100f)
                lineTo(100f, 223f)
                lineTo(40f, 223f)
                close()
                moveTo(860f, 223f)
                lineTo(860f, 100f)
                lineTo(737f, 100f)
                lineTo(737f, 40f)
                lineTo(860f, 40f)
                quadTo(884f, 40f, 902f, 58f)
                quadTo(920f, 76f, 920f, 100f)
                lineTo(920f, 223f)
                lineTo(860f, 223f)
                close()
            }
        }.build()
        return _FrameExclamation!!
    }

@Suppress("ObjectPropertyName")
private var _FrameExclamation: ImageVector? = null
