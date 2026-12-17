package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.RemoveFromQueue: ImageVector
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
                quadTo(622.75f, 467f, 631.38f, 458.32f)
                quadTo(640f, 449.65f, 640f, 436.82f)
                quadTo(640f, 424f, 631.38f, 415.5f)
                quadTo(622.75f, 407f, 610f, 407f)
                lineTo(350f, 407f)
                quadTo(337.25f, 407f, 328.63f, 415.68f)
                quadTo(320f, 424.35f, 320f, 437.18f)
                quadTo(320f, 450f, 328.63f, 458.5f)
                quadTo(337.25f, 467f, 350f, 467f)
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
                quadTo(630f, 822.75f, 621.38f, 831.37f)
                quadTo(612.75f, 840f, 600f, 840f)
                lineTo(360f, 840f)
                quadTo(347.25f, 840f, 338.63f, 831.37f)
                quadTo(330f, 822.75f, 330f, 810f)
                lineTo(330f, 760f)
                lineTo(140f, 760f)
                close()
                moveTo(140f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 700f)
                close()
                moveTo(140f, 700f)
                lineTo(140f, 180f)
                lineTo(140f, 700f)
                close()
            }
        }.build()
        return _RemoveFromQueue!!
    }

@Suppress("ObjectPropertyName")
private var _RemoveFromQueue: ImageVector? = null
