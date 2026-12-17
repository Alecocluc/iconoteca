package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ToolsFlatHead: ImageVector
    get() {
        if (_ToolsFlatHead != null) {
            return _ToolsFlatHead!!
        }
        _ToolsFlatHead = ImageVector.Builder(
            name = "ToolsFlatHead",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(350f, 840f)
                quadTo(337f, 840f, 328.5f, 831.5f)
                quadTo(320f, 823f, 320f, 810f)
                quadTo(320f, 797f, 328.5f, 788.5f)
                quadTo(337f, 780f, 350f, 780f)
                lineTo(610f, 780f)
                quadTo(623f, 780f, 631.5f, 788.5f)
                quadTo(640f, 797f, 640f, 810f)
                quadTo(640f, 823f, 631.5f, 831.5f)
                quadTo(623f, 840f, 610f, 840f)
                lineTo(350f, 840f)
                close()
                moveTo(346f, 720f)
                quadTo(335f, 720f, 326.5f, 712.5f)
                quadTo(318f, 705f, 316f, 694f)
                lineTo(282f, 452f)
                quadTo(281f, 446f, 281f, 440.5f)
                quadTo(281f, 435f, 283f, 429f)
                lineTo(354f, 143f)
                quadTo(356f, 133f, 364f, 126.5f)
                quadTo(372f, 120f, 383f, 120f)
                lineTo(577f, 120f)
                quadTo(588f, 120f, 596f, 126.5f)
                quadTo(604f, 133f, 606f, 143f)
                lineTo(677f, 429f)
                quadTo(679f, 435f, 679f, 440.5f)
                quadTo(679f, 446f, 678f, 452f)
                lineTo(644f, 694f)
                quadTo(642f, 705f, 633.5f, 712.5f)
                quadTo(625f, 720f, 614f, 720f)
                lineTo(346f, 720f)
                close()
                moveTo(372f, 660f)
                lineTo(588f, 660f)
                lineTo(615f, 470f)
                lineTo(344f, 470f)
                lineTo(372f, 660f)
                close()
                moveTo(349f, 410f)
                lineTo(611f, 410f)
                lineTo(554f, 180f)
                lineTo(406f, 180f)
                lineTo(349f, 410f)
                close()
                moveTo(588f, 660f)
                lineTo(372f, 660f)
                lineTo(588f, 660f)
                close()
            }
        }.build()
        return _ToolsFlatHead!!
    }

@Suppress("ObjectPropertyName")
private var _ToolsFlatHead: ImageVector? = null
