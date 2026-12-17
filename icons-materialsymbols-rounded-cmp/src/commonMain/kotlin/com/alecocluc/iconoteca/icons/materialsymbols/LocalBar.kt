package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.LocalBar: ImageVector
    get() {
        if (_LocalBar != null) {
            return _LocalBar!!
        }
        _LocalBar = ImageVector.Builder(
            name = "LocalBar",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 780f)
                lineTo(450f, 536f)
                lineTo(134f, 196f)
                quadTo(128f, 190f, 125f, 181.5f)
                quadTo(122f, 173f, 122f, 165f)
                quadTo(122f, 146f, 135f, 133f)
                quadTo(148f, 120f, 167f, 120f)
                lineTo(793f, 120f)
                quadTo(812f, 120f, 825f, 133f)
                quadTo(838f, 146f, 838f, 165f)
                quadTo(838f, 173f, 835f, 181.5f)
                quadTo(832f, 190f, 826f, 196f)
                lineTo(510f, 536f)
                lineTo(510f, 780f)
                lineTo(690f, 780f)
                quadTo(703f, 780f, 711.5f, 788.5f)
                quadTo(720f, 797f, 720f, 810f)
                quadTo(720f, 823f, 711.5f, 831.5f)
                quadTo(703f, 840f, 690f, 840f)
                lineTo(270f, 840f)
                quadTo(257f, 840f, 248.5f, 831.5f)
                quadTo(240f, 823f, 240f, 810f)
                quadTo(240f, 797f, 248.5f, 788.5f)
                quadTo(257f, 780f, 270f, 780f)
                lineTo(450f, 780f)
                close()
                moveTo(281f, 265f)
                lineTo(679f, 265f)
                lineTo(762f, 184f)
                lineTo(198f, 184f)
                lineTo(281f, 265f)
                close()
                moveTo(480f, 481f)
                lineTo(624f, 325f)
                lineTo(336f, 325f)
                lineTo(480f, 481f)
                close()
                moveTo(480f, 481f)
                close()
            }
        }.build()
        return _LocalBar!!
    }

@Suppress("ObjectPropertyName")
private var _LocalBar: ImageVector? = null
