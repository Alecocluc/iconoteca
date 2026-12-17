package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ClockClockwise: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 128f)
                arcToRelative(88f, 88f, 0f, true, true, -88f, -88f)
                arcTo(88f, 88f, 0f, false, true, 216f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(136f, 80f)
                verticalLineToRelative(43.47f)
                lineToRelative(36.12f, 21.67f)
                arcToRelative(8f, 8f, 0f, false, true, -8.24f, 13.72f)
                lineToRelative(-40f, -24f)
                arcTo(8f, 8f, 0f, false, true, 120f, 128f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(88f, -24f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(82f)
                curveToRelative(-6.35f, -7.36f, -12.83f, -14.45f, -20.12f, -21.83f)
                arcToRelative(96f, 96f, 0f, true, false, -2f, 137.7f)
                arcToRelative(8f, 8f, 0f, false, false, -11f, -11.64f)
                arcTo(80f, 80f, 0f, true, true, 184.54f, 71.4f)
                curveTo(192.68f, 79.64f, 199.81f, 87.58f, 207f, 96f)
                horizontalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(64f)
                arcTo(8f, 8f, 0f, false, false, 224f, 56f)
                close()
            }
        }.build()
        return _ClockClockwise!!
    }

@Suppress("ObjectPropertyName")
private var _ClockClockwise: ImageVector? = null
