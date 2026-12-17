package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Light: ImageVector
    get() {
        if (_Light != null) {
            return _Light!!
        }
        _Light = ImageVector.Builder(
            name = "Light",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(373.5f, 796.5f)
                quadTo(330f, 753f, 330f, 690f)
                lineTo(180f, 690f)
                quadTo(156f, 690f, 138f, 672f)
                quadTo(120f, 654f, 120f, 630f)
                quadTo(120f, 478f, 213.5f, 372f)
                quadTo(307f, 266f, 450f, 255f)
                lineTo(450f, 150f)
                quadTo(450f, 137f, 458.5f, 128.5f)
                quadTo(467f, 120f, 480f, 120f)
                quadTo(493f, 120f, 501.5f, 128.5f)
                quadTo(510f, 137f, 510f, 150f)
                lineTo(510f, 255f)
                quadTo(653f, 266f, 746.5f, 372f)
                quadTo(840f, 478f, 840f, 630f)
                quadTo(840f, 654f, 822f, 672f)
                quadTo(804f, 690f, 780f, 690f)
                lineTo(630f, 690f)
                quadTo(630f, 753f, 586.5f, 796.5f)
                quadTo(543f, 840f, 480f, 840f)
                quadTo(417f, 840f, 373.5f, 796.5f)
                close()
                moveTo(180f, 630f)
                lineTo(780f, 630f)
                quadTo(780f, 498f, 692.5f, 406.5f)
                quadTo(605f, 315f, 480f, 315f)
                quadTo(355f, 315f, 267.5f, 406.5f)
                quadTo(180f, 498f, 180f, 630f)
                close()
                moveTo(544f, 754f)
                quadTo(570f, 728f, 570f, 690f)
                lineTo(390f, 690f)
                quadTo(390f, 728f, 416f, 754f)
                quadTo(442f, 780f, 480f, 780f)
                quadTo(518f, 780f, 544f, 754f)
                close()
                moveTo(480f, 690f)
                close()
            }
        }.build()
        return _Light!!
    }

@Suppress("ObjectPropertyName")
private var _Light: ImageVector? = null
