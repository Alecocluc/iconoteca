package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.ClockFour: ImageVector
    get() {
        if (_ClockFour != null) {
            return _ClockFour!!
        }
        _ClockFour = ImageVector.Builder(
            name = "ClockFour",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(464f, 256f)
                arcToRelative(208f, 208f, 0f, true, true, -416f, 0f)
                arcToRelative(208f, 208f, 0f, true, true, 416f, 0f)
                close()
                moveTo(0f, 256f)
                arcToRelative(256f, 256f, 0f, true, false, 512f, 0f)
                arcToRelative(256f, 256f, 0f, true, false, -512f, 0f)
                close()
                moveTo(232f, 120f)
                lineToRelative(0f, 136f)
                curveToRelative(0f, 8f, 4f, 15.5f, 10.7f, 20f)
                lineToRelative(96f, 64f)
                curveToRelative(11f, 7.4f, 25.9f, 4.4f, 33.3f, -6.7f)
                reflectiveCurveToRelative(4.4f, -25.9f, -6.7f, -33.3f)
                lineTo(280f, 243.2f)
                lineTo(280f, 120f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                close()
            }
        }.build()
        return _ClockFour!!
    }

@Suppress("ObjectPropertyName")
private var _ClockFour: ImageVector? = null
