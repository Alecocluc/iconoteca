package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.RampRight: ImageVector
    get() {
        if (_RampRight != null) {
            return _RampRight!!
        }
        _RampRight = ImageVector.Builder(
            name = "RampRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(448f, 840f)
                lineTo(448f, 573f)
                quadTo(415f, 618f, 363.5f, 661.5f)
                quadTo(312f, 705f, 248f, 739f)
                lineTo(206f, 697f)
                quadTo(268f, 660f, 313.5f, 624.5f)
                quadTo(359f, 589f, 389f, 551.5f)
                quadTo(419f, 514f, 433.5f, 472.5f)
                quadTo(448f, 431f, 448f, 380f)
                lineTo(448f, 234f)
                lineTo(358f, 324f)
                lineTo(316f, 282f)
                lineTo(478f, 120f)
                lineTo(640f, 282f)
                lineTo(598f, 324f)
                lineTo(508f, 234f)
                lineTo(508f, 840f)
                lineTo(448f, 840f)
                close()
            }
        }.build()
        return _RampRight!!
    }

@Suppress("ObjectPropertyName")
private var _RampRight: ImageVector? = null
