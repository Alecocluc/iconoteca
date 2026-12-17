package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ClockCounterClockwise: ImageVector
    get() {
        if (_ClockCounterClockwise != null) {
            return _ClockCounterClockwise!!
        }
        _ClockCounterClockwise = ImageVector.Builder(
            name = "ClockCounterClockwise",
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
                moveToRelative(-8f, -48f)
                arcTo(95.44f, 95.44f, 0f, false, false, 60.08f, 60.15f)
                curveTo(52.81f, 67.51f, 46.35f, 74.59f, 40f, 82f)
                verticalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(49f)
                curveToRelative(7.15f, -8.42f, 14.27f, -16.35f, 22.39f, -24.57f)
                arcToRelative(80f, 80f, 0f, true, true, 1.66f, 114.75f)
                arcToRelative(8f, 8f, 0f, true, false, -11f, 11.64f)
                arcTo(96f, 96f, 0f, true, false, 128f, 32f)
                close()
            }
        }.build()
        return _ClockCounterClockwise!!
    }

@Suppress("ObjectPropertyName")
private var _ClockCounterClockwise: ImageVector? = null
