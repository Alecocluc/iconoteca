package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.HangoutVideoOff: ImageVector
    get() {
        if (_HangoutVideoOff != null) {
            return _HangoutVideoOff!!
        }
        _HangoutVideoOff = ImageVector.Builder(
            name = "HangoutVideoOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(843f, 932f)
                lineTo(702f, 791f)
                lineTo(92f, 791f)
                lineTo(92f, 177f)
                lineTo(174f, 177f)
                lineTo(185f, 188f)
                lineTo(185f, 274f)
                lineTo(38f, 127f)
                lineTo(81f, 84f)
                lineTo(886f, 889f)
                lineTo(843f, 932f)
                close()
                moveTo(888f, 809f)
                lineTo(724f, 645f)
                lineTo(724f, 324f)
                lineTo(568f, 448f)
                lineTo(568f, 321f)
                lineTo(400f, 321f)
                lineTo(243f, 164f)
                lineTo(888f, 164f)
                lineTo(888f, 809f)
                close()
                moveTo(257f, 631f)
                lineTo(543f, 631f)
                lineTo(257f, 345f)
                lineTo(257f, 631f)
                close()
            }
        }.build()
        return _HangoutVideoOff!!
    }

@Suppress("ObjectPropertyName")
private var _HangoutVideoOff: ImageVector? = null
