package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ClockClockwise: ImageVector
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
                moveTo(140f, 80f)
                verticalLineToRelative(41.21f)
                lineToRelative(34.17f, 20.5f)
                arcToRelative(12f, 12f, 0f, true, true, -12.34f, 20.58f)
                lineToRelative(-40f, -24f)
                arcTo(12f, 12f, 0f, false, true, 116f, 128f)
                verticalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveToRelative(84f, -28f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(7.37f)
                curveToRelative(-4.21f, -4.67f, -8.58f, -9.31f, -13.29f, -14.08f)
                arcToRelative(100f, 100f, 0f, true, false, -2.07f, 143.44f)
                arcToRelative(12f, 12f, 0f, false, false, -16.48f, -17.46f)
                arcToRelative(76f, 76f, 0f, true, true, 1.53f, -109.06f)
                curveTo(187.61f, 80.2f, 193f, 86f, 198.23f, 92f)
                horizontalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(64f)
                arcTo(12f, 12f, 0f, false, false, 224f, 52f)
                close()
            }
        }.build()
        return _ClockClockwise!!
    }

@Suppress("ObjectPropertyName")
private var _ClockClockwise: ImageVector? = null
