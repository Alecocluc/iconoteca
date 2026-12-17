package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ClockCountdown: ImageVector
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
                moveTo(228f, 136.33f)
                arcTo(100.13f, 100.13f, 0f, true, true, 119.67f, 28f)
                arcToRelative(4f, 4f, 0f, true, true, 0.66f, 8f)
                arcTo(92.13f, 92.13f, 0f, true, false, 220f, 135.67f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0.66f)
                close()
                moveTo(128f, 132f)
                horizontalLineToRelative(56f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(132f)
                verticalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(56f)
                arcTo(4f, 4f, 0f, false, false, 128f, 132f)
                close()
                moveToRelative(32f, -88f)
                arcToRelative(8f, 8f, 0f, true, false, -8f, -8f)
                arcTo(8f, 8f, 0f, false, false, 160f, 44f)
                close()
                moveToRelative(36f, 24f)
                arcToRelative(8f, 8f, 0f, true, false, -8f, -8f)
                arcTo(8f, 8f, 0f, false, false, 196f, 68f)
                close()
                moveToRelative(24f, 36f)
                arcToRelative(8f, 8f, 0f, true, false, -8f, -8f)
                arcTo(8f, 8f, 0f, false, false, 220f, 104f)
                close()
            }
        }.build()
        return _ClockCountdown!!
    }

@Suppress("ObjectPropertyName")
private var _ClockCountdown: ImageVector? = null
