package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Glucose: ImageVector
    get() {
        if (_Glucose != null) {
            return _Glucose!!
        }
        _Glucose = ImageVector.Builder(
            name = "Glucose",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(498f, 880f)
                lineTo(217f, 557f)
                lineTo(300f, 496f)
                lineTo(420f, 575f)
                lineTo(420f, 120f)
                lineTo(480f, 120f)
                lineTo(480f, 510f)
                lineTo(570f, 510f)
                lineTo(570f, 280f)
                lineTo(630f, 280f)
                lineTo(630f, 510f)
                lineTo(710f, 510f)
                lineTo(710f, 320f)
                lineTo(770f, 320f)
                lineTo(770f, 510f)
                lineTo(860f, 510f)
                lineTo(860f, 400f)
                lineTo(920f, 400f)
                lineTo(920f, 880f)
                lineTo(498f, 880f)
                close()
                moveTo(180f, 400f)
                quadTo(121f, 400f, 80.5f, 360f)
                quadTo(40f, 320f, 40f, 262f)
                quadTo(40f, 228f, 53.5f, 203f)
                quadTo(67f, 178f, 117f, 121f)
                lineTo(180f, 49f)
                lineTo(243f, 122f)
                quadTo(294f, 182f, 307f, 206f)
                quadTo(320f, 230f, 320f, 262f)
                quadTo(320f, 319f, 279f, 359.5f)
                quadTo(238f, 400f, 180f, 400f)
                close()
            }
        }.build()
        return _Glucose!!
    }

@Suppress("ObjectPropertyName")
private var _Glucose: ImageVector? = null
