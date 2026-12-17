package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ClockCountdown: ImageVector
    get() {
        if (_ClockCountdown != null) {
            return _ClockCountdown!!
        }
        _ClockCountdown = ImageVector.Builder(
            name = "ClockCountdown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236f, 137f)
                arcTo(108.13f, 108.13f, 0f, true, true, 119f, 20f)
                arcTo(12f, 12f, 0f, false, true, 121f, 44f)
                arcTo(84.12f, 84.12f, 0f, true, false, 212f, 135f)
                arcTo(12f, 12f, 0f, true, true, 236f, 137f)
                close()
                moveTo(116f, 76f)
                verticalLineToRelative(52f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(52f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(140f)
                verticalLineTo(76f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                close()
                moveToRelative(92f, 20f)
                arcToRelative(16f, 16f, 0f, true, false, -16f, -16f)
                arcTo(16f, 16f, 0f, false, false, 208f, 96f)
                close()
                moveTo(176f, 64f)
                arcToRelative(16f, 16f, 0f, true, false, -16f, -16f)
                arcTo(16f, 16f, 0f, false, false, 176f, 64f)
                close()
            }
        }.build()
        return _ClockCountdown!!
    }

@Suppress("ObjectPropertyName")
private var _ClockCountdown: ImageVector? = null
