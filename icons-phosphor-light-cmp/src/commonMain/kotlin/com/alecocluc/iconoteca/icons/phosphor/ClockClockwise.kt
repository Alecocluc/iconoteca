package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ClockClockwise: ImageVector
    get() {
        if (_ClockClockwise != null) {
            return _ClockClockwise!!
        }
        _ClockClockwise = ImageVector.Builder(
            name = "ClockClockwise",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(134f, 80f)
                verticalLineToRelative(44.6f)
                lineToRelative(37.09f, 22.25f)
                arcToRelative(6f, 6f, 0f, false, true, -6.18f, 10.3f)
                lineToRelative(-40f, -24f)
                arcTo(6f, 6f, 0f, false, true, 122f, 128f)
                verticalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(90f, -22f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(87.36f)
                curveToRelative(-7.48f, -8.83f, -14.94f, -17.13f, -23.53f, -25.83f)
                arcToRelative(94f, 94f, 0f, true, false, -1.95f, 134.83f)
                arcToRelative(6f, 6f, 0f, false, false, -8.24f, -8.72f)
                arcTo(82f, 82f, 0f, true, true, 186f, 70f)
                curveToRelative(9.24f, 9.36f, 17.18f, 18.3f, 25.31f, 28f)
                horizontalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(64f)
                arcTo(6f, 6f, 0f, false, false, 224f, 58f)
                close()
            }
        }.build()
        return _ClockClockwise!!
    }

@Suppress("ObjectPropertyName")
private var _ClockClockwise: ImageVector? = null
