package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TurnLeft: ImageVector
    get() {
        if (_TurnLeft != null) {
            return _TurnLeft!!
        }
        _TurnLeft = ImageVector.Builder(
            name = "TurnLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(620f, 800f)
                lineTo(620f, 432f)
                lineTo(234f, 432f)
                lineTo(324f, 522f)
                lineTo(282f, 564f)
                lineTo(120f, 402f)
                lineTo(282f, 240f)
                lineTo(324f, 282f)
                lineTo(234f, 372f)
                lineTo(620f, 372f)
                quadTo(644.75f, 372f, 662.38f, 389.62f)
                quadTo(680f, 407.25f, 680f, 432f)
                lineTo(680f, 800f)
                lineTo(620f, 800f)
                close()
            }
        }.build()
        return _TurnLeft!!
    }

@Suppress("ObjectPropertyName")
private var _TurnLeft: ImageVector? = null
