package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HangoutVideoOff: ImageVector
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
                lineTo(152f, 791f)
                quadTo(128f, 791f, 110f, 773f)
                quadTo(92f, 755f, 92f, 731f)
                lineTo(92f, 237f)
                quadTo(92f, 213f, 110f, 195f)
                quadTo(128f, 177f, 152f, 177f)
                lineTo(174f, 177f)
                lineTo(185f, 188f)
                lineTo(185f, 274f)
                lineTo(38f, 127f)
                lineTo(81f, 84f)
                lineTo(886f, 889f)
                lineTo(843f, 932f)
                close()
                moveTo(865f, 786f)
                lineTo(724f, 645f)
                lineTo(724f, 324f)
                lineTo(568f, 448f)
                lineTo(568f, 321f)
                lineTo(400f, 321f)
                lineTo(243f, 164f)
                lineTo(828f, 164f)
                quadTo(852f, 164f, 870f, 182f)
                quadTo(888f, 200f, 888f, 224f)
                lineTo(888f, 731f)
                quadTo(888f, 751f, 882f, 765f)
                quadTo(876f, 779f, 865f, 786f)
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
