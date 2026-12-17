package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ClockCountdown: ImageVector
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
                moveTo(230f, 136.49f)
                arcTo(102.12f, 102.12f, 0f, true, true, 119.51f, 26f)
                arcToRelative(6f, 6f, 0f, false, true, 1f, 12f)
                arcTo(90.13f, 90.13f, 0f, true, false, 218f, 135.51f)
                arcToRelative(6f, 6f, 0f, true, true, 12f, 1f)
                close()
                moveTo(122f, 72f)
                verticalLineToRelative(56f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(56f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(134f)
                verticalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                close()
                moveToRelative(38f, -26f)
                arcToRelative(10f, 10f, 0f, true, false, -10f, -10f)
                arcTo(10f, 10f, 0f, false, false, 160f, 46f)
                close()
                moveToRelative(36f, 24f)
                arcToRelative(10f, 10f, 0f, true, false, -10f, -10f)
                arcTo(10f, 10f, 0f, false, false, 196f, 70f)
                close()
                moveToRelative(24f, 36f)
                arcToRelative(10f, 10f, 0f, true, false, -10f, -10f)
                arcTo(10f, 10f, 0f, false, false, 220f, 106f)
                close()
            }
        }.build()
        return _ClockCountdown!!
    }

@Suppress("ObjectPropertyName")
private var _ClockCountdown: ImageVector? = null
