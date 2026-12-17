package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.RemoveFromQueue: ImageVector
    get() {
        if (_RemoveFromQueue != null) {
            return _RemoveFromQueue!!
        }
        _RemoveFromQueue = ImageVector.Builder(
            name = "RemoveFromQueue",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(350f, 467f)
                lineTo(610f, 467f)
                quadTo(623f, 467f, 631.5f, 458.5f)
                quadTo(640f, 450f, 640f, 437f)
                quadTo(640f, 424f, 631.5f, 415.5f)
                quadTo(623f, 407f, 610f, 407f)
                lineTo(350f, 407f)
                quadTo(337f, 407f, 328.5f, 415.5f)
                quadTo(320f, 424f, 320f, 437f)
                quadTo(320f, 450f, 328.5f, 458.5f)
                quadTo(337f, 467f, 350f, 467f)
                close()
                moveTo(140f, 760f)
                quadTo(116f, 760f, 98f, 742f)
                quadTo(80f, 724f, 80f, 700f)
                lineTo(80f, 180f)
                quadTo(80f, 156f, 98f, 138f)
                quadTo(116f, 120f, 140f, 120f)
                lineTo(820f, 120f)
                quadTo(844f, 120f, 862f, 138f)
                quadTo(880f, 156f, 880f, 180f)
                lineTo(880f, 700f)
                quadTo(880f, 724f, 862f, 742f)
                quadTo(844f, 760f, 820f, 760f)
                lineTo(630f, 760f)
                lineTo(630f, 810f)
                quadTo(630f, 823f, 621.5f, 831.5f)
                quadTo(613f, 840f, 600f, 840f)
                lineTo(360f, 840f)
                quadTo(347f, 840f, 338.5f, 831.5f)
                quadTo(330f, 823f, 330f, 810f)
                lineTo(330f, 760f)
                lineTo(140f, 760f)
                close()
            }
        }.build()
        return _RemoveFromQueue!!
    }

@Suppress("ObjectPropertyName")
private var _RemoveFromQueue: ImageVector? = null
