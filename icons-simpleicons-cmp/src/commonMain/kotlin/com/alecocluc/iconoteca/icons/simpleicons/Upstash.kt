package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Upstash: ImageVector
    get() {
        if (_Upstash != null) {
            return _Upstash!!
        }
        _Upstash = ImageVector.Builder(
            name = "Upstash",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.8027f, 0f)
                curveTo(11.193f, 0f, 8.583f, 0.9952f, 6.5918f, 2.9863f)
                curveToRelative(-3.9823f, 3.9823f, -3.9823f, 10.4396f, 0f, 14.4219f)
                curveToRelative(1.9911f, 1.9911f, 5.2198f, 1.9911f, 7.211f, 0f)
                curveToRelative(1.991f, -1.9911f, 1.991f, -5.2198f, 0f, -7.211f)
                lineTo(12f, 12f)
                curveToRelative(0.9956f, 0.9956f, 0.9956f, 2.6098f, 0f, 3.6055f)
                curveToRelative(-0.9956f, 0.9955f, -2.6099f, 0.9955f, -3.6055f, 0f)
                curveToRelative(-2.9866f, -2.9868f, -2.9866f, -7.8297f, 0f, -10.8164f)
                curveToRelative(2.9868f, -2.9868f, 7.8297f, -2.9868f, 10.8164f, 0f)
                lineToRelative(1.8028f, -1.8028f)
                curveTo(19.0225f, 0.9952f, 16.4125f, 0f, 13.8027f, 0f)
                close()
                moveTo(12f, 12f)
                curveToRelative(-0.9956f, -0.9956f, -0.9956f, -2.6098f, 0f, -3.6055f)
                curveToRelative(0.9956f, -0.9955f, 2.6098f, -0.9955f, 3.6055f, 0f)
                curveToRelative(2.9867f, 2.9868f, 2.9867f, 7.8297f, 0f, 10.8164f)
                curveToRelative(-2.9867f, 2.9868f, -7.8297f, 2.9868f, -10.8164f, 0f)
                lineToRelative(-1.8028f, 1.8028f)
                curveToRelative(3.9823f, 3.9822f, 10.4396f, 3.9822f, 14.4219f, 0f)
                curveToRelative(3.9823f, -3.9824f, 3.9823f, -10.4396f, 0f, -14.4219f)
                curveToRelative(-0.9956f, -0.9956f, -2.3006f, -1.4922f, -3.6055f, -1.4922f)
                curveToRelative(-1.3048f, 0f, -2.6099f, 0.4966f, -3.6054f, 1.4922f)
                curveToRelative(-1.9912f, 1.9912f, -1.9912f, 5.2198f, 0f, 7.211f)
                close()
            }
        }.build()
        return _Upstash!!
    }

@Suppress("ObjectPropertyName")
private var _Upstash: ImageVector? = null
