package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TurnLeft: ImageVector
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
                moveTo(234f, 432f)
                lineTo(303f, 501f)
                quadTo(312f, 510f, 312f, 522f)
                quadTo(312f, 534f, 303f, 543f)
                quadTo(294f, 552f, 282f, 552f)
                quadTo(270f, 552f, 261f, 543f)
                lineTo(141f, 423f)
                quadTo(132f, 414f, 132f, 402f)
                quadTo(132f, 390f, 141f, 381f)
                lineTo(261f, 261f)
                quadTo(270f, 252f, 282f, 252f)
                quadTo(294f, 252f, 303f, 261f)
                quadTo(312f, 270f, 312f, 282f)
                quadTo(312f, 294f, 303f, 303f)
                lineTo(234f, 372f)
                lineTo(620f, 372f)
                quadTo(645f, 372f, 662.5f, 389.5f)
                quadTo(680f, 407f, 680f, 432f)
                lineTo(680f, 770f)
                quadTo(680f, 783f, 671.5f, 791.5f)
                quadTo(663f, 800f, 650f, 800f)
                quadTo(637f, 800f, 628.5f, 791.5f)
                quadTo(620f, 783f, 620f, 770f)
                lineTo(620f, 432f)
                lineTo(234f, 432f)
                close()
            }
        }.build()
        return _TurnLeft!!
    }

@Suppress("ObjectPropertyName")
private var _TurnLeft: ImageVector? = null
